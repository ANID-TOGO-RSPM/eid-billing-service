package com.billing.billing_api.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "partners")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Partner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Informations représentant
    private String representativeLastName;

    private String representativeFirstName;

    @Column(unique = true)
    private String representativeEmail;

    private String representativePhone;

    // Informations entité
    private String entityId;

    @Column(unique = true)
    private String entityName;

    private String entityTaxId;

    private String businessActivityDomain;

    private String entityEmail;

    private String entityPhone;

    private String entityAddress;

    private String ipAddressRange;

    private String entityLogo;

    private Boolean vatExemption;

    private LocalDate partnerCreationDate;

    // Relation avec Transaction
    @OneToMany(mappedBy = "partner", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Transaction> transactions;
}
