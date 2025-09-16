package com.example.booking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String passengerName;
    private String flightNumber;
    private String bookingTime;

    public Booking() {}

    public Booking(String passengerName, String flightNumber, String bookingTime) {
        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.bookingTime = bookingTime;
    }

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

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", passengerName='" + passengerName + '\'' +
                ", flightNumber='" + flightNumber + '\'' +
                ", bookingTime=" + bookingTime +
                '}';
    }
}
