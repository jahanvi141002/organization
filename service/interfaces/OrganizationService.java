package com.aigreentick.services.organization.service.interfaces;

import com.aigreentick.services.organization.dto.request.OrganizationRequestDto;
import com.aigreentick.services.organization.dto.request.OrganizationSearchRequestDto;
import com.aigreentick.services.organization.dto.request.OrganizationUpdateRequestDto;
import com.aigreentick.services.organization.dto.response.OrganizationResponseDto;
import com.aigreentick.services.organization.dto.response.OrganizationStatsDto;
import com.aigreentick.services.organization.model.Organization;
import com.aigreentick.services.organization.model.OrganizationEnums;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service interface for Organization management operations.
 * Provides methods for CRUD operations and business logic for organizations.
 */
public interface OrganizationService {

    /**
     * Create a new organization.
     */
    OrganizationResponseDto createOrganization(OrganizationRequestDto requestDto, Long createdBySuperAdmin);

    /**
     * Get organization by ID.
     */
    OrganizationResponseDto getOrganizationById(Long id);

    /**
     * Get all organizations with pagination.
     */
    Page<OrganizationResponseDto> getAllOrganizations(Pageable pageable);

    /**
     * Update organization by ID.
     */
    OrganizationResponseDto updateOrganization(Long id, OrganizationUpdateRequestDto updateDto, Long updatedBySuperAdmin);

    /**
     * Delete organization by ID.
     */
    void deleteOrganization(Long id, Long deletedBySuperAdmin);

    /**
     * Search organizations by criteria.
     */
    Page<OrganizationResponseDto> searchOrganizations(OrganizationSearchRequestDto searchDto);

    /**
     * Activate organization.
     */
    OrganizationResponseDto activateOrganization(Long id, Long activatedBySuperAdmin);

    /**
     * Deactivate organization.
     */
    OrganizationResponseDto deactivateOrganization(Long id, Long deactivatedBySuperAdmin);

    /**
     * Verify organization.
     */
    OrganizationResponseDto verifyOrganization(Long id, Long verifiedBySuperAdmin);

    /**
     * Unverify organization.
     */
    OrganizationResponseDto unverifyOrganization(Long id, Long unverifiedBySuperAdmin);

    /**
     * Update organization subscription.
     */
    OrganizationResponseDto updateSubscription(Long id, String subscriptionPlan, 
                                             OrganizationEnums.SubscriptionStatus status,
                                             LocalDateTime startDate, LocalDateTime endDate,
                                             Long updatedBySuperAdmin);

    /**
     * Get organizations by country ID.
     */
    Page<OrganizationResponseDto> getOrganizationsByCountry(Long countryId, Pageable pageable);

    /**
     * Get organizations by industry.
     */
    Page<OrganizationResponseDto> getOrganizationsByIndustry(String industry, Pageable pageable);

    /**
     * Get organizations by company size.
     */
    Page<OrganizationResponseDto> getOrganizationsByCompanySize(OrganizationEnums.CompanySize companySize, Pageable pageable);

    /**
     * Get organizations by organization type.
     */
    Page<OrganizationResponseDto> getOrganizationsByType(OrganizationEnums.OrganizationType organizationType, Pageable pageable);

    /**
     * Get organizations by subscription status.
     */
    Page<OrganizationResponseDto> getOrganizationsBySubscriptionStatus(OrganizationEnums.SubscriptionStatus status, Pageable pageable);

    /**
     * Get organizations with trial ending soon.
     */
    List<OrganizationResponseDto> getOrganizationsWithTrialEndingSoon(int days);

    /**
     * Get organizations with expired subscriptions.
     */
    List<OrganizationResponseDto> getOrganizationsWithExpiredSubscriptions();

    /**
     * Get organizations with incomplete onboarding.
     */
    Page<OrganizationResponseDto> getOrganizationsWithIncompleteOnboarding(Pageable pageable);

    /**
     * Get organization statistics.
     */
    OrganizationStatsDto getOrganizationStats();

    /**
     * Check if organization name exists.
     */
    boolean existsByName(String name);

    /**
     * Check if organization email exists.
     */
    boolean existsByEmail(String email);

    /**
     * Get organization by name.
     */
    OrganizationResponseDto getOrganizationByName(String name);

    /**
     * Get organization by email.
     */
    OrganizationResponseDto getOrganizationByEmail(String email);

    /**
     * Update organization settings.
     */
    OrganizationResponseDto updateSettings(Long id, String settings, Long updatedBySuperAdmin);

    /**
     * Update organization features.
     */
    OrganizationResponseDto updateFeatures(Long id, String features, Long updatedBySuperAdmin);

    /**
     * Update organization contact information.
     */
    OrganizationResponseDto updateContactInfo(Long id, String contactPersonName, 
                                           String contactPersonEmail, String contactPersonPhone,
                                           Long updatedBySuperAdmin);

    /**
     * Update organization onboarding progress.
     */
    OrganizationResponseDto updateOnboardingProgress(Long id, Integer step, Boolean completed, 
                                                   Long updatedBySuperAdmin);

    /**
     * Get organizations created by specific super admin.
     */
    Page<OrganizationResponseDto> getOrganizationsBySuperAdmin(Long superAdminId, Pageable pageable);

    /**
     * Get organizations created within date range.
     */
    List<OrganizationResponseDto> getOrganizationsCreatedBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Get organizations with activity within date range.
     */
    List<OrganizationResponseDto> getOrganizationsWithActivityBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Count organizations by subscription status.
     */
    long countBySubscriptionStatus(OrganizationEnums.SubscriptionStatus status);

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
    long countActiveOrganizations();

    /**
     * Count verified organizations.
     */
    long countVerifiedOrganizations();
}
