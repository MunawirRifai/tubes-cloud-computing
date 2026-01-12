package com.booking.app.dto.admin;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ScheduleTemplateResponse {

    private Long id;
    private List<String> activeDays;
    private String startTime;
    private String endTime;
    private Integer quotaPerHour;
    private Integer gracePeriodMinutes;
}
