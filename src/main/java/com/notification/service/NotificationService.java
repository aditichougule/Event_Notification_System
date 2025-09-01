package com.notification.service;

import com.notification.model.EventType;
import com.notification.model.ProcessingEvent;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class NotificationService {
    private final NotificationProcessorFactory processorFactory;
    private final Map<EventType, NotificationProcessor> processors = new ConcurrentHashMap<>();
    private final Map<EventType, Thread> processorThreads = new ConcurrentHashMap<>();

    public NotificationService(NotificationProcessorFactory processorFactory) {
        this.processorFactory = processorFactory;
    }

    @PostConstruct
    public void init() {
        // Create processors for each type
        NotificationProcessor emailProcessor = processorFactory.createProcessor(EventType.EMAIL);
        NotificationProcessor smsProcessor = processorFactory.createProcessor(EventType.SMS);
        NotificationProcessor pushProcessor = processorFactory.createProcessor(EventType.PUSH);

        // Store processors in the map
        processors.put(EventType.EMAIL, emailProcessor);
        processors.put(EventType.SMS, smsProcessor);
        processors.put(EventType.PUSH, pushProcessor);

        // Create and start threads
        Thread emailThread = new Thread(emailProcessor, "EmailProcessor-Thread");
        Thread smsThread = new Thread(smsProcessor, "SMSProcessor-Thread");
        Thread pushThread = new Thread(pushProcessor, "PushProcessor-Thread");

        // Store threads in the map
        processorThreads.put(EventType.EMAIL, emailThread);
        processorThreads.put(EventType.SMS, smsThread);
        processorThreads.put(EventType.PUSH, pushThread);

        // Start all threads
        emailThread.start();
        smsThread.start();
        pushThread.start();
    }

    public void addEventToProcessor(EventType type, ProcessingEvent event) {
        NotificationProcessor processor = processors.get(type);
        if (processor != null) {
            processor.addEvent(event);
        }
    }

    public NotificationProcessor getProcessor(EventType type) {
        return processors.get(type);
    }
}