package com.billing.billing_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InvoiceResponse {

    private Long id;

    private String invoiceNumber;

    private String partnerName;

    private Double amountHt;

    private Double taxRate;

    private Double amountTtc;

    private String status;
}
