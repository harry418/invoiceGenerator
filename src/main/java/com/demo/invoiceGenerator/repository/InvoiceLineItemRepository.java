package com.demo.invoiceGenerator.repository;

import com.demo.invoiceGenerator.entity.InvoiceLineItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface InvoiceLineItemRepository extends JpaRepository<InvoiceLineItem, UUID> {

    // Find all line items for a given invoice
    List<InvoiceLineItem> findByInvoice_InvoiceId(UUID invoiceId);
}
