package com.erp.crm;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Marketing campaign (M-CRM). Campaign ROI is reported against attributed revenue.
 */
@Entity(name = "CrmCampaign")
@Table(name = "crm_campaign")
public class CrmCampaign extends BaseEntity {

    @Column(name = "code", length = 30, nullable = false)
    public String code;

    @Column(name = "name", length = 200, nullable = false)
    public String name;

    /**
     * EMAIL, SOCIAL, EVENT, WEBINAR, DIRECT_MAIL.
     */
    @Column(name = "channel", length = 40)
    public String channel;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public CampaignStatus status;

    @Column(name = "start_date")
    public LocalDate startDate;

    @Column(name = "end_date")
    public LocalDate endDate;

    @Column(name = "budget_cost", precision = 19, scale = 4)
    public BigDecimal budgetCost;

    @Column(name = "attributed_revenue", precision = 19, scale = 4)
    public BigDecimal attributedRevenue;

    @Column(name = "lead_count")
    public Integer leadCount;

    @Column(name = "converted_count")
    public Integer convertedCount;

    @Column(name = "notes")
    public String notes;

    @Override
    public String displayLabel() {
        return code + " - " + name;
    }

}
