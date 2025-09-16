package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExportOrderReportDTO {

    private String orderReference;
    private String paymentReference;
    private String accountUsername;
    private Long total;
    private LocalDateTime orderDate;
    private String orderStatus;
    private String paymentStatus;
    private LocalDateTime paymentDate;

    public ExportOrderReportDTO(String orderReference, String paymentReference,
                                 String accountUsername, Long total,
                                 LocalDateTime orderDate, String orderStatus,
                                 String paymentStatus, LocalDateTime paymentDate) {
        this.orderReference = orderReference;
        this.paymentReference = paymentReference;
        this.accountUsername = accountUsername;
        this.total = total;
        this.orderDate = orderDate;
        this.orderStatus = orderStatus;
        this.paymentStatus = paymentStatus;
        this.paymentDate = paymentDate;
    }


}
