package com.hellon.aurora.reading;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
public class ReadingController {

    private final ReadingService readingService;

    public ReadingController(ReadingService readingService) {
        this.readingService = readingService;
    }

    @PostMapping("/api/readings")
    @ResponseStatus(HttpStatus.CREATED)
    public ReadingResponse ingest(@Valid @RequestBody IngestReadingRequest request) {
        return ReadingResponse.from(readingService.ingest(request));
    }

    @GetMapping("/api/devices/{deviceId}/readings")
    public List<ReadingResponse> recentReadings(
            @PathVariable Long deviceId,
            @RequestParam(defaultValue = "24") int hours) {
        return readingService.getRecentReadings(deviceId, hours).stream()
                .map(ReadingResponse::from)
                .toList();
    }

    public record ReadingResponse(Long id, Long deviceId, double valueCelsius, Instant timestamp) {

        static ReadingResponse from(Reading reading) {
            return new ReadingResponse(
                    reading.getId(),
                    reading.getDevice().getId(),
                    reading.getValueCelsius(),
                    reading.getTimestamp());
        }
    }
}
