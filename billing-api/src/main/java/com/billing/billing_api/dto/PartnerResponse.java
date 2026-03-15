package com.billing.billing_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PartnerResponse {
    private Long applicationId;
    private String applicationName;
    private PartnerInfoResponse info;
}
