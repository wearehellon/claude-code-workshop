package com.hellon.aurora.device;

import com.hellon.aurora.common.TemperatureUnit;
import com.hellon.aurora.reading.Reading;
import com.hellon.aurora.reading.ReadingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class DeviceApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private ReadingRepository readingRepository;

    private Device device;

    @BeforeEach
    void setUp() {
        readingRepository.deleteAll();
        deviceRepository.deleteAll();
        device = deviceRepository.save(
                new Device("Test sensor", "Test lab", TemperatureUnit.CELSIUS, true, 20.0));
    }

    @Test
    void listsDevicesWithLatestReading() throws Exception {
        readingRepository.save(new Reading(device, 19.5, Instant.now().minusSeconds(600)));
        readingRepository.save(new Reading(device, 21.5, Instant.now().minusSeconds(30)));

        mockMvc.perform(get("/api/devices"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Test sensor"))
                .andExpect(jsonPath("$[0].latestValueCelsius").value(21.5))
                .andExpect(jsonPath("$[0].status").value("ONLINE"));
    }

    @Test
    void deviceWithoutReadingsIsOffline() throws Exception {
        mockMvc.perform(get("/api/devices/" + device.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("OFFLINE"))
                .andExpect(jsonPath("$.latestValueCelsius").doesNotExist());
    }

    @Test
    void unknownDeviceReturns404() throws Exception {
        mockMvc.perform(get("/api/devices/999999"))
                .andExpect(status().isNotFound());
    }
}
