package com.billing.billing_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponse {

    private Long id;

    private Double amount;

    private String paymentMethod;

    private String invoiceNumber;
}
