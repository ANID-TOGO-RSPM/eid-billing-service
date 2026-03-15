package com.billing.billing_api.repository;

import com.billing.billing_api.entity.ApiPricing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApiPricingRepository extends JpaRepository<ApiPricing, Long> {

    ApiPricing findByEndpointName(String endpointName);

}
