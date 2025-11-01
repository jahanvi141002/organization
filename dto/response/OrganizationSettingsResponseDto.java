package com.aigreentick.services.organization.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for organization settings information in responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationSettingsResponseDto {

    private String settings;
    private String features;
    private String timezone;
    private String currency;
    private String language;
    private Boolean onboardingCompleted;
    private Integer onboardingStep;
}
