package com.erp.inventory;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Immutable journal of every stock change (M-INV-003). Every row has a type, source,
 * destination, reason and the document that caused it.
 */
@Entity(name = "InvMovement")
@Table(name = "inv_movement")
public class InvMovement extends BaseEntity {

    @Column(name = "movement_number", length = 40)
    public String movementNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "movement_type", length = 40, nullable = false)
    public MovementType movementType;

    @Column(name = "item_id", nullable = false)
    public Long itemId;

    @Column(name = "movement_date", nullable = false)
    public LocalDate movementDate;

    /**
     * Signed: positive increases stock at the destination.
     */
    @Column(name = "quantity", precision = 9, scale = 6)
    public BigDecimal quantity;

    @Column(name = "uom", length = 20)
    public String uom;

    @Column(name = "warehouse_id")
    public Long warehouseId;

    @Column(name = "location_id")
    public Long locationId;

    @Column(name = "dest_warehouse_id")
    public Long destWarehouseId;

    @Column(name = "dest_location_id")
    public Long destLocationId;

    @Column(name = "lot_id")
    public Long lotId;

    @Column(name = "serial_number", length = 120)
    public String serialNumber;

    @Column(name = "unit_cost", precision = 19, scale = 4)
    public BigDecimal unitCost;

    @Column(name = "total_cost", precision = 19, scale = 4)
    public BigDecimal totalCost;

    /**
     * PURCHASE_ORDER, SALES_ORDER, WORK_ORDER, ADJUSTMENT.
     */
    @Column(name = "source_document_type", length = 40)
    public String sourceDocumentType;

    @Column(name = "source_document_id")
    public Long sourceDocumentId;

    @Column(name = "reason_code", length = 40)
    public String reasonCode;

    @Column(name = "journal_entry_id")
    public Long journalEntryId;

    @Column(name = "notes")
    public String notes;

    @Override
    public String displayLabel() {
        return movementNumber;
    }

}
