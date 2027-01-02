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
 * Lot with expiry and attributes (M-INV-004). FEFO picking and shelf-life reporting are driven
 * from these fields.
 */
@Entity(name = "InvLot")
@Table(name = "inv_lot")
public class InvLot extends BaseEntity {

    @Column(name = "lot_number", length = 60, nullable = false)
    public String lotNumber;

    @Column(name = "item_id", nullable = false)
    public Long itemId;

    @Column(name = "manufacturing_date")
    public LocalDate manufacturingDate;

    @Column(name = "expiry_date")
    public LocalDate expiryDate;

    @Column(name = "supplier_lot_number", length = 60)
    public String supplierLotNumber;

    @Column(name = "vendor_id")
    public Long vendorId;

    @Column(name = "quantity", precision = 9, scale = 6)
    public BigDecimal quantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public LotStatus status;

    @Column(name = "potency", length = 40)
    public String potency;

    @Column(name = "grade", length = 40)
    public String grade;

    @Column(name = "notes")
    public String notes;

    @Override
    public String displayLabel() {
        return lotNumber;
    }

}
