package com.erp.project;

import java.math.BigDecimal;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Demand versus supply by role and period (M-PJM-009). Demand comes from project plans, supply
 * from HR positions; the gap is the planning signal.
 */
@Entity(name = "PjmResourcePlan")
@Table(name = "pjm_resource_plan")
public class PjmResourcePlan extends BaseEntity {

    @Column(name = "project_id")
    public Long projectId;

    @Column(name = "position_id")
    public Long positionId;

    @Column(name = "employee_id")
    public Long employeeId;

    @Column(name = "role", length = 80)
    public String role;

    @Column(name = "period_year")
    public Integer periodYear;

    @Column(name = "period_month")
    public Integer periodMonth;

    @Column(name = "demand_hours", precision = 9, scale = 6)
    public BigDecimal demandHours;

    @Column(name = "supply_hours", precision = 9, scale = 6)
    public BigDecimal supplyHours;

    @Column(name = "gap_hours", precision = 9, scale = 6)
    public BigDecimal gapHours;

    @Column(name = "planned_cost", precision = 19, scale = 4)
    public BigDecimal plannedCost;

    @Column(name = "notes")
    public String notes;

}
