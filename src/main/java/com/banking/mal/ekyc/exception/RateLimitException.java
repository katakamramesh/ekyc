package com.banking.mal.ekyc.exception;

public class RateLimitException extends ServiceException {
    public RateLimitException(String message, String correlationId) {
        super(message, correlationId);
    }
}
