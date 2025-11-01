package com.aigreentick.services.organization.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Embedded entity for organization subscription information.
 * Contains subscription-related fields and limits.
 */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationSubscription {

    @Column(name = "subscription_plan")
    private String subscriptionPlan;

    @Column(name = "subscription_status")
    @Enumerated(EnumType.STRING)
    private OrganizationEnums.SubscriptionStatus subscriptionStatus = OrganizationEnums.SubscriptionStatus.TRIAL;

    @Column(name = "subscription_start_date")
    private LocalDateTime subscriptionStartDate;

    @Column(name = "subscription_end_date")
    private LocalDateTime subscriptionEndDate;

    @Column(name = "subscription_max_users")
    private Integer maxUsers = 10;

    @Column(name = "subscription_max_projects")
    private Integer maxProjects = 5;

    @Column(name = "subscription_current_users")
    private Integer currentUsers = 0;

    @Column(name = "subscription_current_projects")
    private Integer currentProjects = 0;

    @Column(name = "subscription_trial_ends_at")
    private LocalDateTime trialEndsAt;

    @Column(name = "subscription_last_activity")
    private LocalDateTime lastActivity;
}
