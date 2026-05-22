package com.facturacion.facturacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.facturacion.facturacion.model.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}