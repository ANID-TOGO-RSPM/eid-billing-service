package com.billing.billing_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiPricingResponse {

    private Long id;

    private String endpointName;

    private Double unitPrice;

    private String description;
}
