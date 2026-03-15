package com.billing.billing_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String invoiceNumber;

    @ManyToOne
    @JoinColumn(name = "partner_id")
    private Partner partner;

    private LocalDate periodStart;

    private LocalDate periodEnd;

    private Double amountHt;

    private Double taxRate;

    private Double amountTtc;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime modifiedAt;
}
