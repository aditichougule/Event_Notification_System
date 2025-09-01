package com.notification.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EventResponseTest {

    @Test
    void constructor_WithValidParameters_ShouldCreateEventResponse() {
        String eventId = "e123";
        String message = "Event created successfully";

        EventResponse response = new EventResponse(eventId, message);

        assertEquals(eventId, response.getEventId());
        assertEquals(message, response.getMessage());
    }

    @Test
    void constructor_WithNullParameters_ShouldCreateEventResponse() {
        EventResponse response = new EventResponse(null, null);

        assertNull(response.getEventId());
        assertNull(response.getMessage());
    }

    @Test
    void constructor_WithEmptyStrings_ShouldCreateEventResponse() {
        String eventId = "";
        String message = "";

        EventResponse response = new EventResponse(eventId, message);

        assertEquals(eventId, response.getEventId());
        assertEquals(message, response.getMessage());
    }

    @Test
    void getters_ShouldReturnCorrectValues() {
        String eventId = "s456";
        String message = "SMS event processed";

        EventResponse response = new EventResponse(eventId, message);

        assertEquals(eventId, response.getEventId());
        assertEquals(message, response.getMessage());
    }

    @Test
    void eventResponse_WithLongMessage_ShouldWorkCorrectly() {
        String eventId = "p789";
        String message = "This is a very long message that describes the successful processing of a push notification event with detailed information about the delivery status and any relevant metadata";

        EventResponse response = new EventResponse(eventId, message);

        assertEquals(eventId, response.getEventId());
        assertEquals(message, response.getMessage());
        assertTrue(response.getMessage().length() > 100);
    }

    @Test
    void eventResponse_WithSpecialCharacters_ShouldWorkCorrectly() {
        String eventId = "e@#$%";
        String message = "Event processed with special characters: @#$%^&*()";

        EventResponse response = new EventResponse(eventId, message);

        assertEquals(eventId, response.getEventId());
        assertEquals(message, response.getMessage());
    }
}
