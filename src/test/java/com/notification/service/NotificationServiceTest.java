package com.notification.service;

import com.notification.model.EventType;
import com.notification.model.ProcessingEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NotificationServiceTest {

    private NotificationProcessorFactory processorFactory;
    private NotificationProcessor emailProcessor;
    private NotificationProcessor smsProcessor;
    private NotificationProcessor pushProcessor;

    private NotificationService notificationService;

    @BeforeEach
    void setUp() {
        processorFactory = mock(NotificationProcessorFactory.class);
        emailProcessor = mock(NotificationProcessor.class);
        smsProcessor = mock(NotificationProcessor.class);
        pushProcessor = mock(NotificationProcessor.class);

        when(processorFactory.createProcessor(EventType.EMAIL)).thenReturn(emailProcessor);
        when(processorFactory.createProcessor(EventType.SMS)).thenReturn(smsProcessor);
        when(processorFactory.createProcessor(EventType.PUSH)).thenReturn(pushProcessor);

        notificationService = new NotificationService(processorFactory);
    }

    @Test
    void init_ShouldCreateAndStartAllProcessors() {
        NotificationService service = new NotificationService(processorFactory);

        service.init();

        verify(processorFactory).createProcessor(EventType.EMAIL);
        verify(processorFactory).createProcessor(EventType.SMS);
        verify(processorFactory).createProcessor(EventType.PUSH);
    }

    @Test
    void addEventToProcessor_WithValidEvent_ShouldAddEventToQueue() {
        notificationService.init();
        Map<String, Object> payload = new HashMap<>();
        payload.put("to", "test@example.com");
        payload.put("subject", "Test Subject");
        ProcessingEvent event = new ProcessingEvent("e123", payload, "http://callback.com");

        notificationService.addEventToProcessor(EventType.EMAIL, event);

        verify(emailProcessor).addEvent(event);
    }

    @Test
    void addEventToProcessor_WithSmsEvent_ShouldAddEventToSmsProcessor() {
        notificationService.init();
        Map<String, Object> payload = new HashMap<>();
        payload.put("to", "+1234567890");
        payload.put("message", "Test SMS");
        ProcessingEvent event = new ProcessingEvent("s123", payload, "http://callback.com");

        notificationService.addEventToProcessor(EventType.SMS, event);

        verify(smsProcessor).addEvent(event);
    }

    @Test
    void addEventToProcessor_WithPushEvent_ShouldAddEventToPushProcessor() {
        notificationService.init();
        Map<String, Object> payload = new HashMap<>();
        payload.put("deviceId", "device123");
        payload.put("title", "Test Push");
        ProcessingEvent event = new ProcessingEvent("p123", payload, "http://callback.com");

        notificationService.addEventToProcessor(EventType.PUSH, event);

        verify(pushProcessor).addEvent(event);
    }

    @Test
    void getProcessor_WithEmailType_ShouldReturnEmailProcessor() {
        notificationService.init();

        NotificationProcessor processor = notificationService.getProcessor(EventType.EMAIL);

        assertEquals(emailProcessor, processor);
    }

    @Test
    void getProcessor_WithSmsType_ShouldReturnSmsProcessor() {
        notificationService.init();

        NotificationProcessor processor = notificationService.getProcessor(EventType.SMS);

        assertEquals(smsProcessor, processor);
    }

    @Test
    void getProcessor_WithPushType_ShouldReturnPushProcessor() {
        notificationService.init();

        NotificationProcessor processor = notificationService.getProcessor(EventType.PUSH);

        assertEquals(pushProcessor, processor);
    }

    @Test
    void addEventToProcessor_WithNullProcessor_ShouldNotThrowException() {
        NotificationService serviceWithoutProcessor = new NotificationService(processorFactory);
        
        ProcessingEvent event = new ProcessingEvent("testId", Map.of("key", "value"), "http://callback.url");
        
        assertDoesNotThrow(() -> serviceWithoutProcessor.addEventToProcessor(EventType.EMAIL, event));
    }
}
