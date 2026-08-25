package com.hellon.aurora.reading;

import com.hellon.aurora.common.UnitConverter;
import com.hellon.aurora.device.Device;
import com.hellon.aurora.device.DeviceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class ReadingService {

    private final ReadingRepository readingRepository;
    private final DeviceRepository deviceRepository;

    public ReadingService(ReadingRepository readingRepository, DeviceRepository deviceRepository) {
        this.readingRepository = readingRepository;
        this.deviceRepository = deviceRepository;
    }

    /**
     * Ingest a raw reading from a device. The value arrives in the device's
     * reporting unit and is normalized to Celsius before storage.
     */
    @Transactional
    public Reading ingest(IngestReadingRequest request) {
        Device device = deviceRepository.findById(request.deviceId())
                .orElseThrow(() -> new DeviceNotFoundException(request.deviceId()));

        double celsius = UnitConverter.toCelsius(request.value(), device.getReportingUnit());
        Instant timestamp = request.timestamp() != null ? request.timestamp() : Instant.now();

        return readingRepository.save(new Reading(device, celsius, timestamp));
    }

    /**
     * Readings for one device within the last {@code hours} hours, newest first.
     */
    @Transactional(readOnly = true)
    public List<Reading> getRecentReadings(Long deviceId, int hours) {
        if (!deviceRepository.existsById(deviceId)) {
            throw new DeviceNotFoundException(deviceId);
        }
        Instant cutoff = Instant.now().minusMillis(hours * 60L * 60L);
        return readingRepository.findByDeviceIdAndTimestampAfterOrderByTimestampDesc(deviceId, cutoff);
    }
}
