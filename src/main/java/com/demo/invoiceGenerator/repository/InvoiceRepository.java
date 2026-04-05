package com.demo.invoiceGenerator.repository;

import com.demo.invoiceGenerator.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, UUID> {

    // Find invoice by idempotent key (to prevent duplicates)
    Optional<Invoice> findByIdempotentKey(String idempotentKey);

    // Search invoices by customerId
    Optional<Invoice> findByCustomerId(UUID customerId);
}

