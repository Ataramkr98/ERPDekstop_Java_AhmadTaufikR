package com.erp.manufacturing;

import java.math.BigDecimal;
import java.time.Instant;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Operation instance on a work order (M-MFG-006). Confirmation posts the time ticket to labour
 * cost and the good quantity to finished goods.
 */
@Entity(name = "MfgWorkOrderOperation")
@Table(name = "mfg_work_order_operation")
public class MfgWorkOrderOperation extends BaseEntity {

    @Column(name = "work_order_id", nullable = false)
    public Long workOrderId;

    @Column(name = "operation_no", nullable = false)
    public Integer operationNo;

    @Column(name = "operation_id")
    public Long operationId;

    @Column(name = "work_center_id")
    public Long workCenterId;

    @Column(name = "description", length = 300)
    public String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public OperationStatus status;

    @Column(name = "planned_quantity", precision = 9, scale = 6)
    public BigDecimal plannedQuantity;

    @Column(name = "completed_quantity", precision = 9, scale = 6)
    public BigDecimal completedQuantity;

    @Column(name = "scrapped_quantity", precision = 9, scale = 6)
    public BigDecimal scrappedQuantity;

    @Column(name = "actual_setup_minutes", precision = 9, scale = 6)
    public BigDecimal actualSetupMinutes;

    @Column(name = "actual_run_minutes", precision = 9, scale = 6)
    public BigDecimal actualRunMinutes;

    @Column(name = "labor_cost", precision = 19, scale = 4)
    public BigDecimal laborCost;

    @Column(name = "machine_cost", precision = 19, scale = 4)
    public BigDecimal machineCost;

    @Column(name = "confirmed_by", length = 120)
    public String confirmedBy;

    @Column(name = "confirmed_at")
    public Instant confirmedAt;

}
