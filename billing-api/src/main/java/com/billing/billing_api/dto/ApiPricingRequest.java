package com.billing.billing_api.dto;

import lombok.Data;

@Data
public class ApiPricingRequest {

    private String endpointName;

    private Double unitPrice;

    private String description;
}
