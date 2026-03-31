package com.billing.billing_api.repository;

import com.billing.billing_api.entity.Partner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface PartnerRepository extends JpaRepository<Partner, Long> {
    boolean existsByApplicationName(String applicationName);

    Page<Partner> findByApplicationNameContainingIgnoreCase(String applicationName, Pageable pageable);
}
