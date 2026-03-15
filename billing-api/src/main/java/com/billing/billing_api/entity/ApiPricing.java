package com.billing.billing_api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "api_pricing")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiPricing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String endpointName;

    private Double unitPrice;

    private String description;
}
