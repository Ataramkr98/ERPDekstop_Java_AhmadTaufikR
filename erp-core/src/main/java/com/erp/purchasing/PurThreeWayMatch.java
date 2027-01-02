package com.erp.purchasing;

import java.math.BigDecimal;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Tolerance check between PO, goods receipt and vendor invoice (M-PUR-005). A breach posts a
 * hold with a reason the AP clerk can act on.
 */
@Entity(name = "PurThreeWayMatch")
@Table(name = "pur_three_way_match")
public class PurThreeWayMatch extends BaseEntity {

    @Column(name = "invoice_id", nullable = false)
    public Long invoiceId;

    @Column(name = "invoice_line_id")
    public Long invoiceLineId;

    @Column(name = "order_line_id")
    public Long orderLineId;

    @Column(name = "receipt_line_id")
    public Long receiptLineId;

    @Column(name = "item_id")
    public Long itemId;

    @Column(name = "ordered_quantity", precision = 9, scale = 6)
    public BigDecimal orderedQuantity;

    @Column(name = "received_quantity", precision = 9, scale = 6)
    public BigDecimal receivedQuantity;

    @Column(name = "invoiced_quantity", precision = 9, scale = 6)
    public BigDecimal invoicedQuantity;

    @Column(name = "ordered_price", precision = 19, scale = 4)
    public BigDecimal orderedPrice;

    @Column(name = "invoiced_price", precision = 19, scale = 4)
    public BigDecimal invoicedPrice;

    @Column(name = "quantity_variance", precision = 9, scale = 6)
    public BigDecimal quantityVariance;

    @Column(name = "price_variance", precision = 9, scale = 6)
    public BigDecimal priceVariance;

    @Column(name = "quantity_tolerance_percent", precision = 9, scale = 6)
    public BigDecimal quantityTolerancePercent;

    @Column(name = "price_tolerance_percent", precision = 9, scale = 6)
    public BigDecimal priceTolerancePercent;

    @Column(name = "within_tolerance")
    public Boolean withinTolerance;

    @Enumerated(EnumType.STRING)
    @Column(name = "match_status", length = 40)
    public MatchStatus matchStatus;

    @Column(name = "notes")
    public String notes;

}
