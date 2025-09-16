package com.example.gateassignment.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BookingEventListener {

    @KafkaListener(topics = "booking.created", groupId = "gate-assignment-group")
    public void handleBookingEvent(BookingEvent event) {
        System.out.println("Received Booking Event: " + event);

        // TODO: Implement gate assignment logic here.
    }
}

