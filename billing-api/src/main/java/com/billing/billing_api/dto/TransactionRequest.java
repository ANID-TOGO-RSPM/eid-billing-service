package com.billing.billing_api.dto;

import lombok.Data;

@Data
public class TransactionRequest {

    private Long partnerId;

    private String ipAddress;

    private String apiEndpoint;

    private Double amount;

    private String status;
}
