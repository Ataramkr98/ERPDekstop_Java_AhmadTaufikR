package com.erp.purchasing;

import java.math.BigDecimal;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Vendor invoice line (M-PUR-008).
 */
@Entity(name = "PurInvoiceLine")
@Table(name = "pur_invoice_line")
public class PurInvoiceLine extends BaseEntity {

    @Column(name = "invoice_id", nullable = false)
    public Long invoiceId;

    @Column(name = "line_no", nullable = false)
    public Integer lineNo;

    @Column(name = "order_line_id")
    public Long orderLineId;

    @Column(name = "receipt_line_id")
    public Long receiptLineId;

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

    @Column(name = "tax_code", length = 30)
    public String taxCode;

    @Column(name = "tax_amount", precision = 19, scale = 4)
    public BigDecimal taxAmount;

    @Column(name = "line_total", precision = 19, scale = 4)
    public BigDecimal lineTotal;

    @Column(name = "expense_account_id")
    public Long expenseAccountId;

}
