package com.erp.inventory;

import java.math.BigDecimal;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Item master (M-INV-001). Holds the primary unit of measure, conversions to alternates, and
 * the valuation method used to cost movements.
 */
@Entity(name = "InvItem")
@Table(name = "inv_item")
public class InvItem extends BaseEntity {

    /**
     * SKU. The natural key used by every import.
     */
    @Column(name = "code", length = 40, nullable = false)
    public String code;

    @Column(name = "name", length = 200, nullable = false)
    public String name;

    @Column(name = "description", length = 500)
    public String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "item_type", length = 40)
    public ItemType itemType;

    @Column(name = "category", length = 60)
    public String category;

    /**
     * Primary unit of measure.
     */
    @Column(name = "uom", length = 20)
    public String uom;

    /**
     * GTIN / EAN / UPC; unique per item.
     */
    @Column(name = "barcode", length = 60)
    public String barcode;

    @Column(name = "weight", precision = 9, scale = 6)
    public BigDecimal weight;

    @Column(name = "volume", precision = 9, scale = 6)
    public BigDecimal volume;

    @Column(name = "weight_uom", length = 10)
    public String weightUom;

    @Column(name = "standard_cost", precision = 19, scale = 4)
    public BigDecimal standardCost;

    @Column(name = "moving_average_cost", precision = 19, scale = 4)
    public BigDecimal movingAverageCost;

    /**
     * Default selling price.
     */
    @Column(name = "unit_price", precision = 19, scale = 4)
    public BigDecimal unitPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "valuation_method", length = 40)
    public ValuationMethod valuationMethod;

    @Column(name = "tax_code", length = 30)
    public String taxCode;

    @Column(name = "inventory_account_id")
    public Long inventoryAccountId;

    @Column(name = "revenue_account_id")
    public Long revenueAccountId;

    /**
     * COGS account used on delivery.
     */
    @Column(name = "expense_account_id")
    public Long expenseAccountId;

    @Column(name = "is_stockable")
    public Boolean isStockable;

    @Column(name = "is_purchasable")
    public Boolean isPurchasable;

    @Column(name = "is_saleable")
    public Boolean isSaleable;

    @Column(name = "reorder_point", precision = 9, scale = 6)
    public BigDecimal reorderPoint;

    @Column(name = "safety_stock", precision = 9, scale = 6)
    public BigDecimal safetyStock;

    @Column(name = "min_quantity", precision = 9, scale = 6)
    public BigDecimal minQuantity;

    @Column(name = "max_quantity", precision = 9, scale = 6)
    public BigDecimal maxQuantity;

    @Column(name = "lead_time_days")
    public Integer leadTimeDays;

    @Enumerated(EnumType.STRING)
    @Column(name = "abc_class", length = 40)
    public AbcClass abcClass;

    /**
     * Drives FEFO picking when set.
     */
    @Column(name = "shelf_life_days")
    public Integer shelfLifeDays;

    @Column(name = "lot_tracked")
    public Boolean lotTracked;

    @Column(name = "serial_tracked")
    public Boolean serialTracked;

    @Override
    public String displayLabel() {
        return code + " - " + name;
    }

}
