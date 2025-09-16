package com.jeremiahsihombing.terraloom.terraloomcmsapi.controller.v1;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.ExportOrderReportRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GeneralResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetDashboardReportResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.ReportService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/v1/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @Autowired
    private ResponseUtil responseUtil;

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<GeneralResponse<GetDashboardReportResponseData>> getDashboardReport() {

        GetDashboardReportResponseData responseData = reportService
                .getDashboardReport();

        return responseUtil.sendSuccessResponse(responseData, 200);

    }

    @GetMapping("/order/csv")
    @PreAuthorize("hasAnyRole('ADM','OPS')")
    public ResponseEntity<String> exportOrderReport(
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(required = false, defaultValue = "FINISHED") String status
            ) {

        ExportOrderReportRequest request = new ExportOrderReportRequest();
        request.setStartDateUnix(Long.parseLong(startDate));
        request.setEndDateUnix(Long.parseLong(endDate));
        request.setStatus(status);

        String csvContent = reportService.exportOrderReport(request);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("text/csv"));
        headers.setContentDispositionFormData("attachment",
                "order-payment-report-" + startDate + ".csv");

        return ResponseEntity.ok()
                .headers(headers)
                .body(csvContent);

    }

}
