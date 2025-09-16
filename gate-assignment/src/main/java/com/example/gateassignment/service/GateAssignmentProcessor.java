package com.example.gateassignment.service;

import com.example.gateassignment.model.BookingEvent;
import com.example.gateassignment.model.GateAssignment;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class GateAssignmentProcessor {

    private final Map<String, String> gateMap = new HashMap<>();

    private final String[] gates = {"A1", "A2", "B1", "B2"};

    @KafkaListener(topics = "booking-events", groupId = "gate-assignment-group")
    public void listenBookingEvents(BookingEvent event) {
        String gate = gateMap.computeIfAbsent(event.getFlightNumber(),
                k -> gates[new Random().nextInt(gates.length)]);
        System.out.println("Assigned gate " + gate + " to flight " + event.getFlightNumber());
    }
}
