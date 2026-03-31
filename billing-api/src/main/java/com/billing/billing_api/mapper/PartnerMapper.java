package com.billing.billing_api.mapper;

import com.billing.billing_api.dto.PartnerInfoResponse;
import com.billing.billing_api.dto.PartnerDTO;
import com.billing.billing_api.dto.PartnerRequest;
import com.billing.billing_api.dto.PartnerResponse;
import com.billing.billing_api.entity.Partner;
import com.billing.billing_api.entity.PartnerInfo;

public class PartnerMapper {

    public static Partner toEntity(PartnerRequest request) {
        Partner partner = new Partner();
        partner.setApplicationName(request.getApplicationName());
        return partner;
    }

    public static PartnerResponse toResponse(Partner partner) {
        return PartnerResponse.builder()
                .applicationId(partner.getApplicationId())
                .applicationName(partner.getApplicationName())
                .info(toInfoResponse(partner))
                .build();
    }

    public static PartnerDTO toDto(Partner partner) {
        if (partner == null) {
            return null;
        }

        return PartnerDTO.builder()
                .applicationId(partner.getApplicationId())
                .applicationName(partner.getApplicationName())
                .info(toInfoResponse(partner))
                .build();
    }

    private static PartnerInfoResponse toInfoResponse(Partner partner) {
        if (partner == null) {
            return null;
        }

        PartnerInfo info = partner.getPartnerInfo();
        if (info == null) {
            return null;
        }

        return PartnerInfoResponse.builder()
                .id(info.getId())
                .applicationId(partner.getApplicationId())
                .nif(info.getNif())
                .domaineActivite(info.getDomaineActivite())
                .emailEntite(info.getEmailEntite())
                .adresseEntite(info.getAdresseEntite())
                .build();
    }
}
