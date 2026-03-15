package com.billing.billing_api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "infos_partners")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PartnerInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nif;

    @Column(name = "domaine_activite")
    private String domaineActivite;

    @Column(name = "email_entite")
    private String emailEntite;

    @Column(name = "adresse_entite")
    private String adresseEntite;

    @OneToOne
    @JoinColumn(name = "application_id", nullable = false, unique = true)
    private Partner partner;
}
