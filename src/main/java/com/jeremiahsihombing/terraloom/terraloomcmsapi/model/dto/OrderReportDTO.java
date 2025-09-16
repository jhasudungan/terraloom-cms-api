package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import lombok.Data;

@Data
public class OrderReportDTO {

    private Long total;
    private Long pendingOrder;
    private Long finishedOrder;
    private Long paidOrder;
    private Long cancelledOrder;
    private Long failedOrder;

}
