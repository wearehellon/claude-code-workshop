package com.hellon.aurora.reading;

import jakarta.validation.constraints.NotNull;

import java.time.Instant;

/**
 * A raw reading pushed by a device. {@code value} is expressed in the
 * device's own reporting unit. {@code timestamp} is optional; the server
 * clock is used when it is absent.
 */
public record IngestReadingRequest(
        @NotNull Long deviceId,
        @NotNull Double value,
        Instant timestamp
) {
}
