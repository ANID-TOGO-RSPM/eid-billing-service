package com.billing.billing_api.repository;

import com.billing.billing_api.entity.PartnerInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PartnerInfoRepository extends JpaRepository<PartnerInfo, Long> {
    Optional<PartnerInfo> findByPartnerApplicationId(Long applicationId);
    Optional<PartnerInfo> findByNif(String nif);
    Optional<PartnerInfo> findByEmailEntite(String emailEntite);
    boolean existsByNif(String nif);
    boolean existsByEmailEntite(String emailEntite);
}
