package com.billing.billing_api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DelinquentPaymentResponse {
    private Long partnerId;
    private String applicationName;
    private Long unpaidInvoiceCount;
    private Double totalInvoiced;
    private Double totalPaid;
    private Double totalOutstanding;
}
