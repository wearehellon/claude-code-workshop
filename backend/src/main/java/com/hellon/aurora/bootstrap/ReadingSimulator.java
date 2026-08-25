package com.hellon.aurora.bootstrap;

import com.hellon.aurora.device.Device;
import com.hellon.aurora.device.DeviceRepository;
import com.hellon.aurora.reading.IngestReadingRequest;
import com.hellon.aurora.reading.ReadingService;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Random;

/**
 * Stands in for real sensors: every 10 seconds each active device pushes a
 * fresh reading through the same ingest path a physical device would use.
 */
@Component
@Profile("!test")
public class ReadingSimulator {

    private final DeviceRepository deviceRepository;
    private final ReadingService readingService;
    private final Random random = new Random();

    public ReadingSimulator(DeviceRepository deviceRepository, ReadingService readingService) {
        this.deviceRepository = deviceRepository;
        this.readingService = readingService;
    }

    @Scheduled(fixedRate = 10_000, initialDelay = 5_000)
    public void pushReadings() {
        for (Device device : deviceRepository.findByActiveTrue()) {
            double jitter = (random.nextDouble() - 0.5) * 1.2;
            double value = device.getBaseValue() + jitter;
            readingService.ingest(new IngestReadingRequest(device.getId(), value, null));
        }
    }
}
