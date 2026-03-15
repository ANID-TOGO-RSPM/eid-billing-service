package com.billing.billing_api.repository;

import com.billing.billing_api.entity.Partner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerRepository extends JpaRepository<Partner, Long> {

    boolean existsByRepresentativeEmail(String representativeEmail);

    boolean existsByEntityName(String entityName);

}
