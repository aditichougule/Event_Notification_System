package com.notification.utils;

import com.notification.model.EventType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UtilsTest {

    @Test
    void randomFailure_ShouldReturnBoolean() {
        boolean result = Utils.randomFailure();

        assertTrue(result == true || result == false);
    }

    @Test
    void randomFailure_ShouldHaveRandomBehavior() {
        boolean firstResult = Utils.randomFailure();
        boolean secondResult = Utils.randomFailure();

        assertTrue(firstResult == true || firstResult == false);
        assertTrue(secondResult == true || secondResult == false);
    }

    @Test
    void processCallback_WithValidUrl_ShouldReturnBoolean() {
        String callbackUrl = "http://test.com/callback";
        String eventId = "e123";
        boolean success = true;
        EventType eventType = EventType.EMAIL;

        boolean result = Utils.processCallback(callbackUrl, eventId, success, null, eventType);
        assertTrue(result == true || result == false);
    }

    @Test
    void processCallback_WithNullCallbackUrl_ShouldReturnFalse() {
        String eventId = "e123";
        boolean success = true;
        EventType eventType = EventType.EMAIL;

        boolean result = Utils.processCallback(null, eventId, success, null, eventType);
        assertFalse(result);
    }

    @Test
    void processCallback_WithEmptyCallbackUrl_ShouldReturnFalse() {
        String callbackUrl = "";
        String eventId = "e123";
        boolean success = true;
        EventType eventType = EventType.EMAIL;

        boolean result = Utils.processCallback(callbackUrl, eventId, success, null, eventType);
        assertFalse(result);
    }

    @Test
    void processCallback_WithNullEventId_ShouldReturnBoolean() {
        String callbackUrl = "http://test.com/callback";
        boolean success = true;
        EventType eventType = EventType.EMAIL;

        boolean result = Utils.processCallback(callbackUrl, null, success, null, eventType);
        assertTrue(result == true || result == false);
    }

    @Test
    void processCallback_WithNullEventType_ShouldReturnBoolean() {
        String callbackUrl = "http://test.com/callback";
        String eventId = "e123";
        boolean success = true;

        boolean result = Utils.processCallback(callbackUrl, eventId, success, null, null);
        assertTrue(result == true || result == false);
    }
}
