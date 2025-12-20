package com.spring.jpa.shared.util.exception;

import java.util.List;

import org.springframework.boot.context.properties.bind.BindException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.jpa.shared.util.response.ApiResponse;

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
        public ResponseEntity<ApiResponse<?>> handleValidationErrors(
                        MethodArgumentNotValidException ex) {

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

                // log.warn("Business error [{}]", ex.getCode(), ex);

                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(ApiResponse.error(
                                                ex.getMessage(),
                                                HttpStatus.BAD_REQUEST));
        }

        @ExceptionHandler(DataIntegrityViolationException.class)
        public ResponseEntity<ApiResponse<?>> handleDataIntegrityViolation(
                        DataIntegrityViolationException ex) {
                System.out.println("loda___________________________________>>>>>>>>>>>>" + ex.getMessage());

                // 🔥 Log full DB error for developers
                // log.error("Database constraint violation", ex);

                // 🔍 Optional: detect specific constraint
                String message = "Invalid or duplicate data";

                Throwable cause = ex.getCause();
                if (cause instanceof org.hibernate.exception.ConstraintViolationException cve) {
                        if (cve.getConstraintName() != null
                                        && cve.getConstraintName().contains("email")) {
                                message = "Student with this email already exists";
                        }
                }

                // 🛡 Safe client response
                return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST) // or CONFLICT (409)
                                .body(ApiResponse.error(
                                                message,
                                                HttpStatus.BAD_REQUEST));
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<ApiResponse<?>> handleGeneric(Exception ex) {
                ex.printStackTrace(); // IMPORTANT while debugging
                return ResponseEntity
                                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(ApiResponse.error(
                                                "Internal Server Error",
                                                HttpStatus.INTERNAL_SERVER_ERROR));
        }

}
