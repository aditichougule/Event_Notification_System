package com.notification.controller;

import com.notification.model.Event;
import com.notification.model.EventResponse;
import com.notification.model.ProcessingEvent;
import com.notification.service.NotificationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.annotation.Validated;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@Validated
public class EventController {
    private final NotificationService notificationService;

    public EventController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/events")
    public ResponseEntity<EventResponse> createEvent(@Valid @RequestBody Event event) {
        // Generate event ID based on event type
        if (event.getCallbackUrl() == null) {
            return ResponseEntity.badRequest().body(new EventResponse("ERROR", "Callback URL is required"));
        }

        String prefix = switch (event.getEventType()) {
            case EMAIL -> "e";
            case SMS -> "s";
            case PUSH -> "p";
        };
        
        // Generate UUID
        String uuid = UUID.randomUUID().toString();
        String eventId = prefix + uuid;

        // Create processing event and add to appropriate queue
        ProcessingEvent processingEvent = new ProcessingEvent(eventId, event.getPayload(), event.getCallbackUrl());
        notificationService.addEventToProcessor(event.getEventType(), processingEvent);

        EventResponse response = new EventResponse(
            eventId,
            "Event accepted for processing."
        );

        return ResponseEntity.ok(response);
    }
}