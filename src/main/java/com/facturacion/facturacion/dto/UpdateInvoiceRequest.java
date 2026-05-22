package com.facturacion.facturacion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.facturacion.facturacion.model.enums.CurrencyType;

import jakarta.validation.constraints.NotNull;

public class UpdateInvoiceRequest {

    private LocalDate fechaEmision;

    private LocalDate fechaVencimiento;

    private BigDecimal fob;

    private CurrencyType tipoMoneda;

    public UpdateInvoiceRequest() {
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public BigDecimal getFob() {
        return fob;
    }

    public CurrencyType getTipoMoneda() {
        return tipoMoneda;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setFob(BigDecimal fob) {
        this.fob = fob;
    }

    public void setTipoMoneda(CurrencyType tipoMoneda) {
        this.tipoMoneda = tipoMoneda;
    }
}
