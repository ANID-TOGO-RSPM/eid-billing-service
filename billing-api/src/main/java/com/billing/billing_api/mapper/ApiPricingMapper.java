package com.billing.billing_api.mapper;

import com.billing.billing_api.dto.ApiPricingRequest;
import com.billing.billing_api.dto.ApiPricingResponse;
import com.billing.billing_api.entity.ApiPricing;

public class ApiPricingMapper {

    public static ApiPricing toEntity(ApiPricingRequest request) {

        ApiPricing pricing = new ApiPricing();

        pricing.setEndpointName(request.getEndpointName());
        pricing.setUnitPrice(request.getUnitPrice());
        pricing.setDescription(request.getDescription());

        return pricing;
    }

    public static ApiPricingResponse toResponse(ApiPricing pricing) {

        return ApiPricingResponse.builder()
                .id(pricing.getId())
                .endpointName(pricing.getEndpointName())
                .unitPrice(pricing.getUnitPrice())
                .description(pricing.getDescription())
                .build();
    }
}
