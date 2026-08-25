package com.hellon.aurora.reading;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface ReadingRepository extends JpaRepository<Reading, Long> {

    Optional<Reading> findFirstByDeviceIdOrderByTimestampDesc(Long deviceId);

    List<Reading> findByDeviceIdAndTimestampAfterOrderByTimestampDesc(Long deviceId, Instant after);
}
