package com.hellon.aurora.bootstrap;

import com.hellon.aurora.common.TemperatureUnit;
import com.hellon.aurora.common.UnitConverter;
import com.hellon.aurora.device.Device;
import com.hellon.aurora.device.DeviceRepository;
import com.hellon.aurora.reading.Reading;
import com.hellon.aurora.reading.ReadingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Seeds a fleet of devices and 48 hours of reading history so the dashboard
 * has something to show immediately after startup.
 */
@Component
@Profile("!test")
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);
    private static final Duration HISTORY_SPAN = Duration.ofHours(48);
    private static final Duration HISTORY_INTERVAL = Duration.ofMinutes(15);

    private final DeviceRepository deviceRepository;
    private final ReadingRepository readingRepository;
    private final Random random = new Random(42);

    public DataSeeder(DeviceRepository deviceRepository, ReadingRepository readingRepository) {
        this.deviceRepository = deviceRepository;
        this.readingRepository = readingRepository;
    }

    @Override
    public void run(String... args) {
        if (deviceRepository.count() > 0) {
            return;
        }

        List<Device> devices = deviceRepository.saveAll(List.of(
                new Device("Rack 4 sensor", "Server Room A", TemperatureUnit.CELSIUS, true, 24.0),
                new Device("Incubator 2", "Lab 2", TemperatureUnit.CELSIUS, true, 37.0),
                new Device("Freezer unit", "Warehouse B", TemperatureUnit.FAHRENHEIT, true, -4.0),
                new Device("LN2 storage tank", "Materials Lab", TemperatureUnit.KELVIN, true, 77.4),
                new Device("Meeting room sensor", "Office, 3rd floor", TemperatureUnit.CELSIUS, true, 21.5),
                new Device("Zone 1 sensor", "Greenhouse", TemperatureUnit.CELSIUS, true, 26.0),
                new Device("Weather station", "Roof", TemperatureUnit.CELSIUS, false, 14.0)
        ));

        List<Reading> readings = new ArrayList<>();
        for (Device device : devices) {
            Instant end = device.isActive() ? Instant.now() : Instant.now().minus(Duration.ofDays(2));
            Instant t = end.minus(HISTORY_SPAN);
            double value = device.getBaseValue();
            while (t.isBefore(end)) {
                value = drift(value, device.getBaseValue());
                double celsius = UnitConverter.toCelsius(value, device.getReportingUnit());
                readings.add(new Reading(device, celsius, t));
                t = t.plus(HISTORY_INTERVAL);
            }
        }
        readingRepository.saveAll(readings);
        log.info("Seeded {} devices with {} readings", devices.size(), readings.size());
    }

    /** Random walk that keeps values loosely tethered to the device's base value. */
    private double drift(double current, double base) {
        double pullTowardsBase = (base - current) * 0.2;
        double noise = (random.nextDouble() - 0.5) * 0.8;
        return current + pullTowardsBase + noise;
    }
}
