package com.billing.billing_api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PartnerInfoResponse {
    private Long id;
    private Long applicationId;
    private String nif;
    private String domaineActivite;
    private String emailEntite;
    private String adresseEntite;
}
