package com.aigreentick.services.organization.dto.request;

import com.aigreentick.services.organization.model.OrganizationEnums;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * DTO for organization subscription information in requests.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationSubscriptionRequestDto {

    private String subscriptionPlan;

    private OrganizationEnums.SubscriptionStatus subscriptionStatus = OrganizationEnums.SubscriptionStatus.TRIAL;

    private LocalDateTime subscriptionStartDate;

    private LocalDateTime subscriptionEndDate;

    @Min(value = 1, message = "Max users must be at least 1")
    @Max(value = 10000, message = "Max users cannot exceed 10000")
    private Integer maxUsers = 10;

    @Min(value = 1, message = "Max projects must be at least 1")
    @Max(value = 1000, message = "Max projects cannot exceed 1000")
    private Integer maxProjects = 5;

    private LocalDateTime trialEndsAt;
}
