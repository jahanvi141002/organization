package com.aigreentick.services.organization.exception;

/**
 * Exception thrown when trying to create an organization with an email that already exists.
 */
public class OrganizationEmailAlreadyExistsException extends RuntimeException {
    
    public OrganizationEmailAlreadyExistsException(String message) {
        super(message);
    }
    
    public OrganizationEmailAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
