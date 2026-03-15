package com.billing.billing_api.service;

import com.billing.billing_api.dto.PartnerInfoRequest;
import com.billing.billing_api.dto.PartnerInfoResponse;
import com.billing.billing_api.entity.Partner;
import com.billing.billing_api.entity.PartnerInfo;
import com.billing.billing_api.repository.PartnerInfoRepository;
import com.billing.billing_api.repository.PartnerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PartnerInfoService {

    private final PartnerInfoRepository partnerInfoRepository;
    private final PartnerRepository partnerRepository;

    public PartnerInfoService(PartnerInfoRepository partnerInfoRepository,
                              PartnerRepository partnerRepository) {
        this.partnerInfoRepository = partnerInfoRepository;
        this.partnerRepository = partnerRepository;
    }

    public PartnerInfoResponse upsertInfo(Long applicationId, PartnerInfoRequest request) {
        Partner partner = partnerRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Partner not found"));

        PartnerInfo info = partnerInfoRepository.findByPartnerApplicationId(applicationId)
                .orElseGet(PartnerInfo::new);

        validateUniqueness(info.getId(), request);

        info.setPartner(partner);
        info.setNif(request.getNif());
        info.setDomaineActivite(request.getDomaineActivite());
        info.setEmailEntite(request.getEmailEntite());
        info.setAdresseEntite(request.getAdresseEntite());

        info = partnerInfoRepository.save(info);

        return mapToResponse(info);
    }

    public PartnerInfoResponse getInfo(Long applicationId) {
        PartnerInfo info = partnerInfoRepository.findByPartnerApplicationId(applicationId)
                .orElseThrow(() -> new RuntimeException("Partner info not found"));

        return mapToResponse(info);
    }

    public List<PartnerInfoResponse> listAllInfos() {
        return partnerInfoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private PartnerInfoResponse mapToResponse(PartnerInfo info) {
        return PartnerInfoResponse.builder()
                .id(info.getId())
                .applicationId(info.getPartner().getApplicationId())
                .nif(info.getNif())
                .domaineActivite(info.getDomaineActivite())
                .emailEntite(info.getEmailEntite())
                .adresseEntite(info.getAdresseEntite())
                .build();
    }

    private void validateUniqueness(Long currentId, PartnerInfoRequest request) {
        if (request.getNif() != null) {
            partnerInfoRepository.findByNif(request.getNif())
                    .filter(existing -> !existing.getId().equals(currentId))
                    .ifPresent(existing -> {
                        throw new RuntimeException("NIF already exists");
                    });
        }

        if (request.getEmailEntite() != null) {
            partnerInfoRepository.findByEmailEntite(request.getEmailEntite())
                    .filter(existing -> !existing.getId().equals(currentId))
                    .ifPresent(existing -> {
                        throw new RuntimeException("Email already exists");
                    });
        }
    }
}
