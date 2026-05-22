package com.facturacion.facturacion.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class InvoiceDetailTest {

    @Test
    void shouldCalculateMontoCorrectly() {

        InvoiceDetail detail = new InvoiceDetail();

        detail.setCantidad(5);
        detail.setPrecioUnitario(new BigDecimal("100"));

        detail.calcularMonto();

        assertEquals(
            new BigDecimal("500"),
            detail.getMonto()
        );
    }
}
