package com.billing.billing_api.controller;

import com.billing.billing_api.dto.PartnerDTO;
import com.billing.billing_api.service.PartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Partners", description = "Partners based on apim_metrics")
@RestController
@RequestMapping("/api/partners")
public class PartnerController {

    private final PartnerService partnerService;

    public PartnerController(PartnerService partnerService) {
        this.partnerService = partnerService;
    }

    @GetMapping
    @Operation(summary = "List partners", description = "List partners with pagination and search")
    @Parameters({
            @Parameter(name = "applicationName", description = "Filter by application name (optional)"),
            @Parameter(name = "page", description = "Page index (0-based)", example = "0"),
            @Parameter(name = "size", description = "Page size", example = "10"),
            @Parameter(name = "sortBy", description = "Sort field", example = "applicationName"),
            @Parameter(name = "direction", description = "Sort direction (asc or desc)", example = "asc")
    })
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"content\": [\n    {\n      \"applicationId\": 1,\n      \"applicationName\": \"UTB\",\n      \"info\": {\n        \"id\": 1,\n        \"applicationId\": 1,\n        \"nif\": \"NIF-UTB-001\",\n        \"domaineActivite\": \"Banque\",\n        \"emailEntite\": \"contact@utb.tg\",\n        \"adresseEntite\": \"Lome\"\n      }\n    }\n  ],\n  \"pageable\": {\n    \"pageNumber\": 0,\n    \"pageSize\": 10\n  },\n  \"totalElements\": 1,\n  \"totalPages\": 1\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public Page<PartnerDTO> getPartners(
            @RequestParam(required = false) String applicationName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "applicationName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        if (applicationName == null || applicationName.isBlank() || "null".equalsIgnoreCase(applicationName)) {
            applicationName = null;
        }
        return partnerService.getPartners(applicationName, page, size, sortBy, direction);
    }
}
