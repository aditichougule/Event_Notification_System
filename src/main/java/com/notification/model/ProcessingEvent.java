package com.notification.model;

import java.util.Map;

public class ProcessingEvent {
    private String eventId;
    private Map<String, Object> payload;
    private String callbackUrl;

    public ProcessingEvent(String eventId, Map<String, Object> payload, String callbackUrl) {
        this.eventId = eventId;
        this.payload = payload;
        this.callbackUrl = callbackUrl;
    }

    public String getEventId() {
        return eventId;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public String getCallbackUrl() {
        return callbackUrl;
    }

    @Override
    public String toString() {
        return "ProcessingEvent{" +
                "eventId='" + eventId + '\'' +
                ", payload=" + payload +
                ", callbackUrl=" + callbackUrl +
                '}';
    }
}
