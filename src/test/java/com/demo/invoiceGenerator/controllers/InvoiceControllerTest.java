package com.demo.invoiceGenerator.controllers;

import com.demo.invoiceGenerator.entity.Invoice;
import com.demo.invoiceGenerator.service.InvoiceService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(InvoiceController.class)
class InvoiceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InvoiceService invoiceService;
    @Test
    void testGetInvoice() throws Exception {
        UUID id = UUID.randomUUID();
        Invoice invoice = Invoice.builder()
                .invoiceId(id)
                .customerId(UUID.randomUUID())
                .build();

        Mockito.when(invoiceService.getInvoice(id)).thenReturn(invoice);

        mockMvc.perform(get("/api/invoices/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.invoiceId").value(id.toString()));
    }

    @Test
    void testExportInvoice() throws Exception {
        UUID id = UUID.randomUUID();
        String jsonExport = "{\"invoiceId\":\"" + id + "\"}";

        Mockito.when(invoiceService.exportInvoice(id)).thenReturn(jsonExport);

        mockMvc.perform(get("/api/invoices/" + id + "/export"))
                .andExpect(status().isOk())
                .andExpect(content().string(jsonExport));
    }

}