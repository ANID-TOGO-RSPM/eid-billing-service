package com.billing.billing_api.service;

import com.billing.billing_api.dto.PartnerRequest;
import com.billing.billing_api.dto.PartnerResponse;
import com.billing.billing_api.entity.Partner;
import com.billing.billing_api.mapper.PartnerMapper;
import com.billing.billing_api.repository.PartnerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PartnerService {

    private final PartnerRepository partnerRepository;

    public PartnerService(PartnerRepository partnerRepository) {
        this.partnerRepository = partnerRepository;
    }

    public PartnerResponse createPartner(PartnerRequest request) {

        if (partnerRepository.existsByApplicationName(request.getApplicationName())) {
            throw new RuntimeException("Application name already exists");
        }

        Partner partner = PartnerMapper.toEntity(request);

        partner = partnerRepository.save(partner);

        return PartnerMapper.toResponse(partner);
    }

    public List<PartnerResponse> getAllPartners() {

        return partnerRepository.findAll()
                .stream()
                .map(PartnerMapper::toResponse)
                .collect(Collectors.toList());
    }
}
