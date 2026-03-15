package com.billing.billing_api.repository;

import com.billing.billing_api.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByPartnerApplicationIdAndTimestampBetween(
            Long partnerId,
            LocalDateTime start,
            LocalDateTime end
    );
}
