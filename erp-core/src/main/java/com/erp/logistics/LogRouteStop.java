package com.erp.logistics;

import java.time.Instant;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * One stop on a route (M-LOG-005).
 */
@Entity(name = "LogRouteStop")
@Table(name = "log_route_stop")
public class LogRouteStop extends BaseEntity {

    @Column(name = "route_id", nullable = false)
    public Long routeId;

    @Column(name = "stop_no", nullable = false)
    public Integer stopNo;

    @Column(name = "address", length = 400)
    public String address;

    @Column(name = "city", length = 100)
    public String city;

    @Column(name = "shipment_id")
    public Long shipmentId;

    @Column(name = "customer_id")
    public Long customerId;

    @Column(name = "arrived_at")
    public Instant arrivedAt;

    @Column(name = "departed_at")
    public Instant departedAt;

    @Column(name = "status", length = 20)
    public String status;

    @Column(name = "notes")
    public String notes;

}
