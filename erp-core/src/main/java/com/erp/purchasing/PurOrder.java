package com.erp.purchasing;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Purchase order header (M-PUR-003). Created from an approved requisition, an RFQ award, or
 * directly; every revision is tracked.
 */
@Entity(name = "PurOrder")
@Table(name = "pur_order")
public class PurOrder extends BaseEntity {

    @Column(name = "order_number", length = 40, nullable = false)
    public String orderNumber;

    @Column(name = "vendor_id", nullable = false)
    public Long vendorId;

    @Column(name = "order_date", nullable = false)
    public LocalDate orderDate;

    @Column(name = "required_date")
    public LocalDate requiredDate;

    @Column(name = "promised_date")
    public LocalDate promisedDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public PoStatus status;

    @Column(name = "currency", length = 3)
    public String currency;

    @Column(name = "exchange_rate", precision = 9, scale = 6)
    public BigDecimal exchangeRate;

    @Column(name = "subtotal", precision = 19, scale = 4)
    public BigDecimal subtotal;

    @Column(name = "tax_amount", precision = 19, scale = 4)
    public BigDecimal taxAmount;

    @Column(name = "discount_amount", precision = 19, scale = 4)
    public BigDecimal discountAmount;

    @Column(name = "total_amount", precision = 19, scale = 4)
    public BigDecimal totalAmount;

    @Column(name = "received_amount", precision = 19, scale = 4)
    public BigDecimal receivedAmount;

    @Column(name = "invoiced_amount", precision = 19, scale = 4)
    public BigDecimal invoicedAmount;

    @Column(name = "warehouse_id")
    public Long warehouseId;

    @Column(name = "requisition_id")
    public Long requisitionId;

    @Column(name = "rfq_id")
    public Long rfqId;

    @Column(name = "buyer_employee_id")
    public Long buyerEmployeeId;

    @Column(name = "revision")
    public Integer revision;

    @Column(name = "approved_by", length = 120)
    public String approvedBy;

    @Column(name = "approved_at")
    public Instant approvedAt;

    @Column(name = "payment_terms")
    public String paymentTerms;

    @Column(name = "notes")
    public String notes;

    @Override
    public String displayLabel() {
        return orderNumber;
    }

}
