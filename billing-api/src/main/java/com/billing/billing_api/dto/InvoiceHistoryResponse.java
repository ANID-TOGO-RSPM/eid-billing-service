package com.billing.billing_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InvoiceHistoryResponse {

    private Long id;

    private String invoiceNumber;

    private String modifiedBy;

    private String changesDescription;
}
