package com.booking.app.dto.admin;

import lombok.Data;

@Data
public class ScheduleOverrideRequest {
    public String date;
    public String startTime;
    public String endTime;
    public Integer quotaPerHour;
    public Boolean isClosed;
}
