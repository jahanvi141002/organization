package com.aigreentick.services.organization.service;

import com.aigreentick.services.organization.dto.response.OrganizationStatsDto;
import com.aigreentick.services.organization.model.OrganizationEnums;
import com.aigreentick.services.organization.repository.OrganizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service for organization statistics calculations with caching.
 * Optimizes statistics queries to reduce database hits.
 */
@Service
@Transactional(readOnly = true)
public class OrganizationStatsService {

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private OrganizationCacheService cacheService;

    private static final String STATS_CACHE = "orgStats";

    /**
     * Get comprehensive organization statistics with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'comprehensive_stats'")
    public OrganizationStatsDto getComprehensiveStats() {
        // Use batch counts to minimize database hits
        OrganizationCacheService.BatchCounts counts = cacheService.getBatchCounts();

        OrganizationStatsDto stats = new OrganizationStatsDto();
        stats.setTotalOrganizations(counts.totalOrganizations);
        stats.setActiveOrganizations(counts.activeOrganizations);
        stats.setVerifiedOrganizations(counts.verifiedOrganizations);
        stats.setTrialOrganizations(counts.trialOrganizations);
        stats.setExpiredSubscriptions(counts.expiredSubscriptions);
        stats.setIncompleteOnboarding(counts.incompleteOnboarding);

        return stats;
    }

    /**
     * Get statistics by company size with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'stats_by_company_size'")
    public Map<OrganizationEnums.CompanySize, Long> getStatsByCompanySize() {
        Map<OrganizationEnums.CompanySize, Long> stats = new HashMap<>();
        
        for (OrganizationEnums.CompanySize size : OrganizationEnums.CompanySize.values()) {
            stats.put(size, cacheService.countByCompanySize(size));
        }
        
        return stats;
    }

    /**
     * Get statistics by industry with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'stats_by_industry'")
    public Map<String, Long> getStatsByIndustry() {
        // Get all unique industries first
        List<String> industries = organizationRepository.findDistinctIndustries();
        Map<String, Long> stats = new HashMap<>();
        
        for (String industry : industries) {
            stats.put(industry, cacheService.countByIndustry(industry));
        }
        
        return stats;
    }

    /**
     * Get statistics by subscription status with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'stats_by_subscription'")
    public Map<OrganizationEnums.SubscriptionStatus, Long> getStatsBySubscriptionStatus() {
        Map<OrganizationEnums.SubscriptionStatus, Long> stats = new HashMap<>();
        
        for (OrganizationEnums.SubscriptionStatus status : OrganizationEnums.SubscriptionStatus.values()) {
            stats.put(status, cacheService.countBySubscriptionStatus(status));
        }
        
        return stats;
    }

    /**
     * Get statistics by organization type with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'stats_by_organization_type'")
    public Map<OrganizationEnums.OrganizationType, Long> getStatsByOrganizationType() {
        Map<OrganizationEnums.OrganizationType, Long> stats = new HashMap<>();
        
        for (OrganizationEnums.OrganizationType type : OrganizationEnums.OrganizationType.values()) {
            stats.put(type, organizationRepository.countByOrganizationType(type));
        }
        
        return stats;
    }

    /**
     * Get statistics by country with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'stats_by_country'")
    public Map<Long, Long> getStatsByCountry() {
        return organizationRepository.findOrganizationCountsByCountry();
    }

    /**
     * Get growth statistics for a date range.
     */
    @Cacheable(value = STATS_CACHE, key = "'growth_stats:' + #startDate + ':' + #endDate")
    public Map<String, Long> getGrowthStats(LocalDateTime startDate, LocalDateTime endDate) {
        Map<String, Long> stats = new HashMap<>();
        
        long createdInPeriod = organizationRepository.countByCreatedAtBetween(startDate, endDate);
        long activeInPeriod = organizationRepository.countByIsActiveTrueAndCreatedAtBetween(startDate, endDate);
        long verifiedInPeriod = organizationRepository.countByIsVerifiedTrueAndCreatedAtBetween(startDate, endDate);
        
        stats.put("createdInPeriod", createdInPeriod);
        stats.put("activeInPeriod", activeInPeriod);
        stats.put("verifiedInPeriod", verifiedInPeriod);
        
        return stats;
    }

    /**
     * Get trial statistics with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'trial_stats'")
    public Map<String, Long> getTrialStats() {
        Map<String, Long> stats = new HashMap<>();
        
        long totalTrials = cacheService.countBySubscriptionStatus(OrganizationEnums.SubscriptionStatus.TRIAL);
        long trialsEndingSoon = cacheService.findOrganizationsWithTrialEndingSoon(7).size();
        long expiredTrials = cacheService.findOrganizationsWithExpiredSubscriptions().size();
        
        stats.put("totalTrials", totalTrials);
        stats.put("trialsEndingSoon", trialsEndingSoon);
        stats.put("expiredTrials", expiredTrials);
        
        return stats;
    }

    /**
     * Get onboarding statistics with caching.
     */
    @Cacheable(value = STATS_CACHE, key = "'onboarding_stats'")
    public Map<String, Long> getOnboardingStats() {
        Map<String, Long> stats = new HashMap<>();
        
        long totalOrganizations = cacheService.countTotalOrganizations();
        long completedOnboarding = organizationRepository.countByOnboardingCompleted(true);
        long incompleteOnboarding = cacheService.findOrganizationsWithIncompleteOnboarding().size();
        
        stats.put("totalOrganizations", totalOrganizations);
        stats.put("completedOnboarding", completedOnboarding);
        stats.put("incompleteOnboarding", incompleteOnboarding);
        
        return stats;
    }

    /**
     * Get activity statistics for recent period.
     */
    @Cacheable(value = STATS_CACHE, key = "'activity_stats:' + #days")
    public Map<String, Long> getActivityStats(int days) {
        Map<String, Long> stats = new HashMap<>();
        
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);
        long activeInPeriod = organizationRepository.countByLastActivityAfter(cutoffDate);
        long totalOrganizations = cacheService.countTotalOrganizations();
        
        stats.put("activeInPeriod", activeInPeriod);
        stats.put("totalOrganizations", totalOrganizations);
        stats.put("inactiveInPeriod", totalOrganizations - activeInPeriod);
        
        return stats;
    }


    /**
     * Evict all statistics caches.
     */
    public void evictAllStats() {
        cacheService.evictAllStats();
    }
}
