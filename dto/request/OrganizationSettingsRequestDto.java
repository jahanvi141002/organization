package com.aigreentick.services.organization.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for organization settings information in requests.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationSettingsRequestDto {

    @Size(max = 2000, message = "Settings must not exceed 2000 characters")
    private String settings;

    @Size(max = 2000, message = "Features must not exceed 2000 characters")
    private String features;

    @Size(max = 50, message = "Timezone must not exceed 50 characters")
    private String timezone = "UTC";

    @Size(max = 3, message = "Currency must not exceed 3 characters")
    private String currency = "USD";

    @Size(max = 5, message = "Language must not exceed 5 characters")
    private String language = "en";

    private Boolean onboardingCompleted = false;

    @Min(value = 0, message = "Onboarding step must be non-negative")
    @Max(value = 10, message = "Onboarding step cannot exceed 10")
    private Integer onboardingStep = 0;
}
