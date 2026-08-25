package com.hellon.aurora.reading;

import com.hellon.aurora.common.TemperatureUnit;
import com.hellon.aurora.device.Device;
import com.hellon.aurora.device.DeviceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ReadingApiTest {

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
    void ingestsAReadingAndReturnsIt() throws Exception {
        mockMvc.perform(post("/api/readings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"deviceId\": %d, \"value\": 22.5}".formatted(device.getId())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.deviceId").value(device.getId()))
                .andExpect(jsonPath("$.valueCelsius").value(22.5));
    }

    @Test
    void ingestForUnknownDeviceReturns404() throws Exception {
        mockMvc.perform(post("/api/readings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"deviceId\": 999999, \"value\": 22.5}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void recentReadingsAreReturnedNewestFirst() throws Exception {
        readingRepository.save(new Reading(device, 20.0, Instant.now().minusSeconds(40)));
        readingRepository.save(new Reading(device, 21.0, Instant.now().minusSeconds(20)));

        mockMvc.perform(get("/api/devices/" + device.getId() + "/readings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].valueCelsius").value(21.0))
                .andExpect(jsonPath("$[1].valueCelsius").value(20.0));
    }
}
