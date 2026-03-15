package com.billing.billing_api.dto;

import lombok.Data;

@Data
public class PartnerRequest {

    private String representativeLastName;
    private String representativeFirstName;
    private String representativeEmail;
    private String representativePhone;

    private String entityId;
    private String entityName;
    private String entityTaxId;
    private String businessActivityDomain;

    private String entityEmail;
    private String entityPhone;
    private String entityAddress;
    private String ipAddressRange;
    private String entityLogo;

    private Boolean vatExemption;
}
