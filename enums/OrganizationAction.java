package com.aigreentick.services.organization.enums;

/**
 * Enum for organization action types.
 * Used for audit logging and tracking organization-related actions.
 */
public enum OrganizationAction {
    CREATED("Organization created"),
    UPDATED("Organization updated"),
    DELETED("Organization deleted"),
    ACTIVATED("Organization activated"),
    DEACTIVATED("Organization deactivated"),
    VERIFIED("Organization verified"),
    UNVERIFIED("Organization unverified"),
    SUBSCRIPTION_UPDATED("Subscription updated"),
    TRIAL_EXTENDED("Trial extended"),
    SUBSCRIPTION_RENEWED("Subscription renewed"),
    SUBSCRIPTION_CANCELLED("Subscription cancelled"),
    ONBOARDING_STARTED("Onboarding started"),
    ONBOARDING_COMPLETED("Onboarding completed"),
    SETTINGS_UPDATED("Settings updated"),
    CONTACT_UPDATED("Contact information updated"),
    LOGO_UPDATED("Logo updated"),
    BANNER_UPDATED("Banner updated");

    private final String description;

    OrganizationAction(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
