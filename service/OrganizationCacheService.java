package com.aigreentick.services.organization.service;

import com.aigreentick.services.organization.model.Organization;
import com.aigreentick.services.organization.model.OrganizationEnums;
import com.aigreentick.services.organization.repository.OrganizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service for caching organization data to reduce database hits.
 * Implements caching strategies for frequently accessed organization data.
 */
@Service
public class OrganizationCacheService {

    @Autowired
    private OrganizationRepository organizationRepository;

    private static final String CACHE_NAME = "organizations";
    private static final String STATS_CACHE = "orgStats";
    private static final String BATCH_CACHE = "orgBatch";

    /**
     * Get organization by ID with caching.
     */
    @Cacheable(value = CACHE_NAME, key = "#id")
    public Optional<Organization> findById(Long id) {
        return organizationRepository.findById(id);
    }

    /**
     * Get organization by name with caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'name:' + #name")
    public Optional<Organization> findByName(String name) {
        return organizationRepository.findByNameIgnoreCase(name);
    }

    /**
     * Get organization by email with caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'email:' + #email")
    public Optional<Organization> findByEmail(String email) {
        return organizationRepository.findByEmailIgnoreCase(email);
    }

    /**
     * Check if organization exists by name with caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'exists_name:' + #name")
    public boolean existsByName(String name) {
        return organizationRepository.existsByNameIgnoreCase(name);
    }

    /**
     * Check if organization exists by email with caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'exists_email:' + #email")
    public boolean existsByEmail(String email) {
        return organizationRepository.existsByEmailIgnoreCase(email);
    }

    /**
     * Get organizations by country with caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'country:' + #countryId + ':' + #pageable")
    public List<Organization> findByCountryId(Long countryId) {
        return organizationRepository.findByCountryId(countryId);
    }

    /**
     * Get organizations by industry with caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'industry:' + #industry")
    public List<Organization> findByIndustry(String industry) {
        return organizationRepository.findByIndustry(industry);
    }

    /**
     * Get organizations by company size with caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'companySize:' + #companySize")
    public List<Organization> findByCompanySize(OrganizationEnums.CompanySize companySize) {
        return organizationRepository.findByCompanySize(companySize);
    }

    /**
     * Get organizations by subscription status with caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'subscriptionStatus:' + #status")
    public List<Organization> findBySubscriptionStatus(OrganizationEnums.SubscriptionStatus status) {
        return organizationRepository.findBySubscriptionStatus(status);
    }


    /**
     * Count organizations by subscription status with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'count_subscription:' + #status")
    public long countBySubscriptionStatus(OrganizationEnums.SubscriptionStatus status) {
        return organizationRepository.countBySubscriptionStatus(status);
    }

    /**
     * Count organizations by company size with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'count_companySize:' + #companySize")
    public long countByCompanySize(OrganizationEnums.CompanySize companySize) {
        return organizationRepository.countByCompanySize(companySize);
    }

    /**
     * Count organizations by industry with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'count_industry:' + #industry")
    public long countByIndustry(String industry) {
        return organizationRepository.countByIndustry(industry);
    }

    /**
     * Count active organizations with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'count_active'")
    public long countActiveOrganizations() {
        return organizationRepository.countByIsActiveTrue();
    }

    /**
     * Count verified organizations with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'count_verified'")
    public long countVerifiedOrganizations() {
        return organizationRepository.countByIsVerifiedTrue();
    }

    /**
     * Count total organizations with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'count_total'")
    public long countTotalOrganizations() {
        return organizationRepository.count();
    }

    /**
     * Evict organization from cache after update.
     */
    @CacheEvict(value = CACHE_NAME, key = "#organization.id")
    public void evictOrganization(Organization organization) {
        // Cache eviction is handled by annotation
    }

    /**
     * Evict organization from cache by ID.
     */
    @CacheEvict(value = CACHE_NAME, key = "#id")
    public void evictOrganizationById(Long id) {
        // Cache eviction is handled by annotation
    }

    /**
     * Evict all organization caches.
     */
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void evictAllOrganizations() {
        // Cache eviction is handled by annotation
    }

    /**
     * Evict all statistics caches.
     */
    @CacheEvict(value = STATS_CACHE, allEntries = true)
    public void evictAllStats() {
        // Cache eviction is handled by annotation
    }

    /**
     * Evict all caches.
     */
    @CacheEvict(value = {CACHE_NAME, STATS_CACHE, BATCH_CACHE}, allEntries = true)
    public void evictAllCaches() {
        // Cache eviction is handled by annotation
    }

    /**
     * Get multiple organizations by IDs with batch caching.
     */
    @Cacheable(value = BATCH_CACHE, key = "'batch_ids:' + #ids.hashCode()")
    public List<Organization> findByIds(List<Long> ids) {
        return organizationRepository.findAllById(ids);
    }

    /**
     * Get organizations by multiple criteria with batch caching.
     */
    @Cacheable(value = BATCH_CACHE, key = "'criteria:' + #criteria.hashCode()")
    public List<Organization> findByCriteria(OrganizationCriteria criteria) {
        if (criteria.countryIds != null && !criteria.countryIds.isEmpty()) {
            return organizationRepository.findByCountryIdIn(criteria.countryIds);
        } else if (criteria.industries != null && !criteria.industries.isEmpty()) {
            return organizationRepository.findByIndustryIn(criteria.industries);
        } else if (criteria.companySizes != null && !criteria.companySizes.isEmpty()) {
            return organizationRepository.findByCompanySizeIn(criteria.companySizes);
        } else if (criteria.subscriptionStatuses != null && !criteria.subscriptionStatuses.isEmpty()) {
            return organizationRepository.findBySubscriptionStatusIn(criteria.subscriptionStatuses);
        } else {
            return organizationRepository.findAll();
        }
    }

    /**
     * Get organizations with trial ending soon with optimized caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'trialEndingSoon:' + #days", unless = "#result.isEmpty()")
    public List<Organization> findOrganizationsWithTrialEndingSoon(int days) {
        LocalDateTime endDate = LocalDateTime.now().plusDays(days);
        return organizationRepository.findOrganizationsWithTrialEndingSoon(endDate);
    }

    /**
     * Get organizations with expired subscriptions with optimized caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'expiredSubscriptions'", unless = "#result.isEmpty()")
    public List<Organization> findOrganizationsWithExpiredSubscriptions() {
        LocalDateTime currentDate = LocalDateTime.now();
        return organizationRepository.findOrganizationsWithExpiredSubscriptions(currentDate);
    }

    /**
     * Get organizations with incomplete onboarding with optimized caching.
     */
    @Cacheable(value = CACHE_NAME, key = "'incompleteOnboarding'", unless = "#result.isEmpty()")
    public List<Organization> findOrganizationsWithIncompleteOnboarding() {
        return organizationRepository.findOrganizationsWithIncompleteOnboarding();
    }

    /**
     * Batch count operations to reduce database hits.
     */
    @Cacheable(value = STATS_CACHE, key = "'batch_counts'")
    public BatchCounts getBatchCounts() {
        BatchCounts counts = new BatchCounts();
        counts.totalOrganizations = organizationRepository.count();
        counts.activeOrganizations = organizationRepository.countByIsActiveTrue();
        counts.verifiedOrganizations = organizationRepository.countByIsVerifiedTrue();
        counts.trialOrganizations = organizationRepository.countBySubscriptionStatus(OrganizationEnums.SubscriptionStatus.TRIAL);
        counts.expiredSubscriptions = findOrganizationsWithExpiredSubscriptions().size();
        counts.incompleteOnboarding = findOrganizationsWithIncompleteOnboarding().size();
        return counts;
    }

    /**
     * Inner class for organization criteria.
     */
    public static class OrganizationCriteria {
        public List<Long> countryIds;
        public List<String> industries;
        public List<OrganizationEnums.CompanySize> companySizes;
        public List<OrganizationEnums.SubscriptionStatus> subscriptionStatuses;
        public Boolean isActive;
        public Boolean isVerified;

        public OrganizationCriteria() {}

        public OrganizationCriteria countryIds(List<Long> countryIds) {
            this.countryIds = countryIds;
            return this;
        }

        public OrganizationCriteria industries(List<String> industries) {
            this.industries = industries;
            return this;
        }

        public OrganizationCriteria companySizes(List<OrganizationEnums.CompanySize> companySizes) {
            this.companySizes = companySizes;
            return this;
        }

        public OrganizationCriteria subscriptionStatuses(List<OrganizationEnums.SubscriptionStatus> subscriptionStatuses) {
            this.subscriptionStatuses = subscriptionStatuses;
            return this;
        }

        public OrganizationCriteria isActive(Boolean isActive) {
            this.isActive = isActive;
            return this;
        }

        public OrganizationCriteria isVerified(Boolean isVerified) {
            this.isVerified = isVerified;
            return this;
        }

        @Override
        public int hashCode() {
            int result = 17;
            result = 31 * result + (countryIds != null ? countryIds.hashCode() : 0);
            result = 31 * result + (industries != null ? industries.hashCode() : 0);
            result = 31 * result + (companySizes != null ? companySizes.hashCode() : 0);
            result = 31 * result + (subscriptionStatuses != null ? subscriptionStatuses.hashCode() : 0);
            result = 31 * result + (isActive != null ? isActive.hashCode() : 0);
            result = 31 * result + (isVerified != null ? isVerified.hashCode() : 0);
            return result;
        }
    }

    /**
     * Inner class for batch counts.
     */
    public static class BatchCounts {
        public long totalOrganizations;
        public long activeOrganizations;
        public long verifiedOrganizations;
        public long trialOrganizations;
        public long expiredSubscriptions;
        public long incompleteOnboarding;
    }
}
