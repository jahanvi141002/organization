package com.aigreentick.services.organization.dto.request;

import com.aigreentick.services.organization.model.OrganizationEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for organization search requests.
 * Contains search criteria for filtering organizations.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationSearchRequestDto {

    private String name;
    private String email;
    private String industry;
    private Long countryId;
    private OrganizationEnums.CompanySize companySize;
    private OrganizationEnums.OrganizationType organizationType;
    private OrganizationEnums.SubscriptionStatus subscriptionStatus;
    private Boolean isActive;
    private Boolean isVerified;
    private Boolean onboardingCompleted;
    private Integer page = 0;
    private Integer size = 10;
    private String sortBy = "createdAt";
    private String sortDirection = "DESC";
}
