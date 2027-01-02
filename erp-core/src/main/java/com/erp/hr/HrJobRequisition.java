package com.erp.hr;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Open position request (M-HR-006). Closing it as FILLED records the time-to-hire and
 * cost-per-hire metrics.
 */
@Entity(name = "HrJobRequisition")
@Table(name = "hr_job_requisition")
public class HrJobRequisition extends BaseEntity {

    @Column(name = "requisition_number", length = 40, nullable = false)
    public String requisitionNumber;

    @Column(name = "title", length = 200, nullable = false)
    public String title;

    @Column(name = "department_id")
    public Long departmentId;

    @Column(name = "position_id")
    public Long positionId;

    @Column(name = "positions")
    public Integer positions;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public RequisitionStatus status;

    @Column(name = "opened_date")
    public LocalDate openedDate;

    @Column(name = "closed_date")
    public LocalDate closedDate;

    @Column(name = "salary_budget", precision = 19, scale = 4)
    public BigDecimal salaryBudget;

    @Column(name = "description")
    public String description;

    @Override
    public String displayLabel() {
        return requisitionNumber + " - " + title;
    }

}
