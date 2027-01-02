package com.erp.inventory;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Bin location in the site / warehouse / zone / aisle / rack / bin hierarchy (M-INV-002).
 * Selectable on every movement.
 */
@Entity(name = "InvLocation")
@Table(name = "inv_location")
public class InvLocation extends BaseEntity {

    @Column(name = "code", length = 40, nullable = false)
    public String code;

    @Column(name = "name", length = 120)
    public String name;

    @Column(name = "warehouse_id", nullable = false)
    public Long warehouseId;

    @Column(name = "parent_id")
    public Long parentId;

    @Enumerated(EnumType.STRING)
    @Column(name = "location_type", length = 40)
    public LocationType locationType;

    @Column(name = "aisle", length = 20)
    public String aisle;

    @Column(name = "rack", length = 20)
    public String rack;

    @Column(name = "shelf", length = 20)
    public String shelf;

    @Column(name = "bin", length = 20)
    public String bin;

    @Column(name = "pickable")
    public Boolean pickable;

    @Column(name = "receivable")
    public Boolean receivable;

    @Override
    public String displayLabel() {
        return code + " - " + name;
    }

}
