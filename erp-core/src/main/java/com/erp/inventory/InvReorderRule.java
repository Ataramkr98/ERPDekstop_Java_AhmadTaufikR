package com.erp.inventory;

import java.math.BigDecimal;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Replenishment rule per item and warehouse (M-INV-009). The proposal run turns shortages into
 * requisitions or purchase orders depending on configuration.
 */
@Entity(name = "InvReorderRule")
@Table(name = "inv_reorder_rule")
public class InvReorderRule extends BaseEntity {

    @Column(name = "item_id", nullable = false)
    public Long itemId;

    @Column(name = "warehouse_id", nullable = false)
    public Long warehouseId;

    @Column(name = "reorder_point", precision = 9, scale = 6)
    public BigDecimal reorderPoint;

    @Column(name = "safety_stock", precision = 9, scale = 6)
    public BigDecimal safetyStock;

    @Column(name = "min_quantity", precision = 9, scale = 6)
    public BigDecimal minQuantity;

    @Column(name = "max_quantity", precision = 9, scale = 6)
    public BigDecimal maxQuantity;

    @Column(name = "reorder_quantity", precision = 9, scale = 6)
    public BigDecimal reorderQuantity;

    @Column(name = "lead_time_days")
    public Integer leadTimeDays;

    @Enumerated(EnumType.STRING)
    @Column(name = "abc_class", length = 40)
    public AbcClass abcClass;

    @Column(name = "preferred_vendor_id")
    public Long preferredVendorId;

    @Column(name = "auto_generate")
    public Boolean autoGenerate;

}
