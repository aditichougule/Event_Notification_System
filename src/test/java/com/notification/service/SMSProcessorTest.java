package com.notification.service;

import com.notification.model.ProcessingEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SMSProcessorTest {

    private SMSProcessor smsProcessor;

    @BeforeEach
    void setUp() {
        smsProcessor = new SMSProcessor();
    }

    @Test
    void addEvent_WithValidEvent_ShouldNotThrowException() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("to", "+1234567890");
        payload.put("message", "Test SMS");
        ProcessingEvent event = new ProcessingEvent("s123", payload, "http://callback.com");

        assertDoesNotThrow(() -> smsProcessor.addEvent(event));
    }

    @Test
    void addEvent_WithNullEvent_ShouldThrowException() {
        assertThrows(NullPointerException.class, () -> smsProcessor.addEvent(null));
    }

    @Test
    void addEvent_WithMultipleEvents_ShouldNotThrowException() {
        Map<String, Object> payload1 = new HashMap<>();
        payload1.put("to", "+1111111111");
        ProcessingEvent event1 = new ProcessingEvent("s123", payload1, "http://callback1.com");

        Map<String, Object> payload2 = new HashMap<>();
        payload2.put("to", "+2222222222");
        ProcessingEvent event2 = new ProcessingEvent("s124", payload2, "http://callback2.com");

        assertDoesNotThrow(() -> {
            smsProcessor.addEvent(event1);
            smsProcessor.addEvent(event2);
        });
    }

    @Test
    void getProcessorName_ShouldReturnCorrectName() {
        String processorName = smsProcessor.getProcessorName();
        assertEquals("SMSProcessor", processorName);
    }

    @Test
    void stop_ShouldStopProcessor() {
        assertDoesNotThrow(() -> smsProcessor.stop());
    }
}
