package com.billing.billing_api.service;

import com.billing.billing_api.dto.TransactionRequest;
import com.billing.billing_api.dto.TransactionResponse;
import com.billing.billing_api.entity.Partner;
import com.billing.billing_api.entity.Transaction;
import com.billing.billing_api.mapper.TransactionMapper;
import com.billing.billing_api.repository.PartnerRepository;
import com.billing.billing_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final PartnerRepository partnerRepository;

    public TransactionService(TransactionRepository transactionRepository,
                              PartnerRepository partnerRepository) {
        this.transactionRepository = transactionRepository;
        this.partnerRepository = partnerRepository;
    }

    public TransactionResponse createTransaction(TransactionRequest request) {

        Partner partner = partnerRepository.findById(request.getPartnerId())
                .orElseThrow(() -> new RuntimeException("Partner not found"));

        Transaction transaction = new Transaction();

        transaction.setPartner(partner);
        transaction.setIpAddress(request.getIpAddress());
        transaction.setApiEndpoint(request.getApiEndpoint());
        transaction.setAmount(request.getAmount());
        transaction.setStatus(request.getStatus());

        transaction = transactionRepository.save(transaction);

        return TransactionMapper.toResponse(transaction);
    }

    public List<TransactionResponse> getAllTransactions() {

        return transactionRepository.findAll()
                .stream()
                .map(TransactionMapper::toResponse)
                .collect(Collectors.toList());
    }
}
