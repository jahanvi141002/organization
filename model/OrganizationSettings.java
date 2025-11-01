package com.aigreentick.services.organization.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Embedded entity for organization settings and configuration.
 * Contains settings, features, and configuration information.
 */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationSettings {

    @Column(name = "settings", columnDefinition = "JSON")
    private String settings;

    @Column(name = "features", columnDefinition = "JSON")
    private String features;

    @Column(name = "settings_timezone")
    private String timezone = "UTC";

    @Column(name = "settings_currency")
    private String currency = "USD";

    @Column(name = "settings_language")
    private String language = "en";

    @Column(name = "settings_onboarding_completed")
    private Boolean onboardingCompleted = false;

    @Column(name = "settings_onboarding_step")
    private Integer onboardingStep = 0;
}
