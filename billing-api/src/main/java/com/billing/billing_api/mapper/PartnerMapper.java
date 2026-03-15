package com.billing.billing_api.mapper;

import com.billing.billing_api.dto.PartnerRequest;
import com.billing.billing_api.dto.PartnerResponse;
import com.billing.billing_api.entity.Partner;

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
                .build();
    }
}
