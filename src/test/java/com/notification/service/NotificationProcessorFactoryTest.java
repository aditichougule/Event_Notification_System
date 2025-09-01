package com.notification.service;

import com.notification.model.EventType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationProcessorFactoryTest {

    private NotificationProcessorFactory factory;

    @BeforeEach
    void setUp() {
        factory = new NotificationProcessorFactory();
    }

    @Test
    void createProcessor_WithEmailType_ShouldReturnEmailProcessor() {
        NotificationProcessor processor = factory.createProcessor(EventType.EMAIL);

        assertNotNull(processor);
        assertTrue(processor instanceof EmailProcessor);
    }

    @Test
    void createProcessor_WithSmsType_ShouldReturnSmsProcessor() {
        NotificationProcessor processor = factory.createProcessor(EventType.SMS);

        assertNotNull(processor);
        assertTrue(processor instanceof SMSProcessor);
    }

    @Test
    void createProcessor_WithPushType_ShouldReturnPushProcessor() {
        NotificationProcessor processor = factory.createProcessor(EventType.PUSH);

        assertNotNull(processor);
        assertTrue(processor instanceof PushProcessor);
    }

    @Test
    void createProcessor_WithNullType_ShouldThrowException() {
        assertThrows(NullPointerException.class, () -> factory.createProcessor(null));
    }

    @Test
    void createProcessor_WithMultipleCalls_ShouldReturnDifferentInstances() {
        NotificationProcessor processor1 = factory.createProcessor(EventType.EMAIL);
        NotificationProcessor processor2 = factory.createProcessor(EventType.EMAIL);

        assertNotNull(processor1);
        assertNotNull(processor2);
        assertNotSame(processor1, processor2);
    }

    @Test
    void createProcessor_WithAllTypes_ShouldReturnCorrectProcessors() {
        NotificationProcessor emailProcessor = factory.createProcessor(EventType.EMAIL);
        NotificationProcessor smsProcessor = factory.createProcessor(EventType.SMS);
        NotificationProcessor pushProcessor = factory.createProcessor(EventType.PUSH);

        assertTrue(emailProcessor instanceof EmailProcessor);
        assertTrue(smsProcessor instanceof SMSProcessor);
        assertTrue(pushProcessor instanceof PushProcessor);
    }
}
