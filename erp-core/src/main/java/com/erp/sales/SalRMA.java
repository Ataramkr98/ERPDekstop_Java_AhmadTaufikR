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
 * Return merchandise authorisation (M-SAL-009). Linked to the original delivery or invoice
 * line; the disposition drives a credit memo or a replacement order.
 */
@Entity(name = "SalRMA")
@Table(name = "sal_rma")
public class SalRMA extends BaseEntity {

    @Column(name = "rma_number", length = 40, nullable = false)
    public String rmaNumber;

    @Column(name = "customer_id", nullable = false)
    public Long customerId;

    @Column(name = "order_id")
    public Long orderId;

    @Column(name = "invoice_id")
    public Long invoiceId;

    @Column(name = "delivery_id")
    public Long deliveryId;

    @Column(name = "item_id")
    public Long itemId;

    @Column(name = "rma_date", nullable = false)
    public LocalDate rmaDate;

    /**
     * DAMAGED, WRONG_ITEM, DEFECTIVE, NOT_AS_DESCRIBED, OTHER.
     */
    @Column(name = "reason_code", length = 40)
    public String reasonCode;

    @Column(name = "quantity", precision = 9, scale = 6)
    public BigDecimal quantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "disposition", length = 40)
    public RmaDisposition disposition;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public RmaStatus status;

    @Column(name = "replacement_order_id")
    public Long replacementOrderId;

    @Column(name = "credit_memo_invoice_id")
    public Long creditMemoInvoiceId;

    /**
     * Service ticket that raised this RMA (M-SVC-006).
     */
    @Column(name = "service_ticket_id")
    public Long serviceTicketId;

    @Column(name = "resolution_notes")
    public String resolutionNotes;

    @Override
    public String displayLabel() {
        return rmaNumber;
    }

}
