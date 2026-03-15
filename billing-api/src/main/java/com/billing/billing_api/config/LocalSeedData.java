package com.billing.billing_api.config;

import com.billing.billing_api.entity.ApiPricing;
import com.billing.billing_api.entity.Partner;
import com.billing.billing_api.entity.PartnerInfo;
import com.billing.billing_api.repository.ApiPricingRepository;
import com.billing.billing_api.repository.PartnerInfoRepository;
import com.billing.billing_api.repository.PartnerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("local")
public class LocalSeedData implements CommandLineRunner {

    private final PartnerRepository partnerRepository;
    private final PartnerInfoRepository partnerInfoRepository;
    private final ApiPricingRepository apiPricingRepository;

    public LocalSeedData(PartnerRepository partnerRepository,
                         PartnerInfoRepository partnerInfoRepository,
                         ApiPricingRepository apiPricingRepository) {
        this.partnerRepository = partnerRepository;
        this.partnerInfoRepository = partnerInfoRepository;
        this.apiPricingRepository = apiPricingRepository;
    }

    @Override
    public void run(String... args) {
        seedPartners();
        seedPricing();
    }

    private void seedPartners() {
        if (partnerRepository.count() > 0) {
            return;
        }

        Partner utb = Partner.builder()
                .applicationName("UTB")
                .build();

        Partner orabank = Partner.builder()
                .applicationName("ORABANK")
                .build();

        partnerRepository.saveAll(List.of(utb, orabank));

        PartnerInfo infoUtb = PartnerInfo.builder()
                .partner(utb)
                .nif("NIF-UTB-001")
                .domaineActivite("Banque")
                .emailEntite("contact@utb.tg")
                .adresseEntite("Lome")
                .build();

        partnerInfoRepository.save(infoUtb);
    }

    private void seedPricing() {
        if (apiPricingRepository.count() > 0) {
            return;
        }

        ApiPricing pricing = ApiPricing.builder()
                .endpointName("/v1/kyc")
                .unitPrice(1000d)
                .description("Tarif KYC")
                .build();

        apiPricingRepository.save(pricing);
    }
}
