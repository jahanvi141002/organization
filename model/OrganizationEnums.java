package com.aigreentick.services.organization.model;

/**
 * Enums for organization-related entities.
 * Contains all enums used across organization models.
 */
public class OrganizationEnums {

    public enum CompanySize {
        STARTUP(1, 10),
        SMALL(11, 50),
        MEDIUM(51, 200),
        LARGE(201, 1000),
        ENTERPRISE(1001, Integer.MAX_VALUE);

        private final int minEmployees;
        private final int maxEmployees;

        CompanySize(int minEmployees, int maxEmployees) {
            this.minEmployees = minEmployees;
            this.maxEmployees = maxEmployees;
        }

        public int getMinEmployees() {
            return minEmployees;
        }

        public int getMaxEmployees() {
            return maxEmployees;
        }
    }

    public enum OrganizationType {
        CORPORATION,
        LLC,
        PARTNERSHIP,
        SOLE_PROPRIETORSHIP,
        NON_PROFIT,
        GOVERNMENT,
        EDUCATIONAL,
        OTHER
    }

    public enum SubscriptionStatus {
        TRIAL,
        ACTIVE,
        SUSPENDED,
        CANCELLED,
        EXPIRED
    }
}
