package com.billing.billing_api.controller;

import com.billing.billing_api.dto.DashboardResponse;
import com.billing.billing_api.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Dashboard", description = "Global dashboard")
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    @Operation(summary = "Get dashboard", description = "Global metrics summary")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"totalPartners\": 2,\n  \"totalTransactions\": 10,\n  \"totalInvoices\": 3,\n  \"totalPayments\": 2,\n  \"totalAmountInvoiced\": 2500,\n  \"totalAmountPaid\": 1800\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public DashboardResponse getDashboard(){
        return dashboardService.getDashboard();
    }
}
