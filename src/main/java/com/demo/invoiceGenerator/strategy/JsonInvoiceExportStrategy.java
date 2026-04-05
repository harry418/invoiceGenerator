package com.demo.invoiceGenerator.strategy;

import com.demo.invoiceGenerator.entity.Invoice;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component("jsonStrategy")
public class JsonInvoiceExportStrategy implements InvoiceExportStrategy{
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String export(Invoice invoice) {
        try {
            log.info("Exporting invoice {} to JSON", invoice.getInvoiceId());
            return objectMapper.writeValueAsString(invoice);
        } catch (Exception e) {
            log.error("Error exporting invoice {} to JSON", invoice.getInvoiceId(), e);
            throw new RuntimeException("Error exporting invoice to JSON", e);
        }
    }

}
