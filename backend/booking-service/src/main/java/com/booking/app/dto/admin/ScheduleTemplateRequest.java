package com.booking.app.dto.admin;

import lombok.Data;

import java.util.List;

@Data
public class ScheduleTemplateRequest {
    public List<String> activeDays;
    public String startTime;
    public String endTime;
    public Integer quotaPerHour;
    public Integer gracePeriodMinutes;
}
