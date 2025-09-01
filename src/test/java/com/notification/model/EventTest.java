package com.notification.model;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class EventTest {

    @Test
    void constructor_WithValidParameters_ShouldCreateEvent() {
        EventType eventType = EventType.EMAIL;
        Map<String, Object> payload = new HashMap<>();
        payload.put("to", "test@example.com");
        payload.put("subject", "Test Subject");
        String callbackUrl = "http://example.com/callback";

        Event event = new Event();
        event.setEventType(eventType);
        event.setPayload(payload);
        event.setCallbackUrl(callbackUrl);

        assertEquals(eventType, event.getEventType());
        assertEquals(payload, event.getPayload());
        assertEquals(callbackUrl, event.getCallbackUrl());
    }

    @Test
    void constructor_WithNullParameters_ShouldCreateEvent() {
        Event event = new Event();
        event.setEventType(null);
        event.setPayload(null);
        event.setCallbackUrl(null);

        assertNull(event.getEventType());
        assertNull(event.getPayload());
        assertNull(event.getCallbackUrl());
    }

    @Test
    void constructor_WithEmptyPayload_ShouldCreateEvent() {
        EventType eventType = EventType.SMS;
        Map<String, Object> emptyPayload = new HashMap<>();
        String callbackUrl = "http://example.com/callback";

        Event event = new Event();
        event.setEventType(eventType);
        event.setPayload(emptyPayload);
        event.setCallbackUrl(callbackUrl);

        assertEquals(eventType, event.getEventType());
        assertEquals(emptyPayload, event.getPayload());
        assertEquals(callbackUrl, event.getCallbackUrl());
        assertTrue(event.getPayload().isEmpty());
    }

    @Test
    void getters_ShouldReturnCorrectValues() {
        EventType eventType = EventType.PUSH;
        Map<String, Object> payload = new HashMap<>();
        payload.put("deviceId", "device123");
        payload.put("title", "Test Push");
        payload.put("body", "Test Body");
        String callbackUrl = "https://api.example.com/webhook";

        Event event = new Event();
        event.setEventType(eventType);
        event.setPayload(payload);
        event.setCallbackUrl(callbackUrl);

        assertEquals(eventType, event.getEventType());
        assertEquals(payload, event.getPayload());
        assertEquals(callbackUrl, event.getCallbackUrl());
        assertEquals("device123", event.getPayload().get("deviceId"));
        assertEquals("Test Push", event.getPayload().get("title"));
        assertEquals("Test Body", event.getPayload().get("body"));
    }

    @Test
    void event_WithComplexPayload_ShouldWorkCorrectly() {
        EventType eventType = EventType.EMAIL;
        Map<String, Object> complexPayload = new HashMap<>();
        complexPayload.put("to", "user@example.com");
        complexPayload.put("cc", List.of("cc1@example.com", "cc2@example.com"));
        complexPayload.put("bcc", List.of("bcc@example.com"));
        complexPayload.put("subject", "Complex Email");
        complexPayload.put("body", "This is a complex email body");
        complexPayload.put("attachments", List.of("file1.pdf", "file2.jpg"));
        complexPayload.put("metadata", Map.of("priority", "high", "retry", 3));
        String callbackUrl = "http://callback.example.com/notify";

        Event event = new Event();
        event.setEventType(eventType);
        event.setPayload(complexPayload);
        event.setCallbackUrl(callbackUrl);

        assertEquals(eventType, event.getEventType());
        assertEquals(complexPayload, event.getPayload());
        assertEquals(callbackUrl, event.getCallbackUrl());
        assertEquals("user@example.com", event.getPayload().get("to"));
        assertNotNull(event.getPayload().get("cc"));
        assertNotNull(event.getPayload().get("bcc"));
        assertNotNull(event.getPayload().get("attachments"));
        assertNotNull(event.getPayload().get("metadata"));
    }
}
