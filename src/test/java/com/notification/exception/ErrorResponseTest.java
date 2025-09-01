package com.notification.exception;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ErrorResponseTest {

    @Test
    void constructor_WithValidParameters_ShouldCreateErrorResponse() {
        String message = "Test error message";
        List<String> errors = Arrays.asList("Error 1", "Error 2");

        ErrorResponse errorResponse = new ErrorResponse(message, errors);

        assertEquals(message, errorResponse.getMessage());
        assertEquals(errors, errorResponse.getErrors());
    }

    @Test
    void constructor_WithNullMessage_ShouldCreateErrorResponse() {
        List<String> errors = Arrays.asList("Error 1");

        ErrorResponse errorResponse = new ErrorResponse(null, errors);

        assertNull(errorResponse.getMessage());
        assertEquals(errors, errorResponse.getErrors());
    }

    @Test
    void constructor_WithNullErrors_ShouldCreateErrorResponse() {
        String message = "Test error message";

        ErrorResponse errorResponse = new ErrorResponse(message, null);

        assertEquals(message, errorResponse.getMessage());
        assertNull(errorResponse.getErrors());
    }

    @Test
    void constructor_WithEmptyErrors_ShouldCreateErrorResponse() {
        String message = "Test error message";
        List<String> errors = Arrays.asList();

        ErrorResponse errorResponse = new ErrorResponse(message, errors);

        assertEquals(message, errorResponse.getMessage());
        assertEquals(errors, errorResponse.getErrors());
        assertTrue(errorResponse.getErrors().isEmpty());
    }

    @Test
    void getters_ShouldReturnCorrectValues() {
        String message = "Validation failed";
        List<String> errors = Arrays.asList("Field 1 is required", "Field 2 is invalid");

        ErrorResponse errorResponse = new ErrorResponse(message, errors);

        assertEquals(message, errorResponse.getMessage());
        assertEquals(errors, errorResponse.getErrors());
        assertEquals(2, errorResponse.getErrors().size());
        assertEquals("Field 1 is required", errorResponse.getErrors().get(0));
        assertEquals("Field 2 is invalid", errorResponse.getErrors().get(1));
    }

    @Test
    void errorResponse_WithMultipleErrors_ShouldWorkCorrectly() {
        String message = "Multiple validation errors";
        List<String> errors = Arrays.asList(
                "Name is required",
                "Email format is invalid",
                "Age must be positive",
                "Phone number is required"
        );

        ErrorResponse errorResponse = new ErrorResponse(message, errors);

        assertEquals(message, errorResponse.getMessage());
        assertEquals(4, errorResponse.getErrors().size());
        assertTrue(errorResponse.getErrors().contains("Name is required"));
        assertTrue(errorResponse.getErrors().contains("Email format is invalid"));
        assertTrue(errorResponse.getErrors().contains("Age must be positive"));
        assertTrue(errorResponse.getErrors().contains("Phone number is required"));
    }
}
