package com.billing.billing_api.controller;

import com.billing.billing_api.dto.DashboardResponse;
import com.billing.billing_api.dto.DelinquentPaymentResponse;
import com.billing.billing_api.dto.FinancialSummaryResponse;
import com.billing.billing_api.dto.PartnerRankingResponse;
import com.billing.billing_api.dto.TransactionSummaryResponse;
import com.billing.billing_api.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/partners-ranking")
    @Operation(summary = "Partners ranking", description = "Rank partners by API consumption and payments")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "[\n  {\n    \"partnerId\": 1,\n    \"applicationName\": \"UTB\",\n    \"totalTransactions\": 120,\n    \"totalTransactionAmount\": 240000,\n    \"totalPaidAmount\": 180000\n  }\n]"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public List<PartnerRankingResponse> getPartnersRanking() {
        return dashboardService.getPartnersRanking();
    }

    @GetMapping("/delinquent-payments")
    @Operation(summary = "Delinquent payments", description = "List partners with unpaid or partially paid invoices")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "[\n  {\n    \"partnerId\": 1,\n    \"applicationName\": \"UTB\",\n    \"unpaidInvoiceCount\": 2,\n    \"totalInvoiced\": 150000,\n    \"totalPaid\": 50000,\n    \"totalOutstanding\": 100000\n  }\n]"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public List<DelinquentPaymentResponse> getDelinquentPayments() {
        return dashboardService.getDelinquentPayments();
    }

    @GetMapping("/financial-summary")
    @Operation(summary = "Financial summary", description = "Consolidated financial summary")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"totalInvoices\": 5,\n  \"totalInvoiced\": 250000,\n  \"totalPaid\": 180000,\n  \"totalOutstanding\": 70000\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public FinancialSummaryResponse getFinancialSummary() {
        return dashboardService.getFinancialSummary();
    }

    @GetMapping("/transactions-summary")
    @Operation(summary = "Transactions summary", description = "Transactions summary by period and type")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"totalTransactions\": 120,\n  \"totalAmount\": 240000,\n  \"byType\": [\n    {\"apiEndpoint\": \"/v1/kyc\", \"totalTransactions\": 80, \"totalAmount\": 160000},\n    {\"apiEndpoint\": \"/v1/aml\", \"totalTransactions\": 40, \"totalAmount\": 80000}\n  ],\n  \"byPeriod\": [\n    {\"period\": \"2026-02\", \"totalTransactions\": 50, \"totalAmount\": 100000},\n    {\"period\": \"2026-03\", \"totalTransactions\": 70, \"totalAmount\": 140000}\n  ]\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public TransactionSummaryResponse getTransactionsSummary() {
        return dashboardService.getTransactionsSummary();
    }
}
