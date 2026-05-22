package com.facturacion.facturacion.dto;

import java.math.BigDecimal;

public class InvoiceDetailResponse {

    private String descripcionProducto;

    private Integer cantidad;

    private BigDecimal precioUnitario;

    private BigDecimal monto;

    public InvoiceDetailResponse() {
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

    public void setDescripcionProducto(String descripcionProducto) {
        this.descripcionProducto = descripcionProducto;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
}