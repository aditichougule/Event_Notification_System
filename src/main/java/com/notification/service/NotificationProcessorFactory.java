package com.notification.service;

import com.notification.model.EventType;
import org.springframework.stereotype.Component;

@Component
public class NotificationProcessorFactory {
    
    public NotificationProcessor createProcessor(EventType eventType) {
        return switch (eventType) {
            case EMAIL -> new EmailProcessor();
            case SMS -> new SMSProcessor();
            case PUSH -> new PushProcessor();
        };
    }
}
