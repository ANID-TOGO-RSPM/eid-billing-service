package com.billing.billing_api.dto;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class PartnerInfoRequest {
    private String nif;
    private String domaineActivite;
    @Email(message = "emailEntite must be a valid email")
    private String emailEntite;
    private String adresseEntite;
}
