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
 * Quotation with revision history (M-SAL-002). One click converts an accepted quote into a
 * sales order carrying the pricing engine result across.
 */
@Entity(name = "SalQuotation")
@Table(name = "sal_quotation")
public class SalQuotation extends BaseEntity {

    @Column(name = "quote_number", length = 40, nullable = false)
    public String quoteNumber;

    @Column(name = "customer_id", nullable = false)
    public Long customerId;

    @Column(name = "quote_date", nullable = false)
    public LocalDate quoteDate;

    @Column(name = "valid_until")
    public LocalDate validUntil;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public QuotationStatus status;

    @Column(name = "revision")
    public Integer revision;

    @Column(name = "currency", length = 3)
    public String currency;

    @Column(name = "subtotal", precision = 19, scale = 4)
    public BigDecimal subtotal;

    @Column(name = "discount_amount", precision = 19, scale = 4)
    public BigDecimal discountAmount;

    @Column(name = "tax_amount", precision = 19, scale = 4)
    public BigDecimal taxAmount;

    @Column(name = "total_amount", precision = 19, scale = 4)
    public BigDecimal totalAmount;

    @Column(name = "salesperson_id")
    public Long salespersonId;

    /**
     * CRM opportunity this quote was raised from (M-CRM-009).
     */
    @Column(name = "opportunity_id")
    public Long opportunityId;

    @Column(name = "converted_order_id")
    public Long convertedOrderId;

    @Column(name = "terms_and_conditions")
    public String termsAndConditions;

    @Column(name = "notes")
    public String notes;

    @Override
    public String displayLabel() {
        return quoteNumber;
    }

}
