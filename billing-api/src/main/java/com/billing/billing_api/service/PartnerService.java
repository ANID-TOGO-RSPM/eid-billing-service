package com.billing.billing_api.service;

import com.billing.billing_api.dto.PartnerDTO;
import com.billing.billing_api.dto.PartnerRequest;
import com.billing.billing_api.dto.PartnerResponse;
import com.billing.billing_api.entity.Partner;
import com.billing.billing_api.mapper.PartnerMapper;
import com.billing.billing_api.repository.PartnerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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

    public Page<PartnerDTO> getPartners(String applicationName, int page, int size, String sortBy, String direction) {
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        PageRequest pageable = PageRequest.of(page, size, sort);

        if (applicationName == null || applicationName.isBlank() || "null".equalsIgnoreCase(applicationName)) {
            return partnerRepository.findAll(pageable).map(PartnerMapper::toDto);
        }

        return partnerRepository.findByApplicationNameContainingIgnoreCase(applicationName, pageable)
                .map(PartnerMapper::toDto);
    }
}
