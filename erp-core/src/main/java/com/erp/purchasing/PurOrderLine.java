package com.erp.purchasing;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Purchase order line (M-PUR-003). receivedQuantity and invoicedQuantity drive the three-way
 * match tolerances.
 */
@Entity(name = "PurOrderLine")
@Table(name = "pur_order_line")
public class PurOrderLine extends BaseEntity {

    @Column(name = "order_id", nullable = false)
    public Long orderId;

    @Column(name = "line_no", nullable = false)
    public Integer lineNo;

    @Column(name = "item_id")
    public Long itemId;

    @Column(name = "description")
    public String description;

    @Column(name = "quantity", precision = 9, scale = 6)
    public BigDecimal quantity;

    @Column(name = "uom", length = 20)
    public String uom;

    @Column(name = "unit_price", precision = 19, scale = 4)
    public BigDecimal unitPrice;

    @Column(name = "discount_percent", precision = 9, scale = 6)
    public BigDecimal discountPercent;

    @Column(name = "tax_code", length = 30)
    public String taxCode;

    @Column(name = "tax_amount", precision = 19, scale = 4)
    public BigDecimal taxAmount;

    @Column(name = "line_total", precision = 19, scale = 4)
    public BigDecimal lineTotal;

    @Column(name = "received_quantity", precision = 9, scale = 6)
    public BigDecimal receivedQuantity;

    @Column(name = "invoiced_quantity", precision = 9, scale = 6)
    public BigDecimal invoicedQuantity;

    @Column(name = "required_date")
    public LocalDate requiredDate;

    @Column(name = "warehouse_id")
    public Long warehouseId;

    @Column(name = "expense_account_id")
    public Long expenseAccountId;

}
