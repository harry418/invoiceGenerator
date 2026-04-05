package com.demo.invoiceGenerator.service;

import com.demo.invoiceGenerator.entity.Invoice;
import com.demo.invoiceGenerator.enums.InvoiceStatus;
import com.demo.invoiceGenerator.repository.InvoiceRepository;
import com.demo.invoiceGenerator.strategy.InvoiceExportStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceExportStrategy exportStrategy;

    public Invoice createInvoice(Invoice invoice) {
        log.info("Creating invoice for customer {}", invoice.getCustomerId());
        invoice.setStatus(InvoiceStatus.DRAFT);
        return invoiceRepository.save(invoice);
    }

    @Cacheable(value = "invoices", key = "#invoiceId")
    public Invoice getInvoice(UUID invoiceId) {
        log.debug("Fetching invoice {} from DB (cache miss)", invoiceId);
        return invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> {
                    log.warn("Invoice {} not found", invoiceId);
                    return new RuntimeException("Invoice not found");
                });
    }

    @CachePut(value = "invoices", key = "#invoiceId")
    public Invoice issueInvoice(UUID invoiceId) {
        Invoice invoice = getInvoice(invoiceId);
        log.info("Issuing invoice {}", invoiceId);
        invoice.setStatus(InvoiceStatus.ISSUED);
        return invoiceRepository.save(invoice);
    }

    @CachePut(value = "invoices", key = "#invoiceId")
    public Invoice markAsPaid(UUID invoiceId) {
        Invoice invoice = getInvoice(invoiceId);
        log.info("Marking invoice {} as PAID", invoiceId);
        invoice.setStatus(InvoiceStatus.PAID);
        return invoiceRepository.save(invoice);
    }

    @CacheEvict(value = "invoices", key = "#invoiceId")
    public void cancelInvoice(UUID invoiceId) {
        Invoice invoice = getInvoice(invoiceId);
        log.info("Cancelling invoice {}", invoiceId);
        invoice.setStatus(InvoiceStatus.CANCELLED);
        invoiceRepository.save(invoice);
        // Evicted from cache since cancelled invoices are not reused
    }

    public String exportInvoice(UUID invoiceId) {
        Invoice invoice = getInvoice(invoiceId);
        log.info("Exporting invoice {} using {}", invoiceId, exportStrategy.getClass().getSimpleName());
        return exportStrategy.export(invoice);
    }
}