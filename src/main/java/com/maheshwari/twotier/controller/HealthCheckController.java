package com.maheshwari.twotier.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/health")
@Tag(name = "Health Check Controller", description = "Used by AWS Application Load Balancer & EC2 target health checks")
public class HealthCheckController {

    @GetMapping
    @Operation(summary = "Application Health Status", description = "Returns the real-time operational status of the service.")
    public ResponseEntity<Map<String, Object>> checkHealth() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("message", "Two-Tier Java Backend is healthy and running on AWS EC2");
        status.put("timestamp", LocalDateTime.now());
        status.put("architecture", "Two-Tier (Spring Boot REST Application + MySQL Database)");
        return ResponseEntity.ok(status);
    }
}
