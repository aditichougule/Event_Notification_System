package com.notification.service;

import com.notification.model.ProcessingEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PushProcessorTest {

    private PushProcessor pushProcessor;

    @BeforeEach
    void setUp() {
        pushProcessor = new PushProcessor();
    }

    @Test
    void addEvent_WithValidEvent_ShouldNotThrowException() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("deviceId", "device123");
        payload.put("title", "Test Push");
        ProcessingEvent event = new ProcessingEvent("p123", payload, "http://callback.com");

        assertDoesNotThrow(() -> pushProcessor.addEvent(event));
    }

    @Test
    void addEvent_WithNullEvent_ShouldThrowException() {
        assertThrows(NullPointerException.class, () -> pushProcessor.addEvent(null));
    }

    @Test
    void addEvent_WithMultipleEvents_ShouldNotThrowException() {
        Map<String, Object> payload1 = new HashMap<>();
        payload1.put("deviceId", "device1");
        ProcessingEvent event1 = new ProcessingEvent("p123", payload1, "http://callback1.com");

        Map<String, Object> payload2 = new HashMap<>();
        payload2.put("deviceId", "device2");
        ProcessingEvent event2 = new ProcessingEvent("p124", payload2, "http://callback2.com");

        assertDoesNotThrow(() -> {
            pushProcessor.addEvent(event1);
            pushProcessor.addEvent(event2);
        });
    }

    @Test
    void getProcessorName_ShouldReturnCorrectName() {
        String processorName = pushProcessor.getProcessorName();
        assertEquals("PushProcessor", processorName);
    }

    @Test
    void stop_ShouldStopProcessor() {
        assertDoesNotThrow(() -> pushProcessor.stop());
    }
}
