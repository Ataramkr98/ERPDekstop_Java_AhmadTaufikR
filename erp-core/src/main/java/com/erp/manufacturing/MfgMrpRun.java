package com.erp.manufacturing;

import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * One MRP regeneration (M-MFG-004). Fully re-runnable; exceptions are listed in priority order
 * and plan orders convert to POs or work orders.
 */
@Entity(name = "MfgMrpRun")
@Table(name = "mfg_mrp_run")
public class MfgMrpRun extends BaseEntity {

    @Column(name = "run_date", nullable = false)
    public LocalDate runDate;

    @Column(name = "status", length = 20)
    public String status;

    @Column(name = "item_count")
    public Integer itemCount;

    @Column(name = "exception_count")
    public Integer exceptionCount;

    @Column(name = "planned_order_count")
    public Integer plannedOrderCount;

    @Column(name = "horizon_end_date")
    public LocalDate horizonEndDate;

    @Column(name = "run_by", length = 120)
    public String runBy;

    @Column(name = "notes")
    public String notes;

    @Override
    public String displayLabel() {
        return status;
    }

}
