package com.example.booking.kafka;

public class BookingEvent {
    private Long bookingId;
    private String passengerName;
    private String flightNumber;
    private String bookingTime;

    public BookingEvent() {}

    public BookingEvent(Long bookingId, String passengerName, String flightNumber, String bookingTime) {
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.bookingTime = bookingTime;
    }

    // getters and setters
    public Long getId() { return bookingId; }
    public void setId(Long id) { this.bookingId = id; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getBookingTime() { return bookingTime; }
    public void setBookingTime(String bookingTime) { this.bookingTime = bookingTime; }
}
