package com.erp.project;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Project master (M-PJM-001). Carries the budget, the billing method and the customer;
 * profitability is revenue recognised less cost incurred.
 */
@Entity(name = "PjmProject")
@Table(name = "pjm_project")
public class PjmProject extends BaseEntity {

    @Column(name = "code", length = 30, nullable = false)
    public String code;

    @Column(name = "name", length = 200, nullable = false)
    public String name;

    @Column(name = "customer_id")
    public Long customerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "project_type", length = 40)
    public ProjectType projectType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public ProjectStatus status;

    @Column(name = "manager_employee_id")
    public Long managerEmployeeId;

    @Column(name = "department_id")
    public Long departmentId;

    @Column(name = "cost_center_id")
    public Long costCenterId;

    @Column(name = "start_date")
    public LocalDate startDate;

    @Column(name = "end_date")
    public LocalDate endDate;

    @Column(name = "actual_end_date")
    public LocalDate actualEndDate;

    @Column(name = "currency", length = 3)
    public String currency;

    @Column(name = "budget_amount", precision = 19, scale = 4)
    public BigDecimal budgetAmount;

    @Column(name = "budget_hours", precision = 19, scale = 4)
    public BigDecimal budgetHours;

    @Column(name = "contract_value", precision = 19, scale = 4)
    public BigDecimal contractValue;

    @Column(name = "planned_cost", precision = 19, scale = 4)
    public BigDecimal plannedCost;

    @Column(name = "actual_cost", precision = 19, scale = 4)
    public BigDecimal actualCost;

    @Column(name = "actual_hours", precision = 19, scale = 4)
    public BigDecimal actualHours;

    @Column(name = "revenue_recognised", precision = 19, scale = 4)
    public BigDecimal revenueRecognised;

    @Column(name = "billed_amount", precision = 19, scale = 4)
    public BigDecimal billedAmount;

    @Column(name = "margin_percent", precision = 9, scale = 6)
    public BigDecimal marginPercent;

    @Column(name = "completion_percent", precision = 9, scale = 6)
    public BigDecimal completionPercent;

    /**
     * R, A or G for the status report (M-PJM-008).
     */
    @Column(name = "rag_status", length = 1)
    public String ragStatus;

    @Column(name = "description")
    public String description;

    @Override
    public String displayLabel() {
        return code + " - " + name;
    }

}
