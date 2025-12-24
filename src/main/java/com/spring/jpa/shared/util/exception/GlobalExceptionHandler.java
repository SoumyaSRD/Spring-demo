package com.spring.jpa.shared.util.exception;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus; // ← Added this
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.jpa.shared.util.response.ApiResponse;

import jakarta.persistence.PersistenceException;

@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ApiResponse<?>> handleNotFound(ResourceNotFoundException ex) {
                return ResponseEntity
                                .status(HttpStatus.NOT_FOUND)
                                .body(ApiResponse.error(ex.getMessage(), HttpStatus.NOT_FOUND));
        }

        @ExceptionHandler(BadRequestException.class)
        public ResponseEntity<ApiResponse<?>> handleBadRequest(BadRequestException ex) {
                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(ApiResponse.error(ex.getMessage(), HttpStatus.BAD_REQUEST));
        }

        // ✅ DATABASE CONSTRAINT VIOLATION (UNIQUE, FK, NOT NULL)
        @ExceptionHandler(DataIntegrityViolationException.class)
        public ResponseEntity<ApiResponse<?>> handleDataIntegrity(DataIntegrityViolationException ex) {

                String message = "Database constraint violation";

                // Optional: customize message
                if (ex.getMostSpecificCause() != null &&
                                ex.getMostSpecificCause().getMessage().contains("email")) {
                        message = "Email already exists";
                }

                return ResponseEntity
                                .status(HttpStatus.CONFLICT)
                                .body(ApiResponse.error(message, HttpStatus.CONFLICT));
        }

        // ✅ TRANSACTION / JPA ERRORS
        @ExceptionHandler({
                        TransactionSystemException.class,
                        PersistenceException.class
        })
        public ResponseEntity<ApiResponse<?>> handleJpaErrors(RuntimeException ex) {
                return ResponseEntity
                                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(ApiResponse.error(
                                                "Database error occurred",
                                                HttpStatus.INTERNAL_SERVER_ERROR));
        }

        @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
        public ResponseEntity<ApiResponse<?>> handleMethodNotSupported(Exception ex) {
                return ResponseEntity
                                .status(HttpStatus.METHOD_NOT_ALLOWED)
                                .body(ApiResponse.error(
                                                "HTTP method not supported for this endpoint",
                                                HttpStatus.METHOD_NOT_ALLOWED));
        }

        @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
        public ResponseEntity<ApiResponse<?>> handleUnreadable(Exception ex) {
                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(ApiResponse.error(
                                                "Malformed or missing request body",
                                                HttpStatus.BAD_REQUEST));
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ApiResponse<?>> handleValidationErrors(MethodArgumentNotValidException ex) {

                List<String> errors = ex.getBindingResult()
                                .getFieldErrors()
                                .stream()
                                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                                .toList();

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(ApiResponse.validationError(
                                                "Validation failed",
                                                HttpStatus.BAD_REQUEST,
                                                errors));
        }

        @ExceptionHandler(BusinessException.class)
        public ResponseEntity<ApiResponse<?>> handleBusiness(BusinessException ex) {
                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(ApiResponse.error(ex.getMessage(), HttpStatus.BAD_REQUEST));
        }

        @ExceptionHandler(DuplicateResourceException.class)
        public ResponseEntity<ApiResponse<?>> handleDuplicate(DuplicateResourceException ex) {
                return ResponseEntity
                                .status(HttpStatus.CONFLICT)
                                .body(ApiResponse.error(ex.getMessage(), HttpStatus.CONFLICT));
        }

        // ⚠️ MUST BE LAST
        @ExceptionHandler(Exception.class)
        public ResponseEntity<ApiResponse<?>> handleGeneric(Exception ex) {
                return ResponseEntity
                                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(ApiResponse.error(
                                                "Internal Server Error",
                                                HttpStatus.INTERNAL_SERVER_ERROR));
        }
}