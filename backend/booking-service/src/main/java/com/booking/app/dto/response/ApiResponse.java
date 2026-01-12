package com.booking.app.dto.response;
import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class ApiResponse {
    private String status;
    private String message;
}
