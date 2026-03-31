package com.billing.billing_api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartnerRankingResponse {
    private Long partnerId;
    private String applicationName;
    private Long totalTransactions;
    private Double totalTransactionAmount;
    private Double totalPaidAmount;
}
