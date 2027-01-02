package com.erp.sales;

import java.math.BigDecimal;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Quotation line (M-SAL-002).
 */
@Entity(name = "SalQuotationLine")
@Table(name = "sal_quotation_line")
public class SalQuotationLine extends BaseEntity {

    @Column(name = "quotation_id", nullable = false)
    public Long quotationId;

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

    @Column(name = "line_total", precision = 19, scale = 4)
    public BigDecimal lineTotal;

}
