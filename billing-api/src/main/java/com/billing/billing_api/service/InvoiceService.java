package com.billing.billing_api.service;

import com.billing.billing_api.dto.InvoiceRequest;
import com.billing.billing_api.dto.InvoiceResponse;
import com.billing.billing_api.entity.ApiPricing;
import com.billing.billing_api.entity.Invoice;
import com.billing.billing_api.entity.Partner;
import com.billing.billing_api.entity.Transaction;
import com.billing.billing_api.mapper.InvoiceMapper;
import com.billing.billing_api.repository.ApiPricingRepository;
import com.billing.billing_api.repository.InvoiceRepository;
import com.billing.billing_api.repository.PartnerRepository;
import com.billing.billing_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final PartnerRepository partnerRepository;
    private final TransactionRepository transactionRepository;
    private final ApiPricingRepository apiPricingRepository;

    public InvoiceService(InvoiceRepository invoiceRepository,
                          PartnerRepository partnerRepository,
                          TransactionRepository transactionRepository,
                          ApiPricingRepository apiPricingRepository) {

        this.invoiceRepository = invoiceRepository;
        this.partnerRepository = partnerRepository;
        this.transactionRepository = transactionRepository;
        this.apiPricingRepository = apiPricingRepository;
    }

    public InvoiceResponse generateInvoice(InvoiceRequest request) {

        Partner partner = partnerRepository.findById(request.getPartnerId())
                .orElseThrow(() -> new RuntimeException("Partner not found"));

        LocalDateTime start = request.getPeriodStart().atStartOfDay();
        LocalDateTime end = request.getPeriodEnd().atTime(23,59,59);

        List<Transaction> transactions =
                transactionRepository.findByPartnerIdAndTimestampBetween(
                        partner.getId(),
                        start,
                        end
                );

        double totalHt = 0;

        for(Transaction t : transactions){

            ApiPricing pricing =
                    apiPricingRepository.findByEndpointName(t.getApiEndpoint());

            if(pricing != null){
                totalHt += pricing.getUnitPrice();
            }
        }

        double taxAmount = totalHt * request.getTaxRate() / 100;
        double totalTtc = totalHt + taxAmount;

        Invoice invoice = new Invoice();

        invoice.setPartner(partner);
        invoice.setInvoiceNumber(generateInvoiceNumber());
        invoice.setPeriodStart(request.getPeriodStart());
        invoice.setPeriodEnd(request.getPeriodEnd());
        invoice.setAmountHt(totalHt);
        invoice.setTaxRate(request.getTaxRate());
        invoice.setAmountTtc(totalTtc);
        invoice.setStatus("EMITTED");
        invoice.setCreatedAt(LocalDateTime.now());

        invoice = invoiceRepository.save(invoice);

        return InvoiceMapper.toResponse(invoice);
    }

    private String generateInvoiceNumber(){

        long count = invoiceRepository.count() + 1;

        return "INV-" + LocalDateTime.now().getYear() + "-" + count;
    }

    public List<InvoiceResponse> getAllInvoices(){

        return invoiceRepository.findAll()
                .stream()
                .map(InvoiceMapper::toResponse)
                .collect(Collectors.toList());
    }
}
