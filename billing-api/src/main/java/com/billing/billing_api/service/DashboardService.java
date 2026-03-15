package com.billing.billing_api.service;

import com.billing.billing_api.dto.DashboardResponse;
import com.billing.billing_api.repository.InvoiceRepository;
import com.billing.billing_api.repository.PartnerRepository;
import com.billing.billing_api.repository.PaymentRepository;
import com.billing.billing_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final PartnerRepository partnerRepository;
    private final TransactionRepository transactionRepository;
    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;

    public DashboardService(PartnerRepository partnerRepository,
                            TransactionRepository transactionRepository,
                            InvoiceRepository invoiceRepository,
                            PaymentRepository paymentRepository) {

        this.partnerRepository = partnerRepository;
        this.transactionRepository = transactionRepository;
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
    }

    public DashboardResponse getDashboard(){

        long totalPartners = partnerRepository.count();

        long totalTransactions = transactionRepository.count();

        long totalInvoices = invoiceRepository.count();

        long totalPayments = paymentRepository.count();

        double totalAmountInvoiced =
                invoiceRepository.findAll()
                        .stream()
                        .mapToDouble(i -> i.getAmountTtc())
                        .sum();

        double totalAmountPaid =
                paymentRepository.findAll()
                        .stream()
                        .mapToDouble(p -> p.getAmount())
                        .sum();

        return DashboardResponse.builder()
                .totalPartners(totalPartners)
                .totalTransactions(totalTransactions)
                .totalInvoices(totalInvoices)
                .totalPayments(totalPayments)
                .totalAmountInvoiced(totalAmountInvoiced)
                .totalAmountPaid(totalAmountPaid)
                .build();
    }
}
