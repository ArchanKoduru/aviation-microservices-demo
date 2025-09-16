package com.example.gateassignment.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GateAssignmentController {

    @GetMapping("/health")
    public String health() {
        return "Gate Assignment Service is running!";
    }
}
