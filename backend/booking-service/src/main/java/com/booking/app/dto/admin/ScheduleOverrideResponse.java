package com.booking.app.dto.admin;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ScheduleOverrideResponse {

    private Long id;
    private String date;
    private String startTime;
    private String endTime;
    private Integer quotaPerHour;
    private Boolean isClosed;
}
