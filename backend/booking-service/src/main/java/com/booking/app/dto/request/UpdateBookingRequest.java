package com.booking.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateBookingRequest {

    @NotBlank(message = "Booking date cannot be empty")
    private String bookingDate;

    @NotBlank(message = "Time cannot be empty")
    private String bookingTime;
}
