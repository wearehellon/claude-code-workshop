package com.hellon.aurora.device;

import com.hellon.aurora.common.TemperatureUnit;

import java.time.Instant;

/**
 * What the dashboard shows for each device: identity plus the latest
 * normalized reading and a derived status.
 */
public record DeviceSummary(
        Long id,
        String name,
        String location,
        TemperatureUnit reportingUnit,
        boolean active,
        DeviceStatus status,
        Double latestValueCelsius,
        Instant latestReadingAt
) {

    public enum DeviceStatus {
        ONLINE,
        STALE,
        OFFLINE
    }
}
