package com.aigreentick.services.organization.dto.response;

import com.aigreentick.services.organization.model.OrganizationEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * DTO for organization subscription information in responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationSubscriptionResponseDto {

    private String subscriptionPlan;
    private OrganizationEnums.SubscriptionStatus subscriptionStatus;
    private LocalDateTime subscriptionStartDate;
    private LocalDateTime subscriptionEndDate;
    private Integer maxUsers;
    private Integer maxProjects;
    private Integer currentUsers;
    private Integer currentProjects;
    private LocalDateTime trialEndsAt;
    private LocalDateTime lastActivity;
}
