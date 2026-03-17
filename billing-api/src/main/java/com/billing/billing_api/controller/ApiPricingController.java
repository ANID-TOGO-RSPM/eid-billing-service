package com.billing.billing_api.controller;

import com.billing.billing_api.dto.ApiPricingRequest;
import com.billing.billing_api.dto.ApiPricingResponse;
import com.billing.billing_api.service.ApiPricingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "API Pricing", description = "API pricing management")
@RestController
@RequestMapping("/api/pricing")
public class ApiPricingController {

    private final ApiPricingService apiPricingService;

    public ApiPricingController(ApiPricingService apiPricingService) {
        this.apiPricingService = apiPricingService;
    }

    @PostMapping
    @Operation(summary = "Create pricing", description = "Create pricing for an API endpoint")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"id\": 1,\n  \"endpointName\": \"/v1/kyc\",\n  \"unitPrice\": 1000,\n  \"description\": \"Tarif KYC\"\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ApiPricingResponse createPricing(@RequestBody ApiPricingRequest request) {
        return apiPricingService.createPricing(request);
    }

    @GetMapping
    @Operation(summary = "List pricing", description = "List all pricing")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "[\n  {\n    \"id\": 1,\n    \"endpointName\": \"/v1/kyc\",\n    \"unitPrice\": 1000,\n    \"description\": \"Tarif KYC\"\n  }\n]"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public List<ApiPricingResponse> getAllPricing() {
        return apiPricingService.getAllPricing();
    }
}
