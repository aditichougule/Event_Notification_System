package com.notification.service;

import com.notification.model.ProcessingEvent;

public interface NotificationProcessor extends Runnable {
    void processEvent() throws InterruptedException;
    String getProcessorName();
    void addEvent(ProcessingEvent event);
}