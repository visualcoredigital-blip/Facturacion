package com.facturacion.facturacion.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class InvoiceTest {

    @Test
    void shouldReturnTrueWhenDatesAreValid() {

        Invoice invoice = new Invoice();

        invoice.setFechaEmision(
            LocalDate.of(2026, 5, 1)
        );

        invoice.setFechaVencimiento(
            LocalDate.of(2026, 5, 10)
        );

        assertTrue(invoice.tieneFechasValidas());
    }

    @Test
    void shouldReturnFalseWhenDueDateIsBeforeIssueDate() {

        Invoice invoice = new Invoice();

        invoice.setFechaEmision(
            LocalDate.of(2026, 5, 10)
        );

        invoice.setFechaVencimiento(
            LocalDate.of(2026, 5, 1)
        );

        assertFalse(invoice.tieneFechasValidas());
    }
}