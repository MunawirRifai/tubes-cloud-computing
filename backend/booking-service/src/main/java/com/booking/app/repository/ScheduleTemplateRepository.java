package com.booking.app.repository;

import com.booking.app.entity.ScheduleTemplate;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleTemplateRepository
        extends JpaRepository<ScheduleTemplate, Long> {

    @EntityGraph(attributePaths = "activeDays")
    List<ScheduleTemplate> findAll();
}
