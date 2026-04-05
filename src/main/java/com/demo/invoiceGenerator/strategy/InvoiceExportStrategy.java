package com.demo.invoiceGenerator.strategy;

import com.demo.invoiceGenerator.entity.Invoice;

public interface InvoiceExportStrategy {
    String export(Invoice invoice);
}
