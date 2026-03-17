package com.billing.billing_api.controller;

import com.billing.billing_api.dto.InvoiceHistoryResponse;
import com.billing.billing_api.service.InvoiceHistoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Invoice History", description = "Invoice changes history")
@RestController
@RequestMapping("/api/invoice-history")
public class InvoiceHistoryController {

    private final InvoiceHistoryService invoiceHistoryService;

    public InvoiceHistoryController(InvoiceHistoryService invoiceHistoryService) {
        this.invoiceHistoryService = invoiceHistoryService;
    }

    @GetMapping
    @Operation(summary = "List invoice history", description = "List all invoice history entries")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "[\n  {\n    \"id\": 1,\n    \"invoiceNumber\": \"INV-2026-1\",\n    \"modifiedBy\": \"admin\",\n    \"changesDescription\": \"Status updated\"\n  }\n]"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public List<InvoiceHistoryResponse> getAllHistory(){
        return invoiceHistoryService.getAllHistory();
    }
}
