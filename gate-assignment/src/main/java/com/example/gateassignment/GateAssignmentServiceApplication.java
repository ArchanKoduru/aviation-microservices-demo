package com.example.gateassignment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class GateAssignmentServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(GateAssignmentServiceApplication.class, args);
    }
}