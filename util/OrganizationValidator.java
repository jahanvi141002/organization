package com.aigreentick.services.organization.util;

import com.aigreentick.services.organization.dto.request.OrganizationRequestDto;
import com.aigreentick.services.organization.dto.request.OrganizationUpdateRequestDto;
import com.aigreentick.services.organization.exception.OrganizationNotFoundException;
import com.aigreentick.services.organization.model.Organization;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * Utility class for organization validation logic.
 * Centralizes validation to reduce code duplication and improve maintainability.
 */
@Component
public class OrganizationValidator {

    /**
     * Validate create request.
     */
    public void validateCreateRequest(OrganizationRequestDto requestDto) {
        if (requestDto == null) {
            throw new IllegalArgumentException("Organization request cannot be null");
        }
        
        if (!StringUtils.hasText(requestDto.getName())) {
            throw new IllegalArgumentException("Organization name is required");
        }
        
        if (requestDto.getContact() == null || !StringUtils.hasText(requestDto.getContact().getEmail())) {
            throw new IllegalArgumentException("Organization email is required");
        }
        
        if (requestDto.getCompanySize() == null) {
            throw new IllegalArgumentException("Company size is required");
        }
        
        if (requestDto.getOrganizationType() == null) {
            throw new IllegalArgumentException("Organization type is required");
        }
        
        validateEmailFormat(requestDto.getContact().getEmail());
    }

    /**
     * Validate update request.
     */
    public void validateUpdateRequest(OrganizationUpdateRequestDto updateDto, Organization organization) {
        if (updateDto == null) {
            throw new IllegalArgumentException("Update request cannot be null");
        }
        
        if (organization == null) {
            throw new OrganizationNotFoundException("Organization not found");
        }
        
        if (updateDto.getContact() != null && updateDto.getContact().getEmail() != null) {
            validateEmailFormat(updateDto.getContact().getEmail());
        }
    }

    /**
     * Validate delete operation.
     */
    public void validateDeleteOperation(Organization organization) {
        if (organization == null) {
            throw new OrganizationNotFoundException("Organization not found");
        }
        
        if (organization.getDeletedAt() != null) {
            throw new IllegalStateException("Organization is already deleted");
        }
    }

    /**
     * Validate activate operation.
     */
    public void validateActivateOperation(Organization organization) {
        if (organization == null) {
            throw new OrganizationNotFoundException("Organization not found");
        }
        
        if (organization.getIsActive()) {
            throw new IllegalStateException("Organization is already active");
        }
    }

    /**
     * Validate deactivate operation.
     */
    public void validateDeactivateOperation(Organization organization) {
        if (organization == null) {
            throw new OrganizationNotFoundException("Organization not found");
        }
        
        if (!organization.getIsActive()) {
            throw new IllegalStateException("Organization is already inactive");
        }
    }

    /**
     * Validate verify operation.
     */
    public void validateVerifyOperation(Organization organization) {
        if (organization == null) {
            throw new OrganizationNotFoundException("Organization not found");
        }
        
        if (organization.getIsVerified()) {
            throw new IllegalStateException("Organization is already verified");
        }
    }

    /**
     * Validate unverify operation.
     */
    public void validateUnverifyOperation(Organization organization) {
        if (organization == null) {
            throw new OrganizationNotFoundException("Organization not found");
        }
        
        if (!organization.getIsVerified()) {
            throw new IllegalStateException("Organization is not verified");
        }
    }

    /**
     * Validate email format.
     */
    private void validateEmailFormat(String email) {
        if (!StringUtils.hasText(email)) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

}
