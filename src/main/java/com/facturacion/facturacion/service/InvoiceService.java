package com.facturacion.facturacion.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.facturacion.facturacion.dto.InvoiceFilterRequest;
import com.facturacion.facturacion.dto.InvoiceRequest;
import com.facturacion.facturacion.dto.InvoiceResponse;
import com.facturacion.facturacion.dto.UpdateInvoiceRequest;
import com.facturacion.facturacion.model.Invoice;
import com.facturacion.facturacion.model.enums.CurrencyType;

public interface InvoiceService {

    Invoice createInvoice(InvoiceRequest request);

    void deleteInvoice(Long id);

    Invoice updateInvoice(Long id, UpdateInvoiceRequest request);

    List<InvoiceResponse> getInvoices(
        InvoiceFilterRequest filter
    );

}
