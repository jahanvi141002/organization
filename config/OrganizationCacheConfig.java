package com.aigreentick.services.organization.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for organization caching.
 * Enables caching for the organization module to improve performance.
 */
@Configuration
@EnableCaching
public class OrganizationCacheConfig {

    /**
     * Configure cache manager for organization caches.
     */
    @Bean
    public CacheManager cacheManager() {
        ConcurrentMapCacheManager cacheManager = new ConcurrentMapCacheManager();
        cacheManager.setCacheNames(java.util.Arrays.asList("organizations", "orgStats", "orgBatch"));
        return cacheManager;
    }
}
