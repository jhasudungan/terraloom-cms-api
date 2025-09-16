package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderPaymentAndItemsDTO {

    private String orderReference;
    private BigInteger total;
    private Instant orderDate;
    private String status;
    private String deliveryAddress;
    private PaymentDTO payment;
    private List<OrderItemDTO> orderItems;

    public OrderPaymentAndItemsDTO(Order order) {

        this.setOrderReference(order.getOrderReference());
        this.setOrderDate(order.getOrderDate());
        this.setStatus(order.getStatus());
        this.setDeliveryAddress(order.getDeliveryAddress());
        this.setTotal(order.getTotal());

        PaymentDTO payment = new PaymentDTO(order.getPayment());
        this.setPayment(payment);

        List<OrderItemDTO> orderItemsDTO = order
                .getOrderItems()
                .stream()
                .map(OrderItemDTO::new)
                .toList();

        this.setOrderItems(orderItemsDTO);

    }

}
