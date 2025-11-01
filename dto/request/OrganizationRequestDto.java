package com.aigreentick.services.organization.dto.request;

import com.aigreentick.services.organization.model.OrganizationEnums;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for creating and updating organization requests.
 * Contains validation annotations for input validation.
 * Now uses embedded DTOs for better organization.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationRequestDto {

    @NotBlank(message = "Organization name is required")
    @Size(min = 2, max = 255, message = "Organization name must be between 2 and 255 characters")
    private String name;

    @Size(max = 255, message = "Display name must not exceed 255 characters")
    private String displayName;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    @Pattern(regexp = "^(https?://)?([\\da-z\\.-]+)\\.([a-z\\.]{2,6})([/\\w \\.-]*)*/?$", 
             message = "Invalid logo URL format")
    private String logoUrl;

    @Pattern(regexp = "^(https?://)?([\\da-z\\.-]+)\\.([a-z\\.]{2,6})([/\\w \\.-]*)*/?$", 
             message = "Invalid banner URL format")
    private String bannerUrl;

    @Size(max = 100, message = "Industry must not exceed 100 characters")
    private String industry;

    private OrganizationEnums.CompanySize companySize;

    private OrganizationEnums.OrganizationType organizationType;

    @Size(max = 50, message = "Tax ID must not exceed 50 characters")
    private String taxId;

    @Size(max = 50, message = "Registration number must not exceed 50 characters")
    private String registrationNumber;

    @Size(max = 255, message = "Legal name must not exceed 255 characters")
    private String legalName;

    private Boolean isActive = true;

    private Boolean isVerified = false;

    @Size(max = 1000, message = "Notes must not exceed 1000 characters")
    private String notes;

    // Embedded DTOs
    @Valid
    private OrganizationAddressRequestDto address;

    @Valid
    private OrganizationContactRequestDto contact;

    @Valid
    private OrganizationSubscriptionRequestDto subscription;

    @Valid
    private OrganizationSettingsRequestDto settings;
}