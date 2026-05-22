package com.facturacion.facturacion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.facturacion.facturacion.model.enums.CurrencyType;

public class InvoiceFilterRequest {

    private String rutProveedor;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaDesde;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaHasta;

    private String numeroFactura;

    private BigDecimal fob;

    private CurrencyType tipoMoneda;

    public InvoiceFilterRequest() {
    }

    public String getRutProveedor() {
        return rutProveedor;
    }

    public LocalDate getFechaDesde() {
        return fechaDesde;
    }

    public LocalDate getFechaHasta() {
        return fechaHasta;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public BigDecimal getFob() {
        return fob;
    }

    public CurrencyType getTipoMoneda() {
        return tipoMoneda;
    }

    public void setRutProveedor(String rutProveedor) {
        this.rutProveedor = rutProveedor;
    }

    public void setFechaDesde(LocalDate fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    public void setFechaHasta(LocalDate fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public void setFob(BigDecimal fob) {
        this.fob = fob;
    }

    public void setTipoMoneda(CurrencyType tipoMoneda) {
        this.tipoMoneda = tipoMoneda;
    }
}