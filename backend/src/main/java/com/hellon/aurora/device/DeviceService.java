package com.hellon.aurora.device;

import com.hellon.aurora.reading.Reading;
import com.hellon.aurora.reading.ReadingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class DeviceService {

    /** A device is considered stale when its newest reading is older than this. */
    private static final Duration STALE_AFTER = Duration.ofMinutes(2);

    /** A device is considered offline when its newest reading is older than this. */
    private static final Duration OFFLINE_AFTER = Duration.ofMinutes(15);

    private final DeviceRepository deviceRepository;
    private final ReadingRepository readingRepository;

    public DeviceService(DeviceRepository deviceRepository, ReadingRepository readingRepository) {
        this.deviceRepository = deviceRepository;
        this.readingRepository = readingRepository;
    }

    @Transactional(readOnly = true)
    public List<DeviceSummary> getSummaries() {
        return deviceRepository.findAll().stream()
                .map(this::toSummary)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<DeviceSummary> getSummary(Long id) {
        return deviceRepository.findById(id).map(this::toSummary);
    }

    private DeviceSummary toSummary(Device device) {
        Optional<Reading> latest = readingRepository.findFirstByDeviceIdOrderByTimestampDesc(device.getId());
        return new DeviceSummary(
                device.getId(),
                device.getName(),
                device.getLocation(),
                device.getReportingUnit(),
                device.isActive(),
                deriveStatus(latest.map(Reading::getTimestamp)),
                latest.map(Reading::getValueCelsius).orElse(null),
                latest.map(Reading::getTimestamp).orElse(null)
        );
    }

    private DeviceSummary.DeviceStatus deriveStatus(Optional<Instant> latestTimestamp) {
        if (latestTimestamp.isEmpty()) {
            return DeviceSummary.DeviceStatus.OFFLINE;
        }
        Duration age = Duration.between(latestTimestamp.get(), Instant.now());
        if (age.compareTo(OFFLINE_AFTER) > 0) {
            return DeviceSummary.DeviceStatus.OFFLINE;
        }
        if (age.compareTo(STALE_AFTER) > 0) {
            return DeviceSummary.DeviceStatus.STALE;
        }
        return DeviceSummary.DeviceStatus.ONLINE;
    }
}
