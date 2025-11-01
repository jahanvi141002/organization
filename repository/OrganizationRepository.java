package com.aigreentick.services.organization.repository;

import com.aigreentick.services.organization.model.Organization;
import com.aigreentick.services.organization.model.OrganizationEnums;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Repository interface for Organization entity operations.
 * Provides methods for CRUD operations and custom queries for organization management.
 */
@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    /**
     * Find organization by name (case-insensitive).
     */
    Optional<Organization> findByNameIgnoreCase(String name);

    /**
     * Find organization by email (case-insensitive).
     */
    Optional<Organization> findByEmailIgnoreCase(String email);

    /**
     * Check if organization exists by name (case-insensitive).
     */
    boolean existsByNameIgnoreCase(String name);

    /**
     * Check if organization exists by email (case-insensitive).
     */
    boolean existsByEmailIgnoreCase(String email);

    /**
     * Find all active organizations.
     */
    List<Organization> findByIsActiveTrue();

    /**
     * Find all active organizations with pagination.
     */
    Page<Organization> findByIsActiveTrue(Pageable pageable);

    /**
     * Find organizations by country ID.
     */
    @Query("SELECT o FROM Organization o WHERE o.address.countryId = :countryId")
    List<Organization> findByCountryId(@Param("countryId") Long countryId);

    /**
     * Find organizations by country ID with pagination.
     */
    @Query("SELECT o FROM Organization o WHERE o.address.countryId = :countryId")
    Page<Organization> findByCountryId(@Param("countryId") Long countryId, Pageable pageable);

    /**
     * Find organizations by industry.
     */
    List<Organization> findByIndustry(String industry);

    /**
     * Find organizations by industry with pagination.
     */
    Page<Organization> findByIndustry(String industry, Pageable pageable);

    /**
     * Find organizations by company size.
     */
    List<Organization> findByCompanySize(OrganizationEnums.CompanySize companySize);

    /**
     * Find organizations by company size with pagination.
     */
    Page<Organization> findByCompanySize(OrganizationEnums.CompanySize companySize, Pageable pageable);

    /**
     * Find organizations by organization type.
     */
    List<Organization> findByOrganizationType(OrganizationEnums.OrganizationType organizationType);

    /**
     * Find organizations by organization type with pagination.
     */
    Page<Organization> findByOrganizationType(OrganizationEnums.OrganizationType organizationType, Pageable pageable);

    /**
     * Find organizations by subscription status.
     */
    List<Organization> findBySubscriptionStatus(OrganizationEnums.SubscriptionStatus subscriptionStatus);

    /**
     * Find organizations by subscription status with pagination.
     */
    Page<Organization> findBySubscriptionStatus(OrganizationEnums.SubscriptionStatus subscriptionStatus, Pageable pageable);

    /**
     * Find organizations created by specific super admin.
     */
    List<Organization> findByCreatedBySuperAdmin(Long createdBySuperAdmin);

    /**
     * Find organizations created by specific super admin with pagination.
     */
    Page<Organization> findByCreatedBySuperAdmin(Long createdBySuperAdmin, Pageable pageable);

    /**
     * Find organizations by verification status.
     */
    List<Organization> findByIsVerified(Boolean isVerified);

    /**
     * Find organizations by verification status with pagination.
     */
    Page<Organization> findByIsVerified(Boolean isVerified, Pageable pageable);

    /**
     * Find organizations with trial ending soon (within specified days).
     */
    @Query("SELECT o FROM Organization o WHERE o.subscription.trialEndsAt <= :endDate AND o.subscription.subscriptionStatus = 'TRIAL'")
    List<Organization> findOrganizationsWithTrialEndingSoon(@Param("endDate") LocalDateTime endDate);

    /**
     * Find organizations with expired subscriptions.
     */
    @Query("SELECT o FROM Organization o WHERE o.subscription.subscriptionEndDate <= :currentDate AND o.subscription.subscriptionStatus IN ('ACTIVE', 'TRIAL')")
    List<Organization> findOrganizationsWithExpiredSubscriptions(@Param("currentDate") LocalDateTime currentDate);

    /**
     * Search organizations by multiple criteria.
     */
    @Query("SELECT o FROM Organization o WHERE " +
           "(:name IS NULL OR LOWER(o.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:email IS NULL OR LOWER(o.email) LIKE LOWER(CONCAT('%', :email, '%'))) AND " +
           "(:industry IS NULL OR LOWER(o.industry) LIKE LOWER(CONCAT('%', :industry, '%'))) AND " +
           "(:countryId IS NULL OR o.address.countryId = :countryId) AND " +
           "(:companySize IS NULL OR o.companySize = :companySize) AND " +
           "(:organizationType IS NULL OR o.organizationType = :organizationType) AND " +
           "(:subscriptionStatus IS NULL OR o.subscription.subscriptionStatus = :subscriptionStatus) AND " +
           "(:isActive IS NULL OR o.isActive = :isActive) AND " +
           "(:isVerified IS NULL OR o.isVerified = :isVerified)")
    Page<Organization> searchOrganizations(
            @Param("name") String name,
            @Param("email") String email,
            @Param("industry") String industry,
            @Param("countryId") Long countryId,
            @Param("companySize") OrganizationEnums.CompanySize companySize,
            @Param("organizationType") OrganizationEnums.OrganizationType organizationType,
            @Param("subscriptionStatus") OrganizationEnums.SubscriptionStatus subscriptionStatus,
            @Param("isActive") Boolean isActive,
            @Param("isVerified") Boolean isVerified,
            Pageable pageable);

    /**
     * Count organizations by subscription status.
     */
    long countBySubscriptionStatus(OrganizationEnums.SubscriptionStatus subscriptionStatus);

    /**
     * Count organizations by company size.
     */
    long countByCompanySize(OrganizationEnums.CompanySize companySize);

    /**
     * Count organizations by industry.
     */
    long countByIndustry(String industry);

    /**
     * Count active organizations.
     */
    long countByIsActiveTrue();

    /**
     * Count verified organizations.
     */
    long countByIsVerifiedTrue();

    /**
     * Find organizations created within date range.
     */
    @Query("SELECT o FROM Organization o WHERE o.createdAt BETWEEN :startDate AND :endDate")
    List<Organization> findOrganizationsCreatedBetween(@Param("startDate") LocalDateTime startDate, 
                                                      @Param("endDate") LocalDateTime endDate);

    /**
     * Find organizations with last activity within date range.
     */
    @Query("SELECT o FROM Organization o WHERE o.subscription.lastActivity BETWEEN :startDate AND :endDate")
    List<Organization> findOrganizationsWithActivityBetween(@Param("startDate") LocalDateTime startDate, 
                                                           @Param("endDate") LocalDateTime endDate);

    /**
     * Find organizations by onboarding completion status.
     */
    @Query("SELECT o FROM Organization o WHERE o.settings.onboardingCompleted = :onboardingCompleted")
    List<Organization> findByOnboardingCompleted(@Param("onboardingCompleted") Boolean onboardingCompleted);

    /**
     * Find organizations by onboarding completion status with pagination.
     */
    @Query("SELECT o FROM Organization o WHERE o.settings.onboardingCompleted = :onboardingCompleted")
    Page<Organization> findByOnboardingCompleted(@Param("onboardingCompleted") Boolean onboardingCompleted, Pageable pageable);

    /**
     * Find organizations with incomplete onboarding.
     */
    @Query("SELECT o FROM Organization o WHERE o.settings.onboardingCompleted = false OR o.settings.onboardingStep < 5")
    List<Organization> findOrganizationsWithIncompleteOnboarding();

    /**
     * Find organizations with incomplete onboarding with pagination.
     */
    @Query("SELECT o FROM Organization o WHERE o.settings.onboardingCompleted = false OR o.settings.onboardingStep < 5")
    Page<Organization> findOrganizationsWithIncompleteOnboarding(Pageable pageable);

    /**
     * Find organizations by multiple country IDs.
     */
    @Query("SELECT o FROM Organization o WHERE o.address.countryId IN :countryIds")
    List<Organization> findByCountryIdIn(@Param("countryIds") List<Long> countryIds);

    /**
     * Find organizations by multiple industries.
     */
    List<Organization> findByIndustryIn(List<String> industries);

    /**
     * Find organizations by multiple company sizes.
     */
    List<Organization> findByCompanySizeIn(List<OrganizationEnums.CompanySize> companySizes);

    /**
     * Find organizations by multiple subscription statuses.
     */
    List<Organization> findBySubscriptionStatusIn(List<OrganizationEnums.SubscriptionStatus> subscriptionStatuses);

    /**
     * Find distinct industries.
     */
    @Query("SELECT DISTINCT o.industry FROM Organization o WHERE o.industry IS NOT NULL")
    List<String> findDistinctIndustries();

    /**
     * Count organizations by organization type.
     */
    long countByOrganizationType(OrganizationEnums.OrganizationType organizationType);

    /**
     * Count organizations by onboarding completion status.
     */
    long countByOnboardingCompleted(Boolean onboardingCompleted);

    /**
     * Count organizations created between dates.
     */
    long countByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Count active organizations created between dates.
     */
    long countByIsActiveTrueAndCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Count verified organizations created between dates.
     */
    long countByIsVerifiedTrueAndCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Count organizations by last activity after date.
     */
    long countByLastActivityAfter(LocalDateTime date);

    /**
     * Find organization counts by country.
     */
    @Query("SELECT o.address.countryId, COUNT(o) FROM Organization o WHERE o.address.countryId IS NOT NULL GROUP BY o.address.countryId")
    Map<Long, Long> findOrganizationCountsByCountry();
}
