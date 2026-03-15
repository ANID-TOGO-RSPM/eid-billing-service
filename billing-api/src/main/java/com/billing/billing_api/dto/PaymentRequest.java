package com.billing.billing_api.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PaymentRequest {

    private Long invoiceId;

    private Double amount;

    private String paymentMethod;

    private LocalDate paymentDate;
}
