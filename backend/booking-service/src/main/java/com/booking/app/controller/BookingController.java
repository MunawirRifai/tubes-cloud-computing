package com.booking.app.controller;

import com.booking.app.dto.request.BookingRequest;
import com.booking.app.dto.request.UpdateBookingRequest;
import com.booking.app.service.BookingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody BookingRequest r
    ) {
        return ResponseEntity.status(201)
                .body(bookingService.createBooking(r));
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(
                bookingService.getUserBookings()
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBookingRequest r
    ) {
        return ResponseEntity.ok(
                bookingService.updateBooking(id, r)
        );
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<?> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(
                bookingService.cancelBooking(id)
        );
    }
}
