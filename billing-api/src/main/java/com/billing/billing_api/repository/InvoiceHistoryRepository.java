package com.billing.billing_api.repository;

import com.billing.billing_api.entity.InvoiceHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceHistoryRepository extends JpaRepository<InvoiceHistory, Long> {
}
