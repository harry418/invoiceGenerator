package com.demo.invoiceGenerator.service;

import com.demo.invoiceGenerator.entity.Invoice;
import com.demo.invoiceGenerator.enums.InvoiceStatus;
import com.demo.invoiceGenerator.repository.InvoiceRepository;
import com.demo.invoiceGenerator.strategy.InvoiceExportStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InvoiceServiceTest {
    @Mock
    private InvoiceRepository invoiceRepository;

    @Mock
    private InvoiceExportStrategy exportStrategy;

    @InjectMocks
    private InvoiceService invoiceService;

    private UUID invoiceId;
    private Invoice invoice;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        invoiceId = UUID.randomUUID();
        invoice = Invoice.builder()
                .invoiceId(invoiceId)
                .customerId(UUID.randomUUID())
                .status(InvoiceStatus.DRAFT)
                .build();
    }

    @Test
    void testCreateInvoice() {
        when(invoiceRepository.save(any(Invoice.class))).thenReturn(invoice);
        Invoice created = invoiceService.createInvoice(invoice);
        assertEquals(InvoiceStatus.DRAFT, created.getStatus());
        verify(invoiceRepository, times(1)).save(invoice);
    }

    @Test
    void testGetInvoice() {
        when(invoiceRepository.findById(invoiceId)).thenReturn(Optional.of(invoice));
        Invoice found = invoiceService.getInvoice(invoiceId);

        assertEquals(invoiceId, found.getInvoiceId());
        verify(invoiceRepository, times(1)).findById(invoiceId);
    }

    @Test
    void testExportInvoice() {
        when(invoiceRepository.findById(invoiceId)).thenReturn(Optional.of(invoice));
        when(exportStrategy.export(invoice)).thenReturn("{\"invoiceId\":\"" + invoiceId + "\"}");

        String exported = invoiceService.exportInvoice(invoiceId);

        assertTrue(exported.contains(invoiceId.toString()));
        verify(exportStrategy, times(1)).export(invoice);
    }

}
