package com.billing.billing_api.mapper;

import com.billing.billing_api.dto.TransactionResponse;
import com.billing.billing_api.entity.Transaction;

public class TransactionMapper {

    public static TransactionResponse toResponse(Transaction transaction) {

        return TransactionResponse.builder()
                .id(transaction.getId())
                .apiEndpoint(transaction.getApiEndpoint())
                .amount(transaction.getAmount())
                .status(transaction.getStatus())
                .partnerName(transaction.getPartner().getApplicationName())
                .build();
    }
}
