package com.facturacion.facturacion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.facturacion.facturacion.model.enums.Country;
import com.facturacion.facturacion.model.enums.CurrencyType;
import com.facturacion.facturacion.model.enums.Incoterm;

public class InvoiceResponse {

    private Long id;

    private String numeroFactura;

    private LocalDate fechaEmision;

    private LocalDate fechaVencimiento;

    private CurrencyType tipoMoneda;

    private Incoterm incoterm;

    private Country paisOrigen;

    private Country paisDestino;

    private BigDecimal fob;

    private String rutProveedor;

    private String nombreProveedor;

    private List<InvoiceDetailResponse> detalles;

    public InvoiceResponse() {
    }

    public Long getId() {
        return id;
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

    public String getRutProveedor() {
        return rutProveedor;
    }

    public String getNombreProveedor() {
        return nombreProveedor;
    }

    public List<InvoiceDetailResponse> getDetalles() {
        return detalles;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setRutProveedor(String rutProveedor) {
        this.rutProveedor = rutProveedor;
    }

    public void setNombreProveedor(String nombreProveedor) {
        this.nombreProveedor = nombreProveedor;
    }

    public void setDetalles(List<InvoiceDetailResponse> detalles) {
        this.detalles = detalles;
    }
}