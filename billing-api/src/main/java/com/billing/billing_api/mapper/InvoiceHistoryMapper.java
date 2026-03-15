package com.billing.billing_api.mapper;

import com.billing.billing_api.dto.InvoiceHistoryResponse;
import com.billing.billing_api.entity.InvoiceHistory;

public class InvoiceHistoryMapper {

    public static InvoiceHistoryResponse toResponse(InvoiceHistory history){

        return InvoiceHistoryResponse.builder()
                .id(history.getId())
                .invoiceNumber(history.getInvoice().getInvoiceNumber())
                .modifiedBy(history.getModifiedBy())
                .changesDescription(history.getChangesDescription())
                .build();
    }
}
