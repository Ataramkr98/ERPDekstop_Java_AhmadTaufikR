package com.erp.purchasing;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Requisition line (M-PUR-002).
 */
@Entity(name = "PurRequisitionLine")
@Table(name = "pur_requisition_line")
public class PurRequisitionLine extends BaseEntity {

    @Column(name = "requisition_id", nullable = false)
    public Long requisitionId;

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

    @Column(name = "estimated_unit_price", precision = 19, scale = 4)
    public BigDecimal estimatedUnitPrice;

    @Column(name = "estimated_total", precision = 19, scale = 4)
    public BigDecimal estimatedTotal;

    @Column(name = "required_date")
    public LocalDate requiredDate;

    @Column(name = "warehouse_id")
    public Long warehouseId;

    /**
     * Suggested vendor, carried into the RFQ.
     */
    @Column(name = "vendor_id")
    public Long vendorId;

}
