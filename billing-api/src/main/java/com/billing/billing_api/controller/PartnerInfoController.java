package com.billing.billing_api.controller;

import com.billing.billing_api.dto.PartnerInfoRequest;
import com.billing.billing_api.dto.PartnerInfoResponse;
import com.billing.billing_api.service.PartnerInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Partner Info", description = "Partner extra information")
@RestController
@RequestMapping("/api/partners")
public class PartnerInfoController {

    private final PartnerInfoService partnerInfoService;

    public PartnerInfoController(PartnerInfoService partnerInfoService) {
        this.partnerInfoService = partnerInfoService;
    }

    @PutMapping("/{partnerId}/info")
    @Operation(summary = "Upsert partner info", description = "Create or update partner info")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"id\": 1,\n  \"applicationId\": 1,\n  \"nif\": \"NIF-UTB-001\",\n  \"domaineActivite\": \"Banque\",\n  \"emailEntite\": \"contact@utb.tg\",\n  \"adresseEntite\": \"Lome\"\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public PartnerInfoResponse upsertInfo(@PathVariable Long partnerId,
                                          @Valid @RequestBody PartnerInfoRequest request) {
        return partnerInfoService.upsertInfo(partnerId, request);
    }

    @GetMapping("/{partnerId}/info")
    @Operation(summary = "Get partner info", description = "Get partner info by partnerId")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"id\": 1,\n  \"applicationId\": 1,\n  \"nif\": \"NIF-UTB-001\",\n  \"domaineActivite\": \"Banque\",\n  \"emailEntite\": \"contact@utb.tg\",\n  \"adresseEntite\": \"Lome\"\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public PartnerInfoResponse getInfo(@PathVariable Long partnerId) {
        return partnerInfoService.getInfo(partnerId);
    }

    @GetMapping("/info")
    @Operation(summary = "List partner infos", description = "List all partner infos")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "[\n  {\n    \"id\": 1,\n    \"applicationId\": 1,\n    \"nif\": \"NIF-UTB-001\",\n    \"domaineActivite\": \"Banque\",\n    \"emailEntite\": \"contact@utb.tg\",\n    \"adresseEntite\": \"Lome\"\n  }\n]"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public List<PartnerInfoResponse> listAllInfos() {
        return partnerInfoService.listAllInfos();
    }
}
