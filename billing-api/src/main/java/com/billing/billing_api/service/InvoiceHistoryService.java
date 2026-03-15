package com.billing.billing_api.service;

import com.billing.billing_api.dto.InvoiceHistoryResponse;
import com.billing.billing_api.mapper.InvoiceHistoryMapper;
import com.billing.billing_api.repository.InvoiceHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceHistoryService {

    private final InvoiceHistoryRepository invoiceHistoryRepository;

    public InvoiceHistoryService(InvoiceHistoryRepository invoiceHistoryRepository) {
        this.invoiceHistoryRepository = invoiceHistoryRepository;
    }

    public List<InvoiceHistoryResponse> getAllHistory(){

        return invoiceHistoryRepository.findAll()
                .stream()
                .map(InvoiceHistoryMapper::toResponse)
                .collect(Collectors.toList());
    }
}
