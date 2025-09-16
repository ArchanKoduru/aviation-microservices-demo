package com.example.booking.controller;

import com.example.booking.dto.BookingResponse;
import com.example.booking.model.Booking;
import com.example.booking.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public BookingResponse bookFlight(@RequestParam String passengerName, @RequestParam String flightNumber) {
        Booking booking = bookingService.createBooking(passengerName, flightNumber);
        return bookingService.toResponse(booking);
    }

    @GetMapping
    public List<BookingResponse> getAll() {
        return bookingService.getAllBookings()
                .stream()
                .map(bookingService::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/search")
    public List<BookingResponse> searchByFlightNumber(@RequestParam String flightNumber) {
        return bookingService.findByFlightNumber(flightNumber)
                .stream()
                .map(bookingService::toResponse)
                .collect(Collectors.toList());
    }

}
