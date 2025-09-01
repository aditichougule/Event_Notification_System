package com.notification.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EventTypeTest {

    @Test
    void eventType_ShouldHaveCorrectValues() {
        assertEquals("EMAIL", EventType.EMAIL.name());
        assertEquals("SMS", EventType.SMS.name());
        assertEquals("PUSH", EventType.PUSH.name());
    }

    @Test
    void eventType_ShouldHaveCorrectOrdinal() {
        assertEquals(0, EventType.EMAIL.ordinal());
        assertEquals(1, EventType.SMS.ordinal());
        assertEquals(2, EventType.PUSH.ordinal());
    }

    @Test
    void eventType_ShouldBeComparable() {
        assertTrue(EventType.EMAIL.compareTo(EventType.SMS) < 0);
        assertTrue(EventType.SMS.compareTo(EventType.PUSH) < 0);
        assertTrue(EventType.EMAIL.compareTo(EventType.PUSH) < 0);
        assertEquals(0, EventType.EMAIL.compareTo(EventType.EMAIL));
    }

    @Test
    void eventType_ShouldBeEqual() {
        assertEquals(EventType.EMAIL, EventType.EMAIL);
        assertEquals(EventType.SMS, EventType.SMS);
        assertEquals(EventType.PUSH, EventType.PUSH);
    }

    @Test
    void eventType_ShouldNotBeEqual() {
        assertNotEquals(EventType.EMAIL, EventType.SMS);
        assertNotEquals(EventType.SMS, EventType.PUSH);
        assertNotEquals(EventType.EMAIL, EventType.PUSH);
    }

    @Test
    void eventType_ShouldHaveCorrectToString() {
        assertEquals("EMAIL", EventType.EMAIL.toString());
        assertEquals("SMS", EventType.SMS.toString());
        assertEquals("PUSH", EventType.PUSH.toString());
    }

    @Test
    void eventType_ShouldHaveCorrectHashCode() {
        assertEquals(EventType.EMAIL.hashCode(), EventType.EMAIL.hashCode());
        assertEquals(EventType.SMS.hashCode(), EventType.SMS.hashCode());
        assertEquals(EventType.PUSH.hashCode(), EventType.PUSH.hashCode());
    }

    @Test
    void eventType_ShouldHaveCorrectValuesMethod() {
        EventType[] values = EventType.values();
        assertEquals(3, values.length);
        assertEquals(EventType.EMAIL, values[0]);
        assertEquals(EventType.SMS, values[1]);
        assertEquals(EventType.PUSH, values[2]);
    }

    @Test
    void eventType_ShouldHaveCorrectValueOf() {
        assertEquals(EventType.EMAIL, EventType.valueOf("EMAIL"));
        assertEquals(EventType.SMS, EventType.valueOf("SMS"));
        assertEquals(EventType.PUSH, EventType.valueOf("PUSH"));
    }

    @Test
    void eventType_ShouldThrowExceptionForInvalidValueOf() {
        assertThrows(IllegalArgumentException.class, () -> EventType.valueOf("INVALID"));
        assertThrows(IllegalArgumentException.class, () -> EventType.valueOf("email"));
        assertThrows(IllegalArgumentException.class, () -> EventType.valueOf(""));
    }
}
