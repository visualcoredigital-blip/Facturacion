package com.facturacion.facturacion.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.facturacion.facturacion.model.Invoice;
import com.facturacion.facturacion.model.enums.CurrencyType;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    boolean existsByNumeroFactura(String numeroFactura);

    Optional<Invoice> findByIdAndEliminadoFalse(Long id);

    @Query("""
        SELECT i
        FROM Invoice i
        WHERE i.eliminado = false
        AND i.supplier.rut = :rutProveedor

        AND (
            :fechaDesde IS NULL
            OR i.fechaEmision >= :fechaDesde
        )

        AND (
            :fechaHasta IS NULL
            OR i.fechaVencimiento <= :fechaHasta
        )

        AND (
            :numeroFactura IS NULL
            OR i.numeroFactura = :numeroFactura
        )

        AND (
            :fob IS NULL
            OR i.fob = :fob
        )

        AND (
            :tipoMoneda IS NULL
            OR i.tipoMoneda = :tipoMoneda
        )
    """)    
    List<Invoice> findInvoicesByFilters(
        @Param("rutProveedor") String rutProveedor,
        @Param("fechaDesde") LocalDate fechaDesde,
        @Param("fechaHasta") LocalDate fechaHasta,
        @Param("numeroFactura") String numeroFactura,
        @Param("fob") BigDecimal fob,
        @Param("tipoMoneda") CurrencyType tipoMoneda
    );
}