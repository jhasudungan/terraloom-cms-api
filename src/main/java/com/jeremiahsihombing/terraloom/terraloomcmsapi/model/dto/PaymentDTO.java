package com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Payment;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PaymentDTO {

    private String paymentReference;
    private BigInteger total;
    private Instant paymentDate;
    private String status;
    private String cardHolderName;
    private String cardNumber;

    public PaymentDTO(Payment payment) {
        this.setPaymentReference(payment.getPaymentReference());
        this.setTotal(payment.getTotal());
        this.setPaymentDate(payment.getPaymentDate());
        this.setCardHolderName(payment.getCardHolderName());
        this.setCardNumber(payment.getCardNumber());
        this.setStatus(payment.getStatus());
    }
}
