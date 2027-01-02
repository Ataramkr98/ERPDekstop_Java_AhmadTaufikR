package com.erp.logistics;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Shipment header (M-LOG-001). Created from a delivery for outbound freight or from an advance
 * ship notice for inbound.
 */
@Entity(name = "LogShipment")
@Table(name = "log_shipment")
public class LogShipment extends BaseEntity {

    @Column(name = "shipment_number", length = 40, nullable = false)
    public String shipmentNumber;

    /**
     * OUTBOUND or INBOUND.
     */
    @Column(name = "direction", length = 10)
    public String direction;

    @Column(name = "carrier_id")
    public Long carrierId;

    @Column(name = "delivery_id")
    public Long deliveryId;

    @Column(name = "order_id")
    public Long orderId;

    @Column(name = "vendor_id")
    public Long vendorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "transport_mode", length = 40)
    public TransportMode transportMode;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 40)
    public ShipmentStatus status;

    @Column(name = "ship_date")
    public LocalDate shipDate;

    @Column(name = "expected_delivery_date")
    public LocalDate expectedDeliveryDate;

    @Column(name = "actual_delivery_date")
    public LocalDate actualDeliveryDate;

    @Column(name = "tracking_number", length = 120)
    public String trackingNumber;

    @Column(name = "origin_city", length = 100)
    public String originCity;

    @Column(name = "destination_city", length = 100)
    public String destinationCity;

    @Column(name = "origin_country_code", length = 2)
    public String originCountryCode;

    @Column(name = "destination_country_code", length = 2)
    public String destinationCountryCode;

    @Column(name = "total_weight", precision = 9, scale = 6)
    public BigDecimal totalWeight;

    @Column(name = "total_volume", precision = 9, scale = 6)
    public BigDecimal totalVolume;

    @Column(name = "package_count")
    public Integer packageCount;

    @Column(name = "declared_value", precision = 19, scale = 4)
    public BigDecimal declaredValue;

    /**
     * B/L for sea freight.
     */
    @Column(name = "bill_of_lading_number", length = 80)
    public String billOfLadingNumber;

    /**
     * AWB for air freight (M-LOG-007).
     */
    @Column(name = "air_waybill_number", length = 80)
    public String airWaybillNumber;

    @Column(name = "notes")
    public String notes;

    @Override
    public String displayLabel() {
        return shipmentNumber;
    }

}
