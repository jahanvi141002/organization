package com.aigreentick.services.organization.enums;

/**
 * Enum for organization status values.
 * Provides standardized status values for organization management.
 */
public enum OrganizationStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    SUSPENDED("Suspended"),
    PENDING("Pending"),
    REJECTED("Rejected");

    private final String displayName;

    OrganizationStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
