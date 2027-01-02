package com.erp.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Claim against a warranty (M-SVC-005). Coverage is checked automatically when the claim is
 * raised.
 */
@Entity(name = "SvcWarrantyClaim")
@Table(name = "svc_warranty_claim")
public class SvcWarrantyClaim extends BaseEntity {

    @Column(name = "claim_number", length = 40, nullable = false)
    public String claimNumber;

    @Column(name = "warranty_id", nullable = false)
    public Long warrantyId;

    @Column(name = "ticket_id")
    public Long ticketId;

    @Column(name = "item_id")
    public Long itemId;

    @Column(name = "serial_id")
    public Long serialId;

    @Column(name = "customer_id")
    public Long customerId;

    @Column(name = "claim_date", nullable = false)
    public LocalDate claimDate;

    @Column(name = "defect_code", length = 40)
    public String defectCode;

    @Column(name = "description")
    public String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public WarrantyClaimStatus status;

    @Column(name = "covered")
    public Boolean covered;

    @Column(name = "claim_amount", precision = 19, scale = 4)
    public BigDecimal claimAmount;

    @Column(name = "approved_amount", precision = 19, scale = 4)
    public BigDecimal approvedAmount;

    @Column(name = "resolution_notes")
    public String resolutionNotes;

    @Override
    public String displayLabel() {
        return claimNumber;
    }

}
