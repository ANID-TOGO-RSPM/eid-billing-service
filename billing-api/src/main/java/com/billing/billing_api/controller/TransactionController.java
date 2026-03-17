package com.billing.billing_api.controller;

import com.billing.billing_api.dto.TransactionRequest;
import com.billing.billing_api.dto.TransactionResponse;
import com.billing.billing_api.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Transactions", description = "Transactions management")
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    @Operation(summary = "Create transaction", description = "Create a transaction for a partner")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"id\": 1,\n  \"apiEndpoint\": \"/v1/kyc\",\n  \"amount\": 1000,\n  \"status\": \"VALIDATED\",\n  \"partnerName\": \"UTB\"\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public TransactionResponse createTransaction(@RequestBody TransactionRequest request) {
        return transactionService.createTransaction(request);
    }

    @GetMapping
    @Operation(summary = "List transactions", description = "List all transactions")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "[\n  {\n    \"id\": 1,\n    \"apiEndpoint\": \"/v1/kyc\",\n    \"amount\": 1000,\n    \"status\": \"VALIDATED\",\n    \"partnerName\": \"UTB\"\n  }\n]"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public List<TransactionResponse> getAllTransactions() {
        return transactionService.getAllTransactions();
    }
}
