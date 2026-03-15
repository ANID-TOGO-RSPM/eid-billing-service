package com.billing.billing_api.controller;

import com.billing.billing_api.dto.InvoiceRequest;
import com.billing.billing_api.dto.InvoiceResponse;
import com.billing.billing_api.service.InvoicePdfService;
import com.billing.billing_api.service.InvoiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public InvoiceResponse generateInvoice(@RequestBody InvoiceRequest request) {
        return invoiceService.generateInvoice(request);
    }

    @GetMapping
    public List<InvoiceResponse> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long id) {

        byte[] pdf = invoicePdfService.generateInvoicePdf(id);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=invoice.pdf")
                .header("Content-Type", "application/pdf")
                .body(pdf);
    }
}
