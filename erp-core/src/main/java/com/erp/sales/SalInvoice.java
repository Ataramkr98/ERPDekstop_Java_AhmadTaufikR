package com.erp.sales;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Customer invoice, the AR document (M-FIN-004). Generated from a delivery, a project milestone
 * or entered manually.
 */
@Entity(name = "SalInvoice")
@Table(name = "sal_invoice")
public class SalInvoice extends BaseEntity {

    @Column(name = "invoice_number", length = 40, nullable = false)
    public String invoiceNumber;

    @Column(name = "customer_id", nullable = false)
    public Long customerId;

    @Column(name = "order_id")
    public Long orderId;

    @Column(name = "delivery_id")
    public Long deliveryId;

    @Column(name = "invoice_date", nullable = false)
    public LocalDate invoiceDate;

    @Column(name = "due_date")
    public LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public InvoiceStatus status = InvoiceStatus.DRAFT;

    @Column(name = "currency", length = 3)
    public String currency;

    @Column(name = "exchange_rate", precision = 9, scale = 6)
    public BigDecimal exchangeRate;

    @Column(name = "subtotal", precision = 19, scale = 4)
    public BigDecimal subtotal;

    @Column(name = "discount_amount", precision = 19, scale = 4)
    public BigDecimal discountAmount;

    @Column(name = "tax_amount", precision = 19, scale = 4)
    public BigDecimal taxAmount;

    @Column(name = "total_amount", precision = 19, scale = 4)
    public BigDecimal totalAmount;

    @Column(name = "paid_amount", precision = 19, scale = 4)
    public BigDecimal paidAmount;

    @Column(name = "balance_amount", precision = 19, scale = 4)
    public BigDecimal balanceAmount;

    @Column(name = "journal_entry_id")
    public Long journalEntryId;

    /**
     * DELIVERY, MILESTONE, MANUAL, SERVICE.
     */
    @Column(name = "source_type", length = 30)
    public String sourceType;

    @Column(name = "notes")
    public String notes;

    @Override
    public String displayLabel() {
        return invoiceNumber;
    }

}
