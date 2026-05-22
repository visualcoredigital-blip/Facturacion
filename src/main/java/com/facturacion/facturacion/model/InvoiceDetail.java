package com.facturacion.facturacion.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "invoice_details")
public class InvoiceDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descripcionProducto;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal precioUnitario;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal monto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    @JsonIgnore
    private Invoice invoice;

    public InvoiceDetail() {
    }

    public Long getId() {
        return id;
    }

    public String getDescripcionProducto() {
        return descripcionProducto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setDescripcionProducto(String descripcionProducto) {
        this.descripcionProducto = descripcionProducto;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
        calcularMonto();
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
        calcularMonto();
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public void calcularMonto() {

        if (cantidad == null || precioUnitario == null) {
            this.monto = BigDecimal.ZERO;
            return;
        }

        this.monto = precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }
}