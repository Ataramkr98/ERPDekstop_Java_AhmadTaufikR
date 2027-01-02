package com.erp.manufacturing;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Non-conformance report with CAPA tracking (M-MFG-007).
 */
@Entity(name = "MfgNonConformance")
@Table(name = "mfg_non_conformance")
public class MfgNonConformance extends BaseEntity {

    @Column(name = "ncr_number", length = 40, nullable = false)
    public String ncrNumber;

    @Column(name = "item_id")
    public Long itemId;

    @Column(name = "work_order_id")
    public Long workOrderId;

    @Column(name = "inspection_lot_id")
    public Long inspectionLotId;

    @Column(name = "vendor_id")
    public Long vendorId;

    @Column(name = "raised_date", nullable = false)
    public LocalDate raisedDate;

    @Column(name = "defect_code", length = 40)
    public String defectCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", length = 40)
    public NcrSeverity severity;

    @Column(name = "quantity_affected", precision = 9, scale = 6)
    public BigDecimal quantityAffected;

    @Column(name = "description")
    public String description;

    @Column(name = "root_cause")
    public String rootCause;

    @Column(name = "corrective_action")
    public String correctiveAction;

    @Column(name = "preventive_action")
    public String preventiveAction;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public NcrStatus status;

    @Column(name = "assigned_to", length = 120)
    public String assignedTo;

    @Column(name = "due_date")
    public LocalDate dueDate;

    @Column(name = "closed_date")
    public LocalDate closedDate;

    @Override
    public String displayLabel() {
        return ncrNumber;
    }

}
