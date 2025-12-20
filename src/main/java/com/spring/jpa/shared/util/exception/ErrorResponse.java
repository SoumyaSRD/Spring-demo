package com.spring.jpa.shared.util.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    private boolean success; // always false
    private String message; // error message
    private int status; // HTTP status code
    private LocalDateTime timestamp; // error time
}
