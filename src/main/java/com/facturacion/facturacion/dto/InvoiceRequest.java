package com.facturacion.facturacion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.facturacion.facturacion.model.enums.Country;
import com.facturacion.facturacion.model.enums.CurrencyType;
import com.facturacion.facturacion.model.enums.Incoterm;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class InvoiceRequest {

    @NotBlank(message = "Número factura obligatorio")
    private String numeroFactura;

    @NotNull(message = "Fecha emisión obligatoria")
    private LocalDate fechaEmision;

    @NotNull(message = "Fecha vencimiento obligatoria")
    private LocalDate fechaVencimiento;

    @NotNull(message = "Tipo moneda obligatorio")
    private CurrencyType tipoMoneda;

    @NotNull(message = "Incoterm obligatorio")
    private Incoterm incoterm;

    @NotNull(message = "País origen obligatorio")
    private Country paisOrigen;

    @NotNull(message = "País destino obligatorio")
    private Country paisDestino;

    @NotNull(message = "FOB obligatorio")
    private BigDecimal fob;

    @NotNull(message = "Proveedor obligatorio")
    private Long supplierId;

    @NotEmpty(message = "Debe existir al menos un detalle")
    private List<InvoiceDetailRequest> detalles;

    public InvoiceRequest() {
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public CurrencyType getTipoMoneda() {
        return tipoMoneda;
    }

    public Incoterm getIncoterm() {
        return incoterm;
    }

    public Country getPaisOrigen() {
        return paisOrigen;
    }

    public Country getPaisDestino() {
        return paisDestino;
    }

    public BigDecimal getFob() {
        return fob;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public List<InvoiceDetailRequest> getDetalles() {
        return detalles;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setTipoMoneda(CurrencyType tipoMoneda) {
        this.tipoMoneda = tipoMoneda;
    }

    public void setIncoterm(Incoterm incoterm) {
        this.incoterm = incoterm;
    }

    public void setPaisOrigen(Country paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public void setPaisDestino(Country paisDestino) {
        this.paisDestino = paisDestino;
    }

    public void setFob(BigDecimal fob) {
        this.fob = fob;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public void setDetalles(List<InvoiceDetailRequest> detalles) {
        this.detalles = detalles;
    }
}