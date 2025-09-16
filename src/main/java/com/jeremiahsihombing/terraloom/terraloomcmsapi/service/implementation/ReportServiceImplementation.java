package com.jeremiahsihombing.terraloom.terraloomcmsapi.service.implementation;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.constant.StatusConstant;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.exception.ConflictException;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.AccountReportDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.ExportOrderReportDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.OrderReportDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.ExportOrderReportRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetDashboardReportResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.AccountRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.OrderRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.UserRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportServiceImplementation implements ReportService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public GetDashboardReportResponseData getDashboardReport() {

        // Get Order ReportController
        OrderRepository.OrderCountProjection orderReports = orderRepository.getOrderCounts();

        // Get Account ReportController
        AccountRepository.AccountCountProjection accountReports = accountRepository.getAccountCounts();

        // Get total Admin/User
        UserRepository.UserCountProjection userReports = userRepository.getUserCounts();

        OrderReportDTO orderReportDTO = new OrderReportDTO();
        orderReportDTO.setTotal(orderReports.getTotal());
        orderReportDTO.setPendingOrder(orderReports.getPending());
        orderReportDTO.setPaidOrder(orderReports.getPaid());
        orderReportDTO.setFinishedOrder(orderReports.getFinished());
        orderReportDTO.setCancelledOrder(orderReports.getCancelled());
        orderReportDTO.setFailedOrder(orderReports.getFailed());

        AccountReportDTO accountReportDTO = new AccountReportDTO();
        accountReportDTO.setActiveAccount(accountReports.getActive());
        accountReportDTO.setInactiveAccount(accountReports.getInactive());
        accountReportDTO.setAdminAccount(userReports.getTotal());

        GetDashboardReportResponseData responseData = new GetDashboardReportResponseData();
        responseData.setOrderReport(orderReportDTO);
        responseData.setAccountReport(accountReportDTO);

        return responseData;

    }

    @Override
    public String exportOrderReport(ExportOrderReportRequest request) {

        LocalDateTime startDate = Instant.ofEpochSecond(request.getStartDateUnix())
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();

        LocalDateTime endDate = Instant.ofEpochSecond(request.getEndDateUnix())
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();

        if (!request.getStatus().equalsIgnoreCase(StatusConstant.ORDER_FINISHED)
            && !request.getStatus().equalsIgnoreCase(StatusConstant.ORDER_PROCESSED)
            && !request.getStatus().equalsIgnoreCase(StatusConstant.ORDER_CANCELLED)
            && !request.getStatus().equalsIgnoreCase(StatusConstant.ORDER_PAYMENT_RECEIVED)
            && !request.getStatus().equalsIgnoreCase(StatusConstant.ORDER_PENDING_PAYMENT)
        ) {
            throw new ConflictException();
        }

        List<OrderRepository.OrderPaymentReportProjection> results = orderRepository.getOrderReportForCSV(startDate, endDate, request.getStatus());

        List<ExportOrderReportDTO> resultDTO = results.stream()
                .map(this::mapToOrderReportDTO)
                .collect(Collectors.toList());

        return generateCsv(resultDTO);

    }

    public String generateCsv(List<ExportOrderReportDTO> data) {
        StringBuilder csv = new StringBuilder();

        // CSV Header
        // CSV Data
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        csv.append("Order Reference").append(",");
        csv.append("Payment Reference").append(",");
        csv.append("Account Username").append(",");
        csv.append("Total").append(",");
        csv.append("Order Date").append(",");
        csv.append("Order Status").append(",");
        csv.append("Payment Status").append(",");
        csv.append("Payment Date").append("\n");

        for (ExportOrderReportDTO dto : data) {
            csv.append(escapeSpecialCharacters(dto.getOrderReference())).append(",");
            csv.append(escapeSpecialCharacters(dto.getPaymentReference())).append(",");
            csv.append(escapeSpecialCharacters(dto.getAccountUsername())).append(",");
            csv.append(dto.getTotal() != null ? dto.getTotal().toString() : "").append(",");
            csv.append(dto.getOrderDate() != null ? dto.getOrderDate().format(formatter) : "").append(",");
            csv.append(escapeSpecialCharacters(dto.getOrderStatus())).append(",");
            csv.append(escapeSpecialCharacters(dto.getPaymentStatus())).append(",");
            csv.append(dto.getPaymentDate() != null ? dto.getPaymentDate().format(formatter) : "").append("\n");
        }

        return csv.toString();
    }

    private String escapeSpecialCharacters(String value) {
        if (value == null) return "";

        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            value = value.replace("\"", "\"\"");
            return "\"" + value + "\"";
        }
        return value;
    }

    private ExportOrderReportDTO mapToOrderReportDTO(OrderRepository.OrderPaymentReportProjection row) {
        return new ExportOrderReportDTO(
                row.getOrderReference(),
                row.getPaymentReference(),
                row.getAccountUsername(),
                row.getTotal(),
                row.getOrderDate(),
                row.getOrderStatus(),
                row.getPaymentStatus(),
                row.getPaymentDate()
        );
    }


}
