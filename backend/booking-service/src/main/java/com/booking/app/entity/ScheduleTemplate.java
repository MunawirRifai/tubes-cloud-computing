package com.booking.app.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "schedule_templates")
@Data
public class ScheduleTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ElementCollection
    private List<String> activeDays;

    private LocalTime startTime;
    private LocalTime endTime;
    private Integer quotaPerHour;
    private Integer gracePeriodMinutes;
}
