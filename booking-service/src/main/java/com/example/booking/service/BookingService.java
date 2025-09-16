package com.example.booking.service;

import com.example.booking.dto.BookingResponse;
import com.example.booking.kafka.BookingEvent;
import com.example.booking.kafka.BookingEventProducer;
import com.example.booking.model.Booking;
import com.example.booking.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingEventProducer bookingEventProducer;

    public BookingService(BookingRepository bookingRepository, BookingEventProducer bookingEventProducer) {
        this.bookingRepository = bookingRepository;
        this.bookingEventProducer = bookingEventProducer;
    }

    public Booking createBooking(String passengerName, String flightNumber) {
        Booking booking = new Booking(passengerName, flightNumber, LocalDateTime.now().toString());
        Booking savedBooking = bookingRepository.save(booking);

        BookingEvent event = new BookingEvent(
                savedBooking.getId(),
                savedBooking.getPassengerName(),
                savedBooking.getFlightNumber(),
                savedBooking.getBookingTime()
        );

        bookingEventProducer.sendBookingEvent(event);
        return savedBooking;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> findByFlightNumber(String flightNumber) {
        return bookingRepository.findByFlightNumber(flightNumber);
    }

    public BookingResponse toResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getPassengerName(),
                booking.getFlightNumber(),
                booking.getBookingTime()
        );
    }

}
