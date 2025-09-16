package com.jeremiahsihombing.terraloom.terraloomcmsapi.service;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.ExportOrderReportRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetDashboardReportResponseData;

public interface ReportService {

    GetDashboardReportResponseData getDashboardReport();

    String exportOrderReport(ExportOrderReportRequest request);

}
