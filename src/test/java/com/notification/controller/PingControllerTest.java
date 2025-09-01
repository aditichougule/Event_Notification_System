package com.notification.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PingController.class)
class PingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void ping_ShouldReturnPong() throws Exception {
        mockMvc.perform(get("/ping"))
                .andExpect(status().isOk())
                .andExpect(content().string("pong"));
    }

    @Test
    void testCallback_WithValidCallback_ShouldReturnSuccess() throws Exception {
        Map<String, Object> callback = new HashMap<>();
        callback.put("eventId", "e123");
        callback.put("status", "success");
        callback.put("message", "Event processed successfully");

        mockMvc.perform(post("/test_callback")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"eventId\":\"e123\",\"status\":\"success\",\"message\":\"Event processed successfully\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Callback received"));
    }

    @Test
    void testCallback_WithEmptyCallback_ShouldReturnSuccess() throws Exception {
        mockMvc.perform(post("/test_callback")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Callback received"));
    }

    @Test
    void testCallback_WithNullCallback_ShouldReturnSuccess() throws Exception {
        mockMvc.perform(post("/test_callback")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Callback received"));
    }

    @Test
    void testCallback_WithInvalidJson_ShouldReturnBadRequest() throws Exception {
        mockMvc.perform(post("/test_callback")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ invalid json }"))
                .andExpect(status().isBadRequest());
    }
}
