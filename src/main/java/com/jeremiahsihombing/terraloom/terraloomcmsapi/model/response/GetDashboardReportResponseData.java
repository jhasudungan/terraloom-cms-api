package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.AccountReportDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.OrderReportDTO;
import lombok.Data;

@Data
public class GetDashboardReportResponseData {

    private OrderReportDTO orderReport;
    private AccountReportDTO accountReport;

}
