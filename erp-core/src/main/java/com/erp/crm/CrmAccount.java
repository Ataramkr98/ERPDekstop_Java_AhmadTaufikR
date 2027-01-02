package com.erp.crm;

import java.math.BigDecimal;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Company record with a parent/child hierarchy (M-CRM-002) so M&A structures are representable.
 * Links across to the Sales customer when one exists.
 */
@Entity(name = "CrmAccount")
@Table(name = "crm_account")
public class CrmAccount extends BaseEntity {

    @Column(name = "code", length = 30, nullable = false)
    public String code;

    @Column(name = "name", length = 200, nullable = false)
    public String name;

    @Column(name = "parent_account_id")
    public Long parentAccountId;

    @Column(name = "industry", length = 60)
    public String industry;

    @Column(name = "website", length = 200)
    public String website;

    @Column(name = "phone", length = 40)
    public String phone;

    @Column(name = "annual_revenue", precision = 19, scale = 4)
    public BigDecimal annualRevenue;

    @Column(name = "employee_count")
    public Integer employeeCount;

    @Column(name = "owner_employee_id")
    public Long ownerEmployeeId;

    /**
     * SalCustomer record when this account buys from us.
     */
    @Column(name = "customer_id")
    public Long customerId;

    @Column(name = "billing_city", length = 100)
    public String billingCity;

    @Column(name = "billing_country_code", length = 2)
    public String billingCountryCode;

    /**
     * 0-100 customer health, drives the post-sale view.
     */
    @Column(name = "health_score")
    public Integer healthScore;

    @Column(name = "notes")
    public String notes;

    @Override
    public String displayLabel() {
        return code + " - " + name;
    }

}
