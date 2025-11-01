package com.aigreentick.services.organization.exception;

/**
 * Exception thrown when an organization operation is not allowed.
 */
public class OrganizationOperationNotAllowedException extends RuntimeException {
    
    public OrganizationOperationNotAllowedException(String message) {
        super(message);
    }
    
    public OrganizationOperationNotAllowedException(String message, Throwable cause) {
        super(message, cause);
    }
}
