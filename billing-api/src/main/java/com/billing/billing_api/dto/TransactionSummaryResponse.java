package com.billing.billing_api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionSummaryResponse {
    private Long totalTransactions;
    private Double totalAmount;
    private List<TransactionTypeSummary> byType;
    private List<TransactionPeriodSummary> byPeriod;
}
