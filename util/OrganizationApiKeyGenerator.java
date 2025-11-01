package com.aigreentick.services.organization.util;

import com.aigreentick.services.organization.constants.OrganizationConstants;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Utility class for generating organization API keys.
 * Centralizes API key generation logic.
 */
@Component
public class OrganizationApiKeyGenerator {

    /**
     * Generate a unique API key for the organization.
     */
    public String generateApiKey() {
        return OrganizationConstants.API_KEY_PREFIX + UUID.randomUUID().toString().replace("-", "");
    }
}
