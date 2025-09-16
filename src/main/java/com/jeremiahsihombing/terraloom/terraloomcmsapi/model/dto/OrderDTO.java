package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderDTO {

    private String orderReference;
    private BigInteger total;
    private Instant orderDate;
    private String status;

    public OrderDTO(Order order) {

        this.setOrderReference(order.getOrderReference());
        this.setOrderDate(order.getOrderDate());
        this.setStatus(order.getStatus());
        this.setTotal(order.getTotal());

    }


}
