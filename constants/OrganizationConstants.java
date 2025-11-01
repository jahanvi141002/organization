package com.aigreentick.services.organization.constants;

/**
 * Constants for Organization module.
 * Contains all constant values used throughout the organization management system.
 */
public class OrganizationConstants {

    // Default values
    public static final String DEFAULT_TIMEZONE = "UTC";
    public static final String DEFAULT_CURRENCY = "USD";
    public static final String DEFAULT_LANGUAGE = "en";
    public static final Integer DEFAULT_MAX_USERS = 10;
    public static final Integer DEFAULT_MAX_PROJECTS = 5;
    public static final Integer DEFAULT_TRIAL_DAYS = 30;
    public static final Integer DEFAULT_ONBOARDING_STEP = 0;

    // Validation constraints
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 255;
    public static final int MAX_DESCRIPTION_LENGTH = 1000;
    public static final int MAX_EMAIL_LENGTH = 255;
    public static final int MAX_PHONE_LENGTH = 20;
    public static final int MAX_ADDRESS_LENGTH = 500;
    public static final int MAX_CITY_LENGTH = 100;
    public static final int MAX_STATE_LENGTH = 100;
    public static final int MAX_POSTAL_CODE_LENGTH = 10;
    public static final int MAX_INDUSTRY_LENGTH = 100;
    public static final int MAX_TAX_ID_LENGTH = 50;
    public static final int MAX_REGISTRATION_NUMBER_LENGTH = 50;
    public static final int MAX_LEGAL_NAME_LENGTH = 255;
    public static final int MAX_SETTINGS_LENGTH = 2000;
    public static final int MAX_NOTES_LENGTH = 1000;
    public static final int MAX_CONTACT_PERSON_NAME_LENGTH = 100;
    public static final int MAX_CONTACT_PERSON_EMAIL_LENGTH = 255;
    public static final int MAX_CONTACT_PERSON_PHONE_LENGTH = 20;
    public static final int MAX_BILLING_ADDRESS_LENGTH = 500;
    public static final int MAX_SHIPPING_ADDRESS_LENGTH = 500;
    public static final int MAX_TIMEZONE_LENGTH = 50;
    public static final int MAX_CURRENCY_LENGTH = 3;
    public static final int MAX_LANGUAGE_LENGTH = 5;
    public static final int MAX_FEATURES_LENGTH = 2000;
    public static final int MAX_WEBHOOK_URL_LENGTH = 500;

    // Limits
    public static final int MIN_MAX_USERS = 1;
    public static final int MAX_MAX_USERS = 10000;
    public static final int MIN_MAX_PROJECTS = 1;
    public static final int MAX_MAX_PROJECTS = 1000;
    public static final int MIN_ONBOARDING_STEP = 0;
    public static final int MAX_ONBOARDING_STEP = 10;

    // Regex patterns
    public static final String PHONE_REGEX = "^[+]?[0-9\\s\\-()]{10,20}$";
    public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$";
    public static final String URL_REGEX = "^(https?://)?([\\da-z\\.-]+)\\.([a-z\\.]{2,6})([/\\w \\.-]*)*/?$";
    public static final String POSTAL_CODE_REGEX = "^[0-9\\-]{5,10}$";

    // API endpoints
    public static final String ORGANIZATION_BASE_URL = "/api/organizations";
    public static final String CREATE_ORGANIZATION_URL = "";
    public static final String GET_ORGANIZATION_URL = "/{id}";
    public static final String UPDATE_ORGANIZATION_URL = "/{id}";
    public static final String DELETE_ORGANIZATION_URL = "/{id}";
    public static final String GET_ALL_ORGANIZATIONS_URL = "";
    public static final String SEARCH_ORGANIZATIONS_URL = "/search";
    public static final String ACTIVATE_ORGANIZATION_URL = "/{id}/activate";
    public static final String DEACTIVATE_ORGANIZATION_URL = "/{id}/deactivate";
    public static final String VERIFY_ORGANIZATION_URL = "/{id}/verify";
    public static final String UNVERIFY_ORGANIZATION_URL = "/{id}/unverify";
    public static final String UPDATE_SUBSCRIPTION_URL = "/{id}/subscription";
    public static final String GET_ORGANIZATION_STATS_URL = "/stats";
    public static final String GET_ORGANIZATIONS_BY_COUNTRY_URL = "/country/{countryId}";
    public static final String GET_ORGANIZATIONS_BY_INDUSTRY_URL = "/industry/{industry}";
    public static final String GET_ORGANIZATIONS_BY_SIZE_URL = "/size/{size}";
    public static final String GET_ORGANIZATIONS_BY_TYPE_URL = "/type/{type}";
    public static final String GET_ORGANIZATIONS_BY_STATUS_URL = "/status/{status}";
    public static final String GET_TRIAL_ENDING_SOON_URL = "/trial-ending-soon";
    public static final String GET_EXPIRED_SUBSCRIPTIONS_URL = "/expired-subscriptions";
    public static final String GET_INCOMPLETE_ONBOARDING_URL = "/incomplete-onboarding";

    // Error messages
    public static final String ORGANIZATION_NOT_FOUND = "Organization not found with ID: ";
    public static final String ORGANIZATION_NAME_ALREADY_EXISTS = "Organization with name already exists: ";
    public static final String ORGANIZATION_EMAIL_ALREADY_EXISTS = "Organization with email already exists: ";
    public static final String ORGANIZATION_ALREADY_ACTIVE = "Organization is already active";
    public static final String ORGANIZATION_ALREADY_INACTIVE = "Organization is already inactive";
    public static final String ORGANIZATION_ALREADY_VERIFIED = "Organization is already verified";
    public static final String ORGANIZATION_ALREADY_UNVERIFIED = "Organization is already unverified";
    public static final String INVALID_SUBSCRIPTION_STATUS = "Invalid subscription status";
    public static final String INVALID_COMPANY_SIZE = "Invalid company size";
    public static final String INVALID_ORGANIZATION_TYPE = "Invalid organization type";
    public static final String CANNOT_DELETE_ACTIVE_ORGANIZATION = "Cannot delete active organization";
    public static final String CANNOT_DELETE_ORGANIZATION_WITH_USERS = "Cannot delete organization with associated users";
    public static final String CANNOT_DELETE_ORGANIZATION_WITH_PROJECTS = "Cannot delete organization with associated projects";
    public static final String INVALID_TRIAL_END_DATE = "Trial end date must be in the future";
    public static final String INVALID_SUBSCRIPTION_END_DATE = "Subscription end date must be after start date";
    public static final String MAX_USERS_EXCEEDED = "Maximum users limit exceeded";
    public static final String MAX_PROJECTS_EXCEEDED = "Maximum projects limit exceeded";

    // Success messages
    public static final String ORGANIZATION_CREATED_SUCCESSFULLY = "Organization created successfully";
    public static final String ORGANIZATION_UPDATED_SUCCESSFULLY = "Organization updated successfully";
    public static final String ORGANIZATION_DELETED_SUCCESSFULLY = "Organization deleted successfully";
    public static final String ORGANIZATION_ACTIVATED_SUCCESSFULLY = "Organization activated successfully";
    public static final String ORGANIZATION_DEACTIVATED_SUCCESSFULLY = "Organization deactivated successfully";
    public static final String ORGANIZATION_VERIFIED_SUCCESSFULLY = "Organization verified successfully";
    public static final String ORGANIZATION_UNVERIFIED_SUCCESSFULLY = "Organization unverified successfully";
    public static final String SUBSCRIPTION_UPDATED_SUCCESSFULLY = "Subscription updated successfully";

    // Cache keys
    public static final String ORGANIZATION_CACHE_PREFIX = "organization:";
    public static final String ORGANIZATION_STATS_CACHE_KEY = "organization:stats";
    public static final String ORGANIZATION_COUNT_CACHE_KEY = "organization:count";

    // Pagination
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 100;
    public static final String DEFAULT_SORT_BY = "createdAt";
    public static final String DEFAULT_SORT_DIRECTION = "DESC";

    // File upload
    public static final String LOGO_UPLOAD_PATH = "uploads/organizations/logos/";
    public static final String BANNER_UPLOAD_PATH = "uploads/organizations/banners/";
    public static final long MAX_LOGO_SIZE = 5 * 1024 * 1024; // 5MB
    public static final long MAX_BANNER_SIZE = 10 * 1024 * 1024; // 10MB
    public static final String[] ALLOWED_LOGO_EXTENSIONS = {"jpg", "jpeg", "png", "gif"};
    public static final String[] ALLOWED_BANNER_EXTENSIONS = {"jpg", "jpeg", "png", "gif"};

    // Organization settings
    public static final String ORGANIZATION_CREATED_NOTIFICATION = "organization_created";
    public static final String ORGANIZATION_ACTIVATED_NOTIFICATION = "organization_activated";
    public static final String ORGANIZATION_DEACTIVATED_NOTIFICATION = "organization_deactivated";
    public static final String ORGANIZATION_VERIFIED_NOTIFICATION = "organization_verified";
    public static final String TRIAL_ENDING_NOTIFICATION = "trial_ending";
    public static final String SUBSCRIPTION_EXPIRED_NOTIFICATION = "subscription_expired";

    // Audit log actions
    public static final String CREATE_ACTION = "CREATE";
    public static final String UPDATE_ACTION = "UPDATE";
    public static final String DELETE_ACTION = "DELETE";
    public static final String ACTIVATE_ACTION = "ACTIVATE";
    public static final String DEACTIVATE_ACTION = "DEACTIVATE";
    public static final String VERIFY_ACTION = "VERIFY";
    public static final String UNVERIFY_ACTION = "UNVERIFY";
    public static final String SUBSCRIPTION_UPDATE_ACTION = "SUBSCRIPTION_UPDATE";
    
    // Additional constants from util package
    public static final int CACHE_TTL_SECONDS = 300; // 5 minutes
    public static final int STATS_CACHE_TTL_SECONDS = 600; // 10 minutes
    public static final String API_KEY_PREFIX = "org_";
    public static final int MAX_ONBOARDING_STEPS = 5;
    public static final int MAX_BATCH_SIZE = 100;
    public static final int MIN_SEARCH_TERM_LENGTH = 2;
    public static final int MAX_SEARCH_TERM_LENGTH = 100;
}
