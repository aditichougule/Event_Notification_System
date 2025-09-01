package com.notification.service;

import com.notification.model.ProcessingEvent;
import com.notification.model.EventType;
import com.notification.utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class EmailProcessor implements NotificationProcessor {
    private static final Logger logger = LoggerFactory.getLogger(EmailProcessor.class);
    private volatile boolean running = true;
    private final Queue<ProcessingEvent> eventQueue = new LinkedList<>();
    private final Lock mutex = new ReentrantLock();

    @Override
    public void run() {
        while (running) {
            try {
                processEvent();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    @Override
    public void processEvent() throws InterruptedException {
        ProcessingEvent event = null;
        mutex.lock();
        try {
            if (!eventQueue.isEmpty()) {
                event = eventQueue.poll();
            }
        } finally {
            mutex.unlock();
        }

        if (event != null) {
            Thread.sleep(5000); // Simulate processing time
            boolean success = Utils.randomFailure();
            String errorMessage = null;

            if (success) {
                logger.info("Successfully processed EMAIL event: {}", event);
            } else {
                errorMessage = "Simulated processing failure";
                logger.error("{} for event: {}", errorMessage, event);
            }

            // Process callback
            boolean callbackSuccess = Utils.processCallback(
                event.getCallbackUrl(),
                event.getEventId(),
                success,
                errorMessage,
                EventType.EMAIL
            );

            if (!callbackSuccess) {
                logger.error("Failed to send callback for EMAIL event: {}", event.getEventId());
            }
        } else {
            logger.debug("No EMAIL events to process, waiting...");
        }
    }

    @Override
    public void addEvent(ProcessingEvent event) {
        mutex.lock();
        try {
            eventQueue.offer(event);
            logger.info("Added new EMAIL event to queue: {}", event.getEventId());
        } finally {
            mutex.unlock();
        }
    }

    @Override
    public String getProcessorName() {
        return "EmailProcessor";
    }

    public void stop() {
        running = false;
    }
}