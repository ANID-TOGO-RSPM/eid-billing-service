package com.billing.billing_api.controller;

import com.billing.billing_api.dto.InvoiceHistoryResponse;
import com.billing.billing_api.service.InvoiceHistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoice-history")
public class InvoiceHistoryController {

    private final InvoiceHistoryService invoiceHistoryService;

    public InvoiceHistoryController(InvoiceHistoryService invoiceHistoryService) {
        this.invoiceHistoryService = invoiceHistoryService;
    }

    @GetMapping
    public List<InvoiceHistoryResponse> getAllHistory(){
        return invoiceHistoryService.getAllHistory();
    }
}
