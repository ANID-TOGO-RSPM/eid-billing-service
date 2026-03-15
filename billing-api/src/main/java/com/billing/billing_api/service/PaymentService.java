package com.billing.billing_api.service;

import com.billing.billing_api.dto.PaymentRequest;
import com.billing.billing_api.dto.PaymentResponse;
import com.billing.billing_api.entity.Invoice;
import com.billing.billing_api.entity.Payment;
import com.billing.billing_api.mapper.PaymentMapper;
import com.billing.billing_api.repository.InvoiceRepository;
import com.billing.billing_api.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          InvoiceRepository invoiceRepository) {
        this.paymentRepository = paymentRepository;
        this.invoiceRepository = invoiceRepository;
    }

    public PaymentResponse createPayment(PaymentRequest request){

        Invoice invoice = invoiceRepository.findById(request.getInvoiceId())
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        Payment payment = new Payment();

        payment.setInvoice(invoice);
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentDate(request.getPaymentDate());

        payment = paymentRepository.save(payment);

        invoice.setStatus("PAID");

        invoiceRepository.save(invoice);

        return PaymentMapper.toResponse(payment);
    }
}
