package com.billing.billing_api.mapper;

import com.billing.billing_api.dto.InvoiceResponse;
import com.billing.billing_api.entity.Invoice;

public class InvoiceMapper {

    public static InvoiceResponse toResponse(Invoice invoice){

        return InvoiceResponse.builder()
                .id(invoice.getId())
                .invoiceNumber(invoice.getInvoiceNumber())
                .partnerName(invoice.getPartner().getApplicationName())
                .amountHt(invoice.getAmountHt())
                .taxRate(invoice.getTaxRate())
                .amountTtc(invoice.getAmountTtc())
                .status(invoice.getStatus())
                .build();
    }
}
