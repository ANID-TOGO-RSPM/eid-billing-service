package com.billing.billing_api.service;

import com.billing.billing_api.dto.DashboardResponse;
import com.billing.billing_api.dto.DelinquentPaymentResponse;
import com.billing.billing_api.dto.FinancialSummaryResponse;
import com.billing.billing_api.dto.PartnerRankingResponse;
import com.billing.billing_api.dto.TransactionPeriodSummary;
import com.billing.billing_api.dto.TransactionSummaryResponse;
import com.billing.billing_api.dto.TransactionTypeSummary;
import com.billing.billing_api.entity.Invoice;
import com.billing.billing_api.entity.Partner;
import com.billing.billing_api.entity.Payment;
import com.billing.billing_api.entity.Transaction;
import com.billing.billing_api.repository.InvoiceRepository;
import com.billing.billing_api.repository.PartnerRepository;
import com.billing.billing_api.repository.PaymentRepository;
import com.billing.billing_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    public List<PartnerRankingResponse> getPartnersRanking() {
        List<Partner> partners = partnerRepository.findAll();
        List<Transaction> transactions = transactionRepository.findAll();
        List<Payment> payments = paymentRepository.findAll();

        Map<Long, Long> txCountByPartner = new HashMap<>();
        Map<Long, Double> txAmountByPartner = new HashMap<>();

        for (Transaction transaction : transactions) {
            Partner partner = transaction.getPartner();
            if (partner == null || partner.getApplicationId() == null) {
                continue;
            }
            Long partnerId = partner.getApplicationId();
            txCountByPartner.merge(partnerId, 1L, Long::sum);
            txAmountByPartner.merge(partnerId, safeDouble(transaction.getAmount()), Double::sum);
        }

        Map<Long, Double> paidByPartner = new HashMap<>();
        for (Payment payment : payments) {
            Invoice invoice = payment.getInvoice();
            if (invoice == null || invoice.getPartner() == null || invoice.getPartner().getApplicationId() == null) {
                continue;
            }
            Long partnerId = invoice.getPartner().getApplicationId();
            paidByPartner.merge(partnerId, safeDouble(payment.getAmount()), Double::sum);
        }

        return partners.stream()
                .map(partner -> PartnerRankingResponse.builder()
                        .partnerId(partner.getApplicationId())
                        .applicationName(partner.getApplicationName())
                        .totalTransactions(txCountByPartner.getOrDefault(partner.getApplicationId(), 0L))
                        .totalTransactionAmount(txAmountByPartner.getOrDefault(partner.getApplicationId(), 0d))
                        .totalPaidAmount(paidByPartner.getOrDefault(partner.getApplicationId(), 0d))
                        .build())
                .sorted(Comparator.comparing(PartnerRankingResponse::getTotalTransactionAmount).reversed())
                .collect(Collectors.toList());
    }

    public List<DelinquentPaymentResponse> getDelinquentPayments() {
        List<Invoice> invoices = invoiceRepository.findAll();
        List<Payment> payments = paymentRepository.findAll();

        Map<Long, Double> paidByInvoice = new HashMap<>();
        for (Payment payment : payments) {
            if (payment.getInvoice() == null || payment.getInvoice().getId() == null) {
                continue;
            }
            Long invoiceId = payment.getInvoice().getId();
            paidByInvoice.merge(invoiceId, safeDouble(payment.getAmount()), Double::sum);
        }

        Map<Long, DelinquentPaymentResponse> byPartner = new HashMap<>();

        for (Invoice invoice : invoices) {
            if (invoice.getPartner() == null || invoice.getPartner().getApplicationId() == null) {
                continue;
            }
            if (isPaid(invoice)) {
                continue;
            }

            Long partnerId = invoice.getPartner().getApplicationId();
            DelinquentPaymentResponse current = byPartner.getOrDefault(partnerId,
                    DelinquentPaymentResponse.builder()
                            .partnerId(partnerId)
                            .applicationName(invoice.getPartner().getApplicationName())
                            .unpaidInvoiceCount(0L)
                            .totalInvoiced(0d)
                            .totalPaid(0d)
                            .totalOutstanding(0d)
                            .build()
            );

            double invoiceAmount = safeDouble(invoice.getAmountTtc());
            double invoicePaid = paidByInvoice.getOrDefault(invoice.getId(), 0d);
            double invoiceOutstanding = invoiceAmount - invoicePaid;

            current.setUnpaidInvoiceCount(current.getUnpaidInvoiceCount() + 1);
            current.setTotalInvoiced(current.getTotalInvoiced() + invoiceAmount);
            current.setTotalPaid(current.getTotalPaid() + invoicePaid);
            current.setTotalOutstanding(current.getTotalOutstanding() + invoiceOutstanding);

            byPartner.put(partnerId, current);
        }

        return byPartner.values().stream()
                .sorted(Comparator.comparing(DelinquentPaymentResponse::getTotalOutstanding).reversed())
                .collect(Collectors.toList());
    }

    public FinancialSummaryResponse getFinancialSummary() {
        List<Invoice> invoices = invoiceRepository.findAll();
        List<Payment> payments = paymentRepository.findAll();

        double totalInvoiced = invoices.stream()
                .mapToDouble(i -> safeDouble(i.getAmountTtc()))
                .sum();

        double totalPaid = payments.stream()
                .mapToDouble(p -> safeDouble(p.getAmount()))
                .sum();

        return FinancialSummaryResponse.builder()
                .totalInvoices((long) invoices.size())
                .totalInvoiced(totalInvoiced)
                .totalPaid(totalPaid)
                .totalOutstanding(totalInvoiced - totalPaid)
                .build();
    }

    public TransactionSummaryResponse getTransactionsSummary() {
        List<Transaction> transactions = transactionRepository.findAll();
        DateTimeFormatter periodFormatter = DateTimeFormatter.ofPattern("yyyy-MM");

        Map<String, TransactionTypeSummary> byType = new HashMap<>();
        Map<String, TransactionPeriodSummary> byPeriod = new HashMap<>();

        long totalTransactions = 0;
        double totalAmount = 0;

        for (Transaction transaction : transactions) {
            totalTransactions++;
            totalAmount += safeDouble(transaction.getAmount());

            String typeKey = transaction.getApiEndpoint() != null ? transaction.getApiEndpoint() : "UNKNOWN";
            TransactionTypeSummary typeSummary = byType.getOrDefault(typeKey,
                    TransactionTypeSummary.builder()
                            .apiEndpoint(typeKey)
                            .totalTransactions(0L)
                            .totalAmount(0d)
                            .build()
            );
            typeSummary.setTotalTransactions(typeSummary.getTotalTransactions() + 1);
            typeSummary.setTotalAmount(typeSummary.getTotalAmount() + safeDouble(transaction.getAmount()));
            byType.put(typeKey, typeSummary);

            LocalDateTime dateTime = transaction.getTimestamp() != null ? transaction.getTimestamp() : transaction.getCreatedAt();
            if (dateTime != null) {
                String periodKey = dateTime.format(periodFormatter);
                TransactionPeriodSummary periodSummary = byPeriod.getOrDefault(periodKey,
                        TransactionPeriodSummary.builder()
                                .period(periodKey)
                                .totalTransactions(0L)
                                .totalAmount(0d)
                                .build()
                );
                periodSummary.setTotalTransactions(periodSummary.getTotalTransactions() + 1);
                periodSummary.setTotalAmount(periodSummary.getTotalAmount() + safeDouble(transaction.getAmount()));
                byPeriod.put(periodKey, periodSummary);
            }
        }

        return TransactionSummaryResponse.builder()
                .totalTransactions(totalTransactions)
                .totalAmount(totalAmount)
                .byType(byType.values().stream()
                        .sorted(Comparator.comparing(TransactionTypeSummary::getTotalTransactions).reversed())
                        .collect(Collectors.toList()))
                .byPeriod(byPeriod.values().stream()
                        .sorted(Comparator.comparing(TransactionPeriodSummary::getPeriod))
                        .collect(Collectors.toList()))
                .build();
    }

    private boolean isPaid(Invoice invoice) {
        if (invoice.getStatus() == null) {
            return false;
        }
        return "PAID".equalsIgnoreCase(invoice.getStatus());
    }

    private double safeDouble(Double value) {
        return value != null ? value : 0d;
    }
}
