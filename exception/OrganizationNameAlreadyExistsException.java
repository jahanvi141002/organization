package com.aigreentick.services.organization.exception;

/**
 * Exception thrown when trying to create an organization with a name that already exists.
 */
public class OrganizationNameAlreadyExistsException extends RuntimeException {
    
    public OrganizationNameAlreadyExistsException(String message) {
        super(message);
    }
    
    public OrganizationNameAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
