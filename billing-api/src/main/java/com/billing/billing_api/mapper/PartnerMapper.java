package com.billing.billing_api.mapper;

import com.billing.billing_api.dto.PartnerInfoResponse;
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
        PartnerInfo info = partner.getPartnerInfo();
        PartnerInfoResponse infoResponse = null;
        if (info != null) {
            infoResponse = PartnerInfoResponse.builder()
                    .id(info.getId())
                    .applicationId(partner.getApplicationId())
                    .nif(info.getNif())
                    .domaineActivite(info.getDomaineActivite())
                    .emailEntite(info.getEmailEntite())
                    .adresseEntite(info.getAdresseEntite())
                    .build();
        }
        return PartnerResponse.builder()
                .applicationId(partner.getApplicationId())
                .applicationName(partner.getApplicationName())
                .info(infoResponse)
                .build();
    }
}
