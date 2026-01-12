package com.booking.app.repository;

import com.booking.app.entity.ScheduleOverride;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface ScheduleOverrideRepository
        extends JpaRepository<ScheduleOverride, Long> {

    Optional<ScheduleOverride> findByDate(LocalDate date);
}
