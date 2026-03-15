package com.billing.billing_api.service;

import com.billing.billing_api.dto.ApiPricingRequest;
import com.billing.billing_api.dto.ApiPricingResponse;
import com.billing.billing_api.entity.ApiPricing;
import com.billing.billing_api.mapper.ApiPricingMapper;
import com.billing.billing_api.repository.ApiPricingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApiPricingService {

    private final ApiPricingRepository apiPricingRepository;

    public ApiPricingService(ApiPricingRepository apiPricingRepository) {
        this.apiPricingRepository = apiPricingRepository;
    }

    public ApiPricingResponse createPricing(ApiPricingRequest request) {

        ApiPricing pricing = ApiPricingMapper.toEntity(request);

        pricing = apiPricingRepository.save(pricing);

        return ApiPricingMapper.toResponse(pricing);
    }

    public List<ApiPricingResponse> getAllPricing() {

        return apiPricingRepository.findAll()
                .stream()
                .map(ApiPricingMapper::toResponse)
                .collect(Collectors.toList());
    }
}
