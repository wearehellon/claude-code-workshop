package com.hellon.aurora.device;

import com.hellon.aurora.common.TemperatureUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "devices")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    /** Unit this device reports in. Readings are normalized to Celsius on ingest. */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TemperatureUnit reportingUnit;

    /** Inactive devices are not polled by the ingest simulator. */
    @Column(nullable = false)
    private boolean active = true;

    /** Typical value in the device's reporting unit, used by the simulator. */
    @Column(nullable = false)
    private double baseValue;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    protected Device() {
    }

    public Device(String name, String location, TemperatureUnit reportingUnit, boolean active, double baseValue) {
        this.name = name;
        this.location = location;
        this.reportingUnit = reportingUnit;
        this.active = active;
        this.baseValue = baseValue;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public TemperatureUnit getReportingUnit() {
        return reportingUnit;
    }

    public boolean isActive() {
        return active;
    }

    public double getBaseValue() {
        return baseValue;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
