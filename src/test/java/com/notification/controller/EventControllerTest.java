package com.notification.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification.model.Event;
import com.notification.model.EventResponse;
import com.notification.model.EventType;
import com.notification.service.NotificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EventController.class)
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NotificationService notificationService;

    @Autowired
    private ObjectMapper objectMapper;

    private Event validEvent;

    @BeforeEach
    void setUp() {
        validEvent = new Event();
        validEvent.setEventType(EventType.EMAIL);
        validEvent.setPayload(Map.of("to", "test@example.com", "subject", "Test Subject"));
        validEvent.setCallbackUrl("http://example.com/callback");
    }

    @Test
    void createEvent_WithValidEvent_ShouldReturnSuccess() throws Exception {
        doNothing().when(notificationService).addEventToProcessor(any(), any());

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validEvent)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eventId").exists())
                .andExpect(jsonPath("$.message").value("Event accepted for processing."));
    }

    @Test
    void createEvent_WithNullEventType_ShouldReturnBadRequest() throws Exception {
        Event event = new Event();
        event.setEventType(null);
        event.setPayload(Map.of("message", "Test Payload"));
        event.setCallbackUrl("http://example.com/callback");

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(event)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors[0]").value("eventType: Event type is required"));
    }

    @Test
    void createEvent_WithNullPayload_ShouldReturnBadRequest() throws Exception {
        Event event = new Event();
        event.setEventType(EventType.EMAIL);
        event.setPayload(null);
        event.setCallbackUrl("http://example.com/callback");

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(event)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors[0]").value("payload: Payload is required"));
    }

    @Test
    void createEvent_WithEmptyPayload_ShouldReturnSuccess() throws Exception {
        Event event = new Event();
        event.setEventType(EventType.EMAIL);
        event.setPayload(new HashMap<>());
        event.setCallbackUrl("http://example.com/callback");

        doNothing().when(notificationService).addEventToProcessor(any(), any());

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(event)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eventId").exists())
                .andExpect(jsonPath("$.message").value("Event accepted for processing."));
    }

    @Test
    void createEvent_WithNullCallbackUrl_ShouldReturnBadRequest() throws Exception {
        Event event = new Event();
        event.setEventType(EventType.EMAIL);
        event.setPayload(Map.of("message", "Test Payload"));
        event.setCallbackUrl(null);

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(event)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors[0]").value("callbackUrl: Callback URL cannot be empty"));
    }

    @Test
    void createEvent_WithEmptyCallbackUrl_ShouldReturnBadRequest() throws Exception {
        Event event = new Event();
        event.setEventType(EventType.EMAIL);
        event.setPayload(Map.of("message", "Test Payload"));
        event.setCallbackUrl("");

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(event)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors[0]").value("callbackUrl: Callback URL cannot be empty"));
    }

    @Test
    void createEvent_WithInvalidJson_ShouldReturnBadRequest() throws Exception {
        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ invalid json }"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createEvent_WithSmsEvent_ShouldReturnSuccess() throws Exception {
        Event smsEvent = new Event();
        smsEvent.setEventType(EventType.SMS);
        smsEvent.setPayload(Map.of("to", "+1234567890", "message", "Test SMS"));
        smsEvent.setCallbackUrl("http://example.com/callback");

        doNothing().when(notificationService).addEventToProcessor(any(), any());

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(smsEvent)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eventId").exists())
                .andExpect(jsonPath("$.message").value("Event accepted for processing."));
    }

    @Test
    void createEvent_WithPushEvent_ShouldReturnSuccess() throws Exception {
        Event pushEvent = new Event();
        pushEvent.setEventType(EventType.PUSH);
        pushEvent.setPayload(Map.of("deviceId", "device123", "title", "Test Push"));
        pushEvent.setCallbackUrl("http://example.com/callback");

        doNothing().when(notificationService).addEventToProcessor(any(), any());

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pushEvent)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eventId").exists())
                .andExpect(jsonPath("$.message").value("Event accepted for processing."));
    }
}
