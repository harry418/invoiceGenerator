package com.demo.invoiceGenerator.controllers;

import com.demo.invoiceGenerator.entity.Invoice;
import com.demo.invoiceGenerator.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
@Tag(name = "Invoice API", description = "Operations related to invoices")
public class InvoiceController {
    private final InvoiceService invoiceService;

    @PostMapping
    @Operation(summary = "Create a new invoice")
    public Invoice createInvoice(@RequestBody Invoice invoice) {
        return invoiceService.createInvoice(invoice);
    }

    // Get invoice by ID
    @GetMapping("/{id}")
    @Operation(summary = "Get invoice by ID")
    public Invoice getInvoice(@PathVariable UUID id) {
        return invoiceService.getInvoice(id);
    }

    // Issue invoice (change status to ISSUED)
    @PutMapping("/{id}/issue")
    public Invoice issueInvoice(@PathVariable UUID id) {
        return invoiceService.issueInvoice(id);
    }

    // Mark invoice as PAID
    @PutMapping("/{id}/pay")
    public Invoice markAsPaid(@PathVariable UUID id) {
        return invoiceService.markAsPaid(id);
    }

    // Cancel invoice
    @DeleteMapping("/{id}/cancel")
    public void cancelInvoice(@PathVariable UUID id) {
        invoiceService.cancelInvoice(id);
    }

    // Export invoice (JSON strategy)
    @GetMapping("/{id}/export")
    @Operation(summary = "Export invoice as JSON")
    public String exportInvoice(@PathVariable UUID id) {
        return invoiceService.exportInvoice(id);
    }


}
