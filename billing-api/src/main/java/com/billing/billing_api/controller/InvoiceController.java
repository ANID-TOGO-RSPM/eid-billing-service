package com.billing.billing_api.controller;

import com.billing.billing_api.dto.InvoiceRequest;
import com.billing.billing_api.dto.InvoiceResponse;
import com.billing.billing_api.service.InvoicePdfService;
import com.billing.billing_api.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Invoices", description = "Invoices management")
@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;
    private final InvoicePdfService invoicePdfService;

    public InvoiceController(InvoiceService invoiceService,
                             InvoicePdfService invoicePdfService) {
        this.invoiceService = invoiceService;
        this.invoicePdfService = invoicePdfService;
    }

    @PostMapping("/generate")
    @Operation(summary = "Generate invoice", description = "Generate invoice for a partner and period")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"id\": 1,\n  \"invoiceNumber\": \"INV-2026-1\",\n  \"partnerName\": \"UTB\",\n  \"amountHt\": 1000,\n  \"taxRate\": 18,\n  \"amountTtc\": 1180,\n  \"status\": \"EMITTED\"\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public InvoiceResponse generateInvoice(@RequestBody InvoiceRequest request) {
        return invoiceService.generateInvoice(request);
    }

    @GetMapping
    @Operation(summary = "List invoices", description = "List all invoices")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "[\n  {\n    \"id\": 1,\n    \"invoiceNumber\": \"INV-2026-1\",\n    \"partnerName\": \"UTB\",\n    \"amountHt\": 1000,\n    \"taxRate\": 18,\n    \"amountTtc\": 1180,\n    \"status\": \"EMITTED\"\n  }\n]"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public List<InvoiceResponse> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    @GetMapping("/{id}/download")
    @Operation(summary = "Download invoice PDF", description = "Download invoice PDF by id")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long id) {

        byte[] pdf = invoicePdfService.generateInvoicePdf(id);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=invoice.pdf")
                .header("Content-Type", "application/pdf")
                .body(pdf);
    }
}
