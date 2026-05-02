package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    // -----------------------------------------------
    // Operation 1 – Add Invoice (POST)
    // -----------------------------------------------
    @Override
    public String addInvoice(Invoice invoice) {
        // Validate that Invoice ID is provided
        if (invoice.getInvoiceId() == null || invoice.getInvoiceId().trim().isEmpty()) {
            throw new IllegalArgumentException("Invoice ID must be provided manually and cannot be null or empty.");
        }

        // Check for duplicate ID
        if (invoiceRepository.existsById(invoice.getInvoiceId())) {
            throw new IllegalArgumentException(
                    "Invoice with ID '" + invoice.getInvoiceId() + "' already exists.");
        }

        invoiceRepository.save(invoice);
        return "Invoice added successfully with ID: " + invoice.getInvoiceId();
    }

    // -----------------------------------------------
    // Operation 2 – Get all Invoices (GET)
    // -----------------------------------------------
    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }
}
