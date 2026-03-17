package com.billing.billing_api.controller;

import com.billing.billing_api.dto.PartnerRequest;
import com.billing.billing_api.dto.PartnerResponse;
import com.billing.billing_api.service.PartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Partners", description = "Partners based on apim_metrics")
@RestController
@RequestMapping("/api/partners")
public class PartnerController {

    private final PartnerService partnerService;

    public PartnerController(PartnerService partnerService) {
        this.partnerService = partnerService;
    }

    @PostMapping
    @Operation(summary = "Create partner", description = "Create a partner using applicationName")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"applicationId\": 1,\n  \"applicationName\": \"UTB\",\n  \"info\": null\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public PartnerResponse createPartner(@RequestBody PartnerRequest request) {
        return partnerService.createPartner(request);
    }

    @GetMapping
    @Operation(summary = "List partners", description = "List all partners")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "[\n  {\n    \"applicationId\": 1,\n    \"applicationName\": \"UTB\",\n    \"info\": {\n      \"id\": 1,\n      \"applicationId\": 1,\n      \"nif\": \"NIF-UTB-001\",\n      \"domaineActivite\": \"Banque\",\n      \"emailEntite\": \"contact@utb.tg\",\n      \"adresseEntite\": \"Lome\"\n    }\n  }\n]"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public List<PartnerResponse> getAllPartners() {
        return partnerService.getAllPartners();
    }
}
