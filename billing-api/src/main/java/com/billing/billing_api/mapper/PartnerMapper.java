package com.billing.billing_api.mapper;

import com.billing.billing_api.dto.PartnerRequest;
import com.billing.billing_api.dto.PartnerResponse;
import com.billing.billing_api.entity.Partner;

public class PartnerMapper {

    public static Partner toEntity(PartnerRequest request) {

        Partner partner = new Partner();

        partner.setRepresentativeLastName(request.getRepresentativeLastName());
        partner.setRepresentativeFirstName(request.getRepresentativeFirstName());
        partner.setRepresentativeEmail(request.getRepresentativeEmail());
        partner.setRepresentativePhone(request.getRepresentativePhone());

        partner.setEntityId(request.getEntityId());
        partner.setEntityName(request.getEntityName());
        partner.setEntityTaxId(request.getEntityTaxId());
        partner.setBusinessActivityDomain(request.getBusinessActivityDomain());

        partner.setEntityEmail(request.getEntityEmail());
        partner.setEntityPhone(request.getEntityPhone());
        partner.setEntityAddress(request.getEntityAddress());
        partner.setIpAddressRange(request.getIpAddressRange());
        partner.setEntityLogo(request.getEntityLogo());

        partner.setVatExemption(request.getVatExemption());

        return partner;
    }

    public static PartnerResponse toResponse(Partner partner) {

        return PartnerResponse.builder()
                .id(partner.getId())
                .representativeLastName(partner.getRepresentativeLastName())
                .representativeFirstName(partner.getRepresentativeFirstName())
                .representativeEmail(partner.getRepresentativeEmail())
                .entityName(partner.getEntityName())
                .entityEmail(partner.getEntityEmail())
                .entityPhone(partner.getEntityPhone())
                .build();
    }
}
