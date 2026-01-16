package com.banking.mal.ekyc.exception;

public class ValidationException extends ServiceException {
    public ValidationException(String message, String correlationId) {
        super(message, correlationId);
    }
}
