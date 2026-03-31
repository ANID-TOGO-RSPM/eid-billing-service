package com.billing.billing_api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionPeriodSummary {
    private String period;
    private Long totalTransactions;
    private Double totalAmount;
}
