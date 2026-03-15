package com.billing.billing_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PartnerResponse {

    private Long id;

    private String representativeLastName;
    private String representativeFirstName;
    private String representativeEmail;

    private String entityName;
    private String entityEmail;
    private String entityPhone;
}
