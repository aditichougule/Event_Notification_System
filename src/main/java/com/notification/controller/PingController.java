package com.notification.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

@RestController
public class PingController {
    private static final Logger logger = LoggerFactory.getLogger(PingController.class);

    @GetMapping("/")
    public String home() {
        return "Welcome to Event Notification System! Try /ping endpoint.";
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    // Add POst for test_callback
    @PostMapping("/test_callback")
    public String testCallback(@RequestBody Map<String, Object> callback) {
        logger.info("Received callback: {}", callback);
        return "Callback received";
    }
}
