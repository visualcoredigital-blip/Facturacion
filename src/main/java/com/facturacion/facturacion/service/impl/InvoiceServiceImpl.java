package com.facturacion.facturacion.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.facturacion.facturacion.dto.InvoiceDetailRequest;
import com.facturacion.facturacion.dto.InvoiceRequest;
import com.facturacion.facturacion.model.Invoice;
import com.facturacion.facturacion.model.InvoiceDetail;
import com.facturacion.facturacion.model.Supplier;
import com.facturacion.facturacion.repository.InvoiceRepository;
import com.facturacion.facturacion.repository.SupplierRepository;
import com.facturacion.facturacion.service.InvoiceService;
import com.facturacion.facturacion.dto.UpdateInvoiceRequest;
import com.facturacion.facturacion.dto.InvoiceDetailResponse;
import com.facturacion.facturacion.dto.InvoiceFilterRequest;
import com.facturacion.facturacion.dto.InvoiceResponse;
import com.facturacion.facturacion.model.Invoice;
import com.facturacion.facturacion.model.InvoiceDetail;
import com.facturacion.facturacion.model.enums.CurrencyType;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final SupplierRepository supplierRepository;

    public InvoiceServiceImpl(
        InvoiceRepository invoiceRepository,
        SupplierRepository supplierRepository
    ) {
        this.invoiceRepository = invoiceRepository;
        this.supplierRepository = supplierRepository;
    }

    @Override
    public List<InvoiceResponse> getInvoices(
        InvoiceFilterRequest filter
    ) {

        List<Invoice> invoices = invoiceRepository.findInvoicesByFilters(
            filter.getRutProveedor(),
            filter.getFechaDesde(),
            filter.getFechaHasta(),
            filter.getNumeroFactura(),
            filter.getFob(),
            filter.getTipoMoneda()
        );

        return invoices.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Override
    public Invoice createInvoice(InvoiceRequest request) {

        if (invoiceRepository.existsByNumeroFactura(request.getNumeroFactura())) {
            throw new IllegalArgumentException(
                "Ya existe una factura con ese número"
            );
        }

        Supplier supplier = supplierRepository.findById(request.getSupplierId())
            .orElseThrow(() ->
                new IllegalArgumentException("Proveedor no existe")
            );

        Invoice invoice = new Invoice();

        invoice.setNumeroFactura(request.getNumeroFactura());
        invoice.setFechaEmision(request.getFechaEmision());
        invoice.setFechaVencimiento(request.getFechaVencimiento());
        invoice.setTipoMoneda(request.getTipoMoneda());
        invoice.setIncoterm(request.getIncoterm());
        invoice.setPaisOrigen(request.getPaisOrigen());
        invoice.setPaisDestino(request.getPaisDestino());
        invoice.setFechaCreacion(LocalDateTime.now());
        invoice.setFob(request.getFob());
        invoice.setSupplier(supplier);

        if (!invoice.tieneFechasValidas()) {
            throw new IllegalArgumentException(
                "Las fechas de la factura no son válidas"
            );
        }

        List<InvoiceDetail> detalles = new ArrayList<>();

        for (InvoiceDetailRequest detailRequest : request.getDetalles()) {

            InvoiceDetail detail = new InvoiceDetail();

            detail.setDescripcionProducto(
                detailRequest.getDescripcionProducto()
            );

            detail.setCantidad(detailRequest.getCantidad());

            detail.setPrecioUnitario(
                detailRequest.getPrecioUnitario()
            );

            detail.calcularMonto();

            detalles.add(detail);
        }

        invoice.setDetalles(detalles);

        if (!invoice.tieneDetallesValidos()) {
            throw new IllegalArgumentException(
                "La factura debe tener al menos un detalle"
            );
        }

        return invoiceRepository.save(invoice);
    }

    @Override
    public void deleteInvoice(Long id) {

        Invoice invoice = invoiceRepository
            .findByIdAndEliminadoFalse(id)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Factura no encontrada"
                )
            );

        invoice.setEliminado(true);

        invoiceRepository.save(invoice);
    }

    @Override
    public Invoice updateInvoice(Long id, UpdateInvoiceRequest request ) {

        Invoice invoice = invoiceRepository
            .findByIdAndEliminadoFalse(id)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Factura no encontrada"
                )
            );

        if (request.getFechaEmision() != null) {
            invoice.setFechaEmision(
                request.getFechaEmision()
            );
        }

        if (request.getFechaVencimiento() != null) {
            invoice.setFechaVencimiento(
                request.getFechaVencimiento()
            );
        }

        if (request.getFob() != null) {
            invoice.setFob(
                request.getFob()
            );
        }

        if (request.getTipoMoneda() != null) {
            invoice.setTipoMoneda(
                request.getTipoMoneda()
            );
        }

        if (!invoice.tieneFechasValidas()) {
            throw new IllegalArgumentException(
                "Las fechas de la factura no son válidas"
            );
        }

        return invoiceRepository.save(invoice);
    }

    private InvoiceResponse mapToResponse(Invoice invoice) {

        InvoiceResponse response = new InvoiceResponse();

        response.setId(invoice.getId());
        response.setNumeroFactura(invoice.getNumeroFactura());
        response.setFechaEmision(invoice.getFechaEmision());
        response.setFechaVencimiento(invoice.getFechaVencimiento());
        response.setTipoMoneda(invoice.getTipoMoneda());
        response.setIncoterm(invoice.getIncoterm());
        response.setPaisOrigen(invoice.getPaisOrigen());
        response.setPaisDestino(invoice.getPaisDestino());
        response.setFob(invoice.getFob());

        response.setRutProveedor(
            invoice.getSupplier().getRut()
        );

        response.setNombreProveedor(
            invoice.getSupplier().getNombre()
        );

        List<InvoiceDetailResponse> detalles =
            invoice.getDetalles()
                .stream()
                .map(this::mapDetailToResponse)
                .collect(Collectors.toList());

        response.setDetalles(detalles);

        return response;
    }

    private InvoiceDetailResponse mapDetailToResponse(
        InvoiceDetail detail
    ) {

        InvoiceDetailResponse response =
            new InvoiceDetailResponse();

        response.setDescripcionProducto(
            detail.getDescripcionProducto()
        );

        response.setCantidad(detail.getCantidad());

        response.setPrecioUnitario(
            detail.getPrecioUnitario()
        );

        response.setMonto(detail.getMonto());

        return response;
    }    

}
