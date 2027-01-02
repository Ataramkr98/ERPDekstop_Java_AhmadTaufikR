package com.erp.service;

import java.math.BigDecimal;
import java.time.Instant;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Service ticket (M-SVC-001). Raised from email, a web form, a portal or manually;
 * classification and priority select the SLA that applies.
 */
@Entity(name = "SvcTicket")
@Table(name = "svc_ticket")
public class SvcTicket extends BaseEntity {

    @Column(name = "ticket_number", length = 40, nullable = false)
    public String ticketNumber;

    @Column(name = "subject", length = 200, nullable = false)
    public String subject;

    @Column(name = "description")
    public String description;

    @Column(name = "customer_id")
    public Long customerId;

    @Column(name = "contact_id")
    public Long contactId;

    @Column(name = "item_id")
    public Long itemId;

    @Column(name = "serial_id")
    public Long serialId;

    /**
     * Return authorisation raised from this ticket (M-SVC-006).
     */
    @Column(name = "rma_id")
    public Long rmaId;

    @Column(name = "service_contract_id")
    public Long serviceContractId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public TicketStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", length = 40)
    public TicketPriority priority;

    @Enumerated(EnumType.STRING)
    @Column(name = "channel", length = 40)
    public TicketChannel channel;

    @Column(name = "category", length = 60)
    public String category;

    @Column(name = "assigned_employee_id")
    public Long assignedEmployeeId;

    @Column(name = "sla_policy_id")
    public Long slaPolicyId;

    @Column(name = "opened_at")
    public Instant openedAt;

    @Column(name = "first_responded_at")
    public Instant firstRespondedAt;

    @Column(name = "resolved_at")
    public Instant resolvedAt;

    @Column(name = "closed_at")
    public Instant closedAt;

    @Column(name = "resolution_minutes", precision = 9, scale = 6)
    public BigDecimal resolutionMinutes;

    @Column(name = "sla_breached")
    public Boolean slaBreached;

    /**
     * 1-5 from the post-resolution survey (M-SVC-008).
     */
    @Column(name = "csat_score", precision = 9, scale = 6)
    public BigDecimal csatScore;

    @Column(name = "resolution_notes")
    public String resolutionNotes;

    @Override
    public String displayLabel() {
        return ticketNumber + " - " + subject;
    }

}
