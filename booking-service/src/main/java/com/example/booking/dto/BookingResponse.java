package com.example.booking.dto;

import java.time.LocalDateTime;

public class BookingResponse {

    private Long id;
    private String passengerName;
    private String flightNumber;
    private String bookingTime;

    public BookingResponse(Long id, String passengerName, String flightNumber, String bookingTime) {
        this.id = id;
        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.bookingTime = bookingTime;
    }

    // Getters and optionally setters (or use Lombok)
    public Long getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getBookingTime() {
        return bookingTime;
    }
}
