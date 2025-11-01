package com.aigreentick.services.organization.exception;

/**
 * Exception thrown when organization validation fails.
 */
public class OrganizationValidationException extends RuntimeException {
    
    public OrganizationValidationException(String message) {
        super(message);
    }
    
    public OrganizationValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
