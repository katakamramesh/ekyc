package com.banking.mal.ekyc.exception;

// Base exception for service-related errors
public class ServiceException extends RuntimeException {
    private final String correlationId;

    public ServiceException(String message, String correlationId) {
        super(message);
        this.correlationId = correlationId;
    }

    public String getCorrelationId() {
        return correlationId;
    }
}
