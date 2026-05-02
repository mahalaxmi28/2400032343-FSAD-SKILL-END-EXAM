package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "invoice")
public class Invoice {

    // Invoice ID is manually provided and must NOT be null
    @Id
    @Column(name = "invoice_id", nullable = false, updatable = false)
    private String invoiceId;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "invoice_date", nullable = false)
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 50)
    private String status;           // e.g. PENDING, PAID, CANCELLED

    @Column(name = "amount", nullable = false)
    private double amount;

    @Column(name = "customer_email", length = 200)
    private String customerEmail;

    @Column(name = "description", length = 500)
    private String description;

    // -------------------------
    // Constructors
    // -------------------------
    public Invoice() {}

    public Invoice(String invoiceId, String name, LocalDate date, String status,
                   double amount, String customerEmail, String description) {
        this.invoiceId     = invoiceId;
        this.name          = name;
        this.date          = date;
        this.status        = status;
        this.amount        = amount;
        this.customerEmail = customerEmail;
        this.description   = description;
    }

    // -------------------------
    // Getters & Setters
    // -------------------------
    public String getInvoiceId()              { return invoiceId; }
    public void   setInvoiceId(String id)     { this.invoiceId = id; }

    public String getName()                   { return name; }
    public void   setName(String name)        { this.name = name; }

    public LocalDate getDate()                { return date; }
    public void      setDate(LocalDate date)  { this.date = date; }

    public String getStatus()                 { return status; }
    public void   setStatus(String status)    { this.status = status; }

    public double getAmount()                 { return amount; }
    public void   setAmount(double amount)    { this.amount = amount; }

    public String getCustomerEmail()                    { return customerEmail; }
    public void   setCustomerEmail(String customerEmail){ this.customerEmail = customerEmail; }

    public String getDescription()                  { return description; }
    public void   setDescription(String description){ this.description = description; }

    @Override
    public String toString() {
        return "Invoice{" +
               "invoiceId='"     + invoiceId     + '\'' +
               ", name='"        + name          + '\'' +
               ", date="         + date          +
               ", status='"      + status        + '\'' +
               ", amount="       + amount        +
               ", customerEmail='"+ customerEmail + '\'' +
               ", description='" + description   + '\'' +
               '}';
    }
}
