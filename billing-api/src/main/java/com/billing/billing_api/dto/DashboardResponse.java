package com.billing.billing_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardResponse {

    private Long totalPartners;

    private Long totalTransactions;

    private Long totalInvoices;

    private Long totalPayments;

    private Double totalAmountInvoiced;

    private Double totalAmountPaid;
}
