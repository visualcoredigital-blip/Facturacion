package com.facturacion.facturacion.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.facturacion.facturacion.model.enums.Incoterm;
import com.facturacion.facturacion.model.enums.Country;
import com.facturacion.facturacion.model.enums.CurrencyType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

@Entity
@Table(name = "invoices")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroFactura;

    @Column(nullable = false)
    private LocalDate fechaEmision;

    @Column(nullable = false)
    private LocalDate fechaVencimiento;

    @NotNull(message = "Tipo de moneda es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private CurrencyType tipoMoneda;

    @NotNull(message = "Incoterm es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Incoterm incoterm;

    @NotNull(message = "País de origen es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Country paisOrigen;

    @NotNull(message = "País destino es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Country paisDestino;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal fob;

    @Column(nullable = false)
    private Boolean eliminado = false;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "supplier_id", nullable = false)
    private Supplier supplier;

    @OneToMany(
        mappedBy = "invoice",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<InvoiceDetail> detalles = new ArrayList<>();

    public Invoice() {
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

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public BigDecimal getFob() {
        return fob;
    }

    public Boolean getEliminado() {
        return eliminado;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public List<InvoiceDetail> getDetalles() {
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

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void setFob(BigDecimal fob) {
        this.fob = fob;
    }

    public void setEliminado(Boolean eliminado) {
        this.eliminado = eliminado;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public void setDetalles(List<InvoiceDetail> detalles) {

        this.detalles = detalles;

        for (InvoiceDetail detalle : detalles) {
            detalle.setInvoice(this);
        }
    }

    public boolean tieneFechasValidas() {

        if (fechaEmision == null || fechaVencimiento == null) {
            return false;
        }

        return !fechaEmision.isAfter(fechaVencimiento);
    }

    public boolean tieneDetallesValidos() {
        return detalles != null && !detalles.isEmpty();
    }

}