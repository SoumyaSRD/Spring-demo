package com.spring.jpa.shared.util.exception;

public class BusinessException extends RuntimeException {

    private final String code;

    public BusinessException(String code, String message) {
        super(message); // ✅ enables getMessage()
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
