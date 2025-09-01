package com.notification.service;

import com.notification.model.ProcessingEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class EmailProcessorTest {

    private EmailProcessor emailProcessor;

    @BeforeEach
    void setUp() {
        emailProcessor = new EmailProcessor();
    }

    @Test
    void addEvent_WithValidEvent_ShouldNotThrowException() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("to", "test@example.com");
        payload.put("subject", "Test Subject");
        ProcessingEvent event = new ProcessingEvent("e123", payload, "http://callback.com");

        assertDoesNotThrow(() -> emailProcessor.addEvent(event));
    }

    @Test
    void addEvent_WithNullEvent_ShouldThrowException() {
        assertThrows(NullPointerException.class, () -> emailProcessor.addEvent(null));
    }

    @Test
    void addEvent_WithMultipleEvents_ShouldNotThrowException() {
        Map<String, Object> payload1 = new HashMap<>();
        payload1.put("to", "test1@example.com");
        ProcessingEvent event1 = new ProcessingEvent("e123", payload1, "http://callback1.com");

        Map<String, Object> payload2 = new HashMap<>();
        payload2.put("to", "test2@example.com");
        ProcessingEvent event2 = new ProcessingEvent("e124", payload2, "http://callback2.com");

        assertDoesNotThrow(() -> {
            emailProcessor.addEvent(event1);
            emailProcessor.addEvent(event2);
        });
    }

    @Test
    void getProcessorName_ShouldReturnCorrectName() {
        String processorName = emailProcessor.getProcessorName();
        assertEquals("EmailProcessor", processorName);
    }

    @Test
    void stop_ShouldStopProcessor() {
        assertDoesNotThrow(() -> emailProcessor.stop());
    }
}
