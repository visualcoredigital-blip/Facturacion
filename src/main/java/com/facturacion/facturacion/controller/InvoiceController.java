package com.facturacion.facturacion.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.facturacion.facturacion.dto.InvoiceFilterRequest;
import com.facturacion.facturacion.dto.InvoiceRequest;
import com.facturacion.facturacion.model.Invoice;
import com.facturacion.facturacion.service.InvoiceService;
import com.facturacion.facturacion.dto.UpdateInvoiceRequest;
import com.facturacion.facturacion.dto.InvoiceResponse;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@Validated
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @GetMapping
    public ResponseEntity<List<InvoiceResponse>> getInvoices(
        InvoiceFilterRequest filter
    ) {

        List<InvoiceResponse> response =
            invoiceService.getInvoices(filter);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Invoice> createInvoice(
        @Valid @RequestBody InvoiceRequest request
    ) {

        Invoice invoice = invoiceService.createInvoice(request);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(invoice);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvoice(
        @PathVariable Long id
    ) {

        invoiceService.deleteInvoice(id);

        return ResponseEntity.noContent().build();
    }    

    @PutMapping("/{id}")
    public ResponseEntity<Invoice> updateInvoice(
        @PathVariable Long id,
        @Valid @RequestBody UpdateInvoiceRequest request
    ) {

        Invoice updatedInvoice = invoiceService.updateInvoice(
            id,
            request
        );

        return ResponseEntity.ok(updatedInvoice);
    }
    
}
