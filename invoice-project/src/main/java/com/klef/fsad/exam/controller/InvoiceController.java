package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    // -----------------------------------------------
    // Operation 1 – Add Invoice
    // POST http://localhost:8080/api/invoice/add
    // Body: raw JSON
    // -----------------------------------------------
    @PostMapping("/add")
    public ResponseEntity<String> addInvoice(@RequestBody Invoice invoice) {
        try {
            String message = invoiceService.addInvoice(invoice);
            return ResponseEntity.status(HttpStatus.CREATED).body(message);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error adding invoice: " + ex.getMessage());
        }
    }

    // -----------------------------------------------
    // Operation 2 – Get All Invoices
    // GET http://localhost:8080/api/invoice/getall
    // -----------------------------------------------
    @GetMapping("/getall")
    public ResponseEntity<List<Invoice>> getAllInvoices() {
        List<Invoice> invoices = invoiceService.getAllInvoices();
        return ResponseEntity.ok(invoices);
    }
}
