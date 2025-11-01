package com.aigreentick.services.organization.exception;

import com.aigreentick.services.common.dto.ErrorResponse;
import com.aigreentick.services.common.dto.ResponseMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/**
 * Global exception handler for Organization module.
 * Handles all organization-related exceptions and returns appropriate HTTP responses.
 */
@RestControllerAdvice
public class OrganizationGlobalExceptionHandler {

    @ExceptionHandler(OrganizationNotFoundException.class)
    public ResponseEntity<ResponseMessage<ErrorResponse>> handleOrganizationNotFoundException(OrganizationNotFoundException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            "error",
            ex.getMessage(),
            "/api/organizations",
            LocalDateTime.now(),
            null
        );
        ResponseMessage<ErrorResponse> response = new ResponseMessage<ErrorResponse>(
            "error",
            "Organization not found",
            errorResponse
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(OrganizationNameAlreadyExistsException.class)
    public ResponseEntity<ResponseMessage<ErrorResponse>> handleOrganizationNameAlreadyExistsException(OrganizationNameAlreadyExistsException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            "error",
            ex.getMessage(),
            "/api/organizations",
            LocalDateTime.now(),
            null
        );
        ResponseMessage<ErrorResponse> response = new ResponseMessage<ErrorResponse>(
            "error",
            "Organization name already exists",
            errorResponse
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(OrganizationEmailAlreadyExistsException.class)
    public ResponseEntity<ResponseMessage<ErrorResponse>> handleOrganizationEmailAlreadyExistsException(OrganizationEmailAlreadyExistsException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            "error",
            ex.getMessage(),
            "/api/organizations",
            LocalDateTime.now(),
            null
        );
        ResponseMessage<ErrorResponse> response = new ResponseMessage<ErrorResponse>(
            "error",
            "Organization email already exists",
            errorResponse
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(OrganizationValidationException.class)
    public ResponseEntity<ResponseMessage<ErrorResponse>> handleOrganizationValidationException(OrganizationValidationException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            "error",
            ex.getMessage(),
            "/api/organizations",
            LocalDateTime.now(),
            null
        );
        ResponseMessage<ErrorResponse> response = new ResponseMessage<ErrorResponse>(
            "error",
            "Organization validation failed",
            errorResponse
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(OrganizationOperationNotAllowedException.class)
    public ResponseEntity<ResponseMessage<ErrorResponse>> handleOrganizationOperationNotAllowedException(OrganizationOperationNotAllowedException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            "error",
            ex.getMessage(),
            "/api/organizations",
            LocalDateTime.now(),
            null
        );
        ResponseMessage<ErrorResponse> response = new ResponseMessage<ErrorResponse>(
            "error",
            "Organization operation not allowed",
            errorResponse
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ResponseMessage<ErrorResponse>> handleIllegalArgumentException(IllegalArgumentException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            "error",
            ex.getMessage(),
            "/api/organizations",
            LocalDateTime.now(),
            null
        );
        ResponseMessage<ErrorResponse> response = new ResponseMessage<ErrorResponse>(
            "error",
            "Invalid argument provided",
            errorResponse
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseMessage<ErrorResponse>> handleGenericException(Exception ex) {
        ErrorResponse errorResponse = new ErrorResponse(
            "error",
            "An unexpected error occurred while processing the request",
            "/api/organizations",
            LocalDateTime.now(),
            null
        );
        ResponseMessage<ErrorResponse> response = new ResponseMessage<ErrorResponse>(
            "error",
            "Internal server error",
            errorResponse
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
