package com.erp.purchasing;

import java.math.BigDecimal;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Received quantity per order line. Over-receipt beyond tolerance is blocked or warned per
 * configuration (M-PUR-004).
 */
@Entity(name = "PurGoodsReceiptLine")
@Table(name = "pur_goods_receipt_line")
public class PurGoodsReceiptLine extends BaseEntity {

    @Column(name = "receipt_id", nullable = false)
    public Long receiptId;

    @Column(name = "line_no", nullable = false)
    public Integer lineNo;

    @Column(name = "order_line_id")
    public Long orderLineId;

    @Column(name = "item_id")
    public Long itemId;

    @Column(name = "quantity", precision = 9, scale = 6)
    public BigDecimal quantity;

    @Column(name = "ordered_quantity", precision = 9, scale = 6)
    public BigDecimal orderedQuantity;

    @Column(name = "over_receipt_percent", precision = 9, scale = 6)
    public BigDecimal overReceiptPercent;

    @Column(name = "uom", length = 20)
    public String uom;

    @Column(name = "unit_cost", precision = 19, scale = 4)
    public BigDecimal unitCost;

    @Column(name = "line_total", precision = 19, scale = 4)
    public BigDecimal lineTotal;

    @Column(name = "warehouse_id")
    public Long warehouseId;

    @Column(name = "location_id")
    public Long locationId;

    @Column(name = "lot_id")
    public Long lotId;

    @Enumerated(EnumType.STRING)
    @Column(name = "quality_status", length = 40)
    public QualityStatus qualityStatus;

}
