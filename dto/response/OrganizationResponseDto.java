package com.aigreentick.services.organization.dto.response;

import com.aigreentick.services.organization.model.OrganizationEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * DTO for organization response data.
 * Contains all organization information that can be returned to clients.
 * Now uses embedded DTOs for better organization.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationResponseDto {

    private Long id;
    private String name;
    private String displayName;
    private String description;
    private String logoUrl;
    private String bannerUrl;
    private String industry;
    private OrganizationEnums.CompanySize companySize;
    private OrganizationEnums.OrganizationType organizationType;
    private String taxId;
    private String registrationNumber;
    private String legalName;
    private Boolean isActive;
    private Boolean isVerified;
    private LocalDateTime verificationDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBySuperAdmin;
    private Long updatedBySuperAdmin;
    private String notes;

    // Embedded DTOs
    private OrganizationAddressResponseDto address;
    private OrganizationContactResponseDto contact;
    private OrganizationSubscriptionResponseDto subscription;
    private OrganizationSettingsResponseDto settings;
}