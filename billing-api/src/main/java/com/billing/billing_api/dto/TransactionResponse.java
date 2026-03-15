package com.billing.billing_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransactionResponse {

    private Long id;

    private String apiEndpoint;

    private Double amount;

    private String status;

    private String partnerName;
}
