package com.booking.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingRequest {

    @NotNull(message = "Service ID cannot be empty")
    private Long serviceId;

    @NotBlank(message = "Booking date cannot be empty")
    private String bookingDate;

    @NotBlank(message = "Booking time cannot be empty")
    private String bookingTime;
}
