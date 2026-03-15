package com.billing.billing_api.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class InvoiceRequest {

    private Long partnerId;

    private LocalDate periodStart;

    private LocalDate periodEnd;

    private Double taxRate;
}
