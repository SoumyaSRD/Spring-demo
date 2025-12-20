package com.spring.jpa.shared.util.response;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;

public record ApiResponse<T>(
        boolean success,
        String message,
        T data,
        int status,
        LocalDateTime timestamp,
        List<String> validationErrors // ✅ new field
) {

    /* SUCCESS RESPONSE */
    public static <T> ApiResponse<T> success(
            String message,
            T data,
            HttpStatus status) {

        return new ApiResponse<>(
                true,
                message,
                data,
                status.value(),
                LocalDateTime.now(),
                null);
    }

    /* GENERIC ERROR RESPONSE */
    public static ApiResponse<?> error(
            String message,
            HttpStatus status) {

        return new ApiResponse<>(
                false,
                message,
                null,
                status.value(),
                LocalDateTime.now(),
                null);
    }

    /* VALIDATION ERROR RESPONSE */
    public static ApiResponse<?> validationError(
            String message,
            HttpStatus status,
            List<String> errors) {

        return new ApiResponse<>(
                false,
                message,
                null,
                status.value(),
                LocalDateTime.now(),
                errors);
    }
}
