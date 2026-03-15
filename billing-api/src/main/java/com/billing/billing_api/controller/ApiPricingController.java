package com.billing.billing_api.controller;

import com.billing.billing_api.dto.ApiPricingRequest;
import com.billing.billing_api.dto.ApiPricingResponse;
import com.billing.billing_api.service.ApiPricingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pricing")
public class ApiPricingController {

    private final ApiPricingService apiPricingService;

    public ApiPricingController(ApiPricingService apiPricingService) {
        this.apiPricingService = apiPricingService;
    }

    @PostMapping
    public ApiPricingResponse createPricing(@RequestBody ApiPricingRequest request) {
        return apiPricingService.createPricing(request);
    }

    @GetMapping
    public List<ApiPricingResponse> getAllPricing() {
        return apiPricingService.getAllPricing();
    }
}
