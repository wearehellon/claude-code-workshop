package com.hellon.aurora.reading;

import com.hellon.aurora.device.Device;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "readings", indexes = {
        @Index(name = "idx_readings_device_time", columnList = "device_id, timestamp")
})
public class Reading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "device_id")
    private Device device;

    /** Canonical value, always stored in Celsius. */
    @Column(nullable = false)
    private double valueCelsius;

    @Column(nullable = false)
    private Instant timestamp;

    protected Reading() {
    }

    public Reading(Device device, double valueCelsius, Instant timestamp) {
        this.device = device;
        this.valueCelsius = valueCelsius;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public Device getDevice() {
        return device;
    }

    public double getValueCelsius() {
        return valueCelsius;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
