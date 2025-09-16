package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request;

import lombok.Data;

@Data
public class ExportOrderReportRequest {
    private long startDateUnix;
    private long endDateUnix;
    private String status;
}
