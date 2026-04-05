package com.demo.invoiceGenerator.enums;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


public enum InvoiceStatus {
    DRAFT,
    ISSUED,
    PAID,
    CANCELLED

    //TODO [Reverse Engineering] generate columns from DB
}