package com.billing.billing_api.mapper;

import com.billing.billing_api.dto.PaymentResponse;
import com.billing.billing_api.entity.Payment;

public class PaymentMapper {

    public static PaymentResponse toResponse(Payment payment){

        return PaymentResponse.builder()
                .id(payment.getId())
                .amount(payment.getAmount())
                .paymentMethod(payment.getPaymentMethod())
                .invoiceNumber(payment.getInvoice().getInvoiceNumber())
                .build();
    }
}
