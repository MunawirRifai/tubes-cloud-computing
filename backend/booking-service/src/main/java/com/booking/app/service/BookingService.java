package com.booking.app.service;

import com.booking.app.dto.request.BookingRequest;
import com.booking.app.dto.request.UpdateBookingRequest;
import com.booking.app.entity.Booking;
import com.booking.app.entity.ServiceEntity;
import com.booking.app.entity.User;
import com.booking.app.exception.ResourceNotFoundException;
import com.booking.app.repository.BookingRepository;
import com.booking.app.repository.ServiceRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepo;
    private final ServiceRepository serviceRepo;

    public Object createBooking(BookingRequest r) {
        User user = (User) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        ServiceEntity service = serviceRepo.findById(r.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found"));

        Booking b = new Booking();
        b.setBookingDate(LocalDate.parse(r.getBookingDate()));
        b.setBookingTime(LocalTime.parse(r.getBookingTime()));
        b.setStatus("PENDING");
        b.setUser(user);
        b.setService(service);

        bookingRepo.save(b);

        return Map.of(
                "status", "success",
                "message", "Booking created successfully"
        );
    }

    public Object getUserBookings() {
        User user = (User) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        return bookingRepo.findByUser(user);
    }

    public Object updateBooking(Long id, UpdateBookingRequest r) {

        User user = (User) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        Booking b = bookingRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found"));

        if (!b.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not allowed to update this booking");
        }

        if (r.getBookingDate() != null) {
            b.setBookingDate(LocalDate.parse(r.getBookingDate()));
        }

        if (r.getBookingTime() != null) {
            b.setBookingTime(LocalTime.parse(r.getBookingTime()));
        }

        bookingRepo.save(b);
        return b;
    }

    public Object cancelBooking(Long id) {

        User user = (User) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        Booking b = bookingRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found"));

        if (!b.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not allowed to cancel this booking");
        }

        b.setStatus("CANCELED");
        bookingRepo.save(b);

        return Map.of(
                "bookingId", id,
                "status", "CANCELED"
        );
    }
}
