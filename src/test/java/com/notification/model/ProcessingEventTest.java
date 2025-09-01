package com.notification.model;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ProcessingEventTest {

    @Test
    void constructor_WithValidParameters_ShouldCreateEvent() {
        String eventId = "e123";
        Map<String, Object> payload = new HashMap<>();
        payload.put("to", "test@example.com");
        String callbackUrl = "http://example.com/callback";

        ProcessingEvent event = new ProcessingEvent(eventId, payload, callbackUrl);

        assertEquals(eventId, event.getEventId());
        assertEquals(payload, event.getPayload());
        assertEquals(callbackUrl, event.getCallbackUrl());
    }

    @Test
    void constructor_WithNullParameters_ShouldCreateEvent() {
        ProcessingEvent event = new ProcessingEvent(null, null, null);

        assertNull(event.getEventId());
        assertNull(event.getPayload());
        assertNull(event.getCallbackUrl());
    }

    @Test
    void constructor_WithEmptyPayload_ShouldCreateEvent() {
        String eventId = "s123";
        Map<String, Object> emptyPayload = new HashMap<>();
        String callbackUrl = "http://example.com/callback";

        ProcessingEvent event = new ProcessingEvent(eventId, emptyPayload, callbackUrl);

        assertEquals(eventId, event.getEventId());
        assertEquals(emptyPayload, event.getPayload());
        assertEquals(callbackUrl, event.getCallbackUrl());
        assertTrue(event.getPayload().isEmpty());
    }

    @Test
    void toString_ShouldReturnFormattedString() {
        String eventId = "p123";
        Map<String, Object> payload = new HashMap<>();
        payload.put("deviceId", "device123");
        payload.put("title", "Test Push");
        String callbackUrl = "http://example.com/callback";

        ProcessingEvent event = new ProcessingEvent(eventId, payload, callbackUrl);

        String result = event.toString();

        assertTrue(result.contains("ProcessingEvent{"));
        assertTrue(result.contains("eventId='p123'"));
        assertTrue(result.contains("callbackUrl=http://example.com/callback"));
    }

    @Test
    void toString_WithNullValues_ShouldReturnFormattedString() {
        ProcessingEvent event = new ProcessingEvent(null, null, null);

        String result = event.toString();

        assertTrue(result.contains("ProcessingEvent{"));
        assertTrue(result.contains("eventId='null'"));
        assertTrue(result.contains("payload=null"));
        assertTrue(result.contains("callbackUrl=null"));
    }

    @Test
    void getters_ShouldReturnCorrectValues() {
        String eventId = "e456";
        Map<String, Object> payload = new HashMap<>();
        payload.put("to", "user@example.com");
        payload.put("subject", "Test Subject");
        payload.put("body", "Test Body");
        String callbackUrl = "https://api.example.com/webhook";

        ProcessingEvent event = new ProcessingEvent(eventId, payload, callbackUrl);

        assertEquals(eventId, event.getEventId());
        assertEquals(payload, event.getPayload());
        assertEquals(callbackUrl, event.getCallbackUrl());
        assertEquals("user@example.com", event.getPayload().get("to"));
        assertEquals("Test Subject", event.getPayload().get("subject"));
        assertEquals("Test Body", event.getPayload().get("body"));
    }

    @Test
    void event_WithComplexPayload_ShouldWorkCorrectly() {
        String eventId = "s789";
        Map<String, Object> complexPayload = new HashMap<>();
        complexPayload.put("to", "+1234567890");
        complexPayload.put("message", "Hello World");
        complexPayload.put("metadata", Map.of("priority", "high", "retry", 3));
        String callbackUrl = "http://callback.example.com/notify";

        ProcessingEvent event = new ProcessingEvent(eventId, complexPayload, callbackUrl);

        assertEquals(eventId, event.getEventId());
        assertEquals(complexPayload, event.getPayload());
        assertEquals(callbackUrl, event.getCallbackUrl());
        assertEquals("+1234567890", event.getPayload().get("to"));
        assertEquals("Hello World", event.getPayload().get("message"));
        assertNotNull(event.getPayload().get("metadata"));
    }
}
