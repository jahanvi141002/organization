package com.aigreentick.services.organization.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for organization statistics.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationStatsDto {
    private long totalOrganizations;
    private long activeOrganizations;
    private long verifiedOrganizations;
    private long trialOrganizations;
    private long expiredSubscriptions;
    private long incompleteOnboarding;
    private long organizationsBySize;
    private long organizationsByIndustry;
}
