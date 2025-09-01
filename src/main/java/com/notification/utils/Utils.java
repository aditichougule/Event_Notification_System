package com.notification.utils;

import com.notification.model.EventType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Utils {
    private static final Logger logger = LoggerFactory.getLogger(Utils.class);
    private static final Random random = new Random();
    private static final double FAILURE_RATE = 0.10; // 10% failure rate
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'")
            .withZone(ZoneOffset.UTC);

    /**
     * Returns true 90% of the time and false 10% of the time
     */
    public static boolean randomFailure() {
        double value = random.nextDouble();
        return value >= FAILURE_RATE;
    }

    /**
     * Process callback for event processing result
     * @param callbackUrl The URL to send the callback to
     * @param eventId The ID of the processed event
     * @param success Whether the processing was successful
     * @param errorMessage Optional error message (null if success is true)
     * @param eventType The type of event (EMAIL, SMS, PUSH)
     * @return true if callback was successful, false otherwise
     */
    public static boolean processCallback(String callbackUrl, String eventId, boolean success, String errorMessage, EventType eventType) {
        try {
            String timestamp = formatter.format(Instant.now()); // Format year, month, day, hour, minute, second
            // "20250701T123456Z"

            Map<String, Object> callbackBody = new HashMap<>();
            callbackBody.put("eventId", eventId);
            callbackBody.put("status", success ? "COMPLETED" : "FAILED");
            callbackBody.put("eventType", eventType.toString());
            callbackBody.put("processedAt", timestamp);
            
            if (!success && errorMessage != null) {
                callbackBody.put("errorMessage", errorMessage);
            }

            String jsonBody = objectMapper.writeValueAsString(callbackBody);

            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(callbackUrl))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .timeout(Duration.ofSeconds(5))
                .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            
            boolean callbackSuccess = response.statusCode() >= 200 && response.statusCode() < 300;
            if (!callbackSuccess) {
                logger.error("Callback failed for event {}: HTTP {}", eventId, response.statusCode());
            }
            return callbackSuccess;

        } catch (Exception e) {
            logger.error("Error processing callback for event {}: {}", eventId, e.getMessage());
            return false;
        }
    }
}