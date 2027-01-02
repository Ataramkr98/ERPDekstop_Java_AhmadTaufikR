package com.erp.hr;

import java.math.BigDecimal;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Gross-to-net for one employee in one period (M-HR-003). Rendered as a PDF and exported in the
 * bank file format.
 */
@Entity(name = "HrPayslip")
@Table(name = "hr_payslip")
public class HrPayslip extends BaseEntity {

    @Column(name = "payroll_run_id", nullable = false)
    public Long payrollRunId;

    @Column(name = "employee_id", nullable = false)
    public Long employeeId;

    @Column(name = "period_year", nullable = false)
    public Integer periodYear;

    @Column(name = "period_month", nullable = false)
    public Integer periodMonth;

    @Column(name = "basic_salary", precision = 19, scale = 4)
    public BigDecimal basicSalary;

    @Column(name = "allowances", precision = 19, scale = 4)
    public BigDecimal allowances;

    @Column(name = "overtime", precision = 19, scale = 4)
    public BigDecimal overtime;

    @Column(name = "bonus", precision = 19, scale = 4)
    public BigDecimal bonus;

    @Column(name = "gross_pay", precision = 19, scale = 4)
    public BigDecimal grossPay;

    /**
     * PPh 21 for Indonesia.
     */
    @Column(name = "tax_amount", precision = 19, scale = 4)
    public BigDecimal taxAmount;

    @Column(name = "bpjs_kesehatan_employee", precision = 19, scale = 4)
    public BigDecimal bpjsKesehatanEmployee;

    @Column(name = "bpjs_kesehatan_employer", precision = 19, scale = 4)
    public BigDecimal bpjsKesehatanEmployer;

    @Column(name = "bpjs_jht_employee", precision = 19, scale = 4)
    public BigDecimal bpjsJhtEmployee;

    @Column(name = "bpjs_jht_employer", precision = 19, scale = 4)
    public BigDecimal bpjsJhtEmployer;

    @Column(name = "bpjs_jp_employee", precision = 19, scale = 4)
    public BigDecimal bpjsJpEmployee;

    @Column(name = "bpjs_jp_employer", precision = 19, scale = 4)
    public BigDecimal bpjsJpEmployer;

    @Column(name = "other_deductions", precision = 19, scale = 4)
    public BigDecimal otherDeductions;

    @Column(name = "net_pay", precision = 19, scale = 4)
    public BigDecimal netPay;

    @Column(name = "currency", length = 3)
    public String currency;

    @Column(name = "payment_status", length = 20)
    public String paymentStatus;

    @Column(name = "notes")
    public String notes;

}
