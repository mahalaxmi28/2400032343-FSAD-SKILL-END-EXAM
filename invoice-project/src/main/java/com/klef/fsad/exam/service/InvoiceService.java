package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Invoice;

import java.util.List;

public interface InvoiceService {

    // Operation 1 – Add Invoice (POST)
    String addInvoice(Invoice invoice);

    // Operation 2 – Get all Invoices (GET)
    List<Invoice> getAllInvoices();
}
