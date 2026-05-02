package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, String> {

    // Find all invoices by status (e.g. "PAID", "PENDING")
    List<Invoice> findByStatus(String status);
}
