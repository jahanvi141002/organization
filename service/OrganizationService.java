package com.aigreentick.services.organization.service;

import com.aigreentick.services.organization.dto.request.OrganizationRequestDto;
import com.aigreentick.services.organization.dto.request.OrganizationSearchRequestDto;
import com.aigreentick.services.organization.dto.request.OrganizationUpdateRequestDto;
import com.aigreentick.services.organization.dto.response.OrganizationResponseDto;
import com.aigreentick.services.organization.dto.response.OrganizationStatsDto;
import com.aigreentick.services.organization.model.OrganizationEnums;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Main service for organization operations.
 * Delegates to specialized services for different operations.
 */
@Service
public class OrganizationService implements com.aigreentick.services.organization.service.interfaces.OrganizationService {

    @Autowired
    private OrganizationCommandService commandService;

    @Autowired
    private OrganizationQueryService queryService;

    @Autowired
    private OrganizationBatchService batchService;

    @Autowired
    private OrganizationStatsService statsService;

    // Command operations
    public OrganizationResponseDto createOrganization(OrganizationRequestDto requestDto, Long createdBySuperAdmin) {
        return commandService.createOrganization(requestDto, createdBySuperAdmin);
    }

    public OrganizationResponseDto updateOrganization(Long id, OrganizationUpdateRequestDto updateDto, Long updatedBySuperAdmin) {
        return commandService.updateOrganization(id, updateDto, updatedBySuperAdmin);
    }

    public void deleteOrganization(Long id, Long deletedBySuperAdmin) {
        commandService.deleteOrganization(id, deletedBySuperAdmin);
    }

    public OrganizationResponseDto activateOrganization(Long id, Long activatedBySuperAdmin) {
        return commandService.activateOrganization(id, activatedBySuperAdmin);
    }

    public OrganizationResponseDto deactivateOrganization(Long id, Long deactivatedBySuperAdmin) {
        return commandService.deactivateOrganization(id, deactivatedBySuperAdmin);
    }

    public OrganizationResponseDto verifyOrganization(Long id, Long verifiedBySuperAdmin) {
        return commandService.verifyOrganization(id, verifiedBySuperAdmin);
    }

    public OrganizationResponseDto unverifyOrganization(Long id, Long unverifiedBySuperAdmin) {
        return commandService.unverifyOrganization(id, unverifiedBySuperAdmin);
    }

    public OrganizationResponseDto updateSubscription(Long id, String subscriptionPlan, 
                                                   OrganizationEnums.SubscriptionStatus status,
                                                   LocalDateTime startDate, LocalDateTime endDate,
                                                   Long updatedBySuperAdmin) {
        return commandService.updateSubscription(id, subscriptionPlan, status, startDate, endDate, updatedBySuperAdmin);
    }

    public OrganizationResponseDto updateSettings(Long id, String settings, Long updatedBySuperAdmin) {
        return commandService.updateSettings(id, settings, updatedBySuperAdmin);
    }

    public OrganizationResponseDto updateFeatures(Long id, String features, Long updatedBySuperAdmin) {
        return commandService.updateFeatures(id, features, updatedBySuperAdmin);
    }

    public OrganizationResponseDto updateContactInfo(Long id, String contactPersonName, 
                                                   String contactPersonEmail, String contactPersonPhone,
                                                   Long updatedBySuperAdmin) {
        return commandService.updateContactInfo(id, contactPersonName, contactPersonEmail, contactPersonPhone, updatedBySuperAdmin);
    }

    public OrganizationResponseDto updateOnboardingProgress(Long id, Integer step, Boolean completed, 
                                                          Long updatedBySuperAdmin) {
        return commandService.updateOnboardingProgress(id, step, completed, updatedBySuperAdmin);
    }

    // Query operations
    public OrganizationResponseDto getOrganizationById(Long id) {
        return queryService.getOrganizationById(id);
    }

    public Page<OrganizationResponseDto> getAllOrganizations(Pageable pageable) {
        return queryService.getAllOrganizations(pageable);
    }

    public Page<OrganizationResponseDto> searchOrganizations(OrganizationSearchRequestDto searchDto) {
        return queryService.searchOrganizations(searchDto);
    }

    public Page<OrganizationResponseDto> getOrganizationsByCountry(Long countryId, Pageable pageable) {
        return queryService.getOrganizationsByCountry(countryId, pageable);
    }

    public Page<OrganizationResponseDto> getOrganizationsByIndustry(String industry, Pageable pageable) {
        return queryService.getOrganizationsByIndustry(industry, pageable);
    }

    public Page<OrganizationResponseDto> getOrganizationsByCompanySize(OrganizationEnums.CompanySize companySize, Pageable pageable) {
        return queryService.getOrganizationsByCompanySize(companySize, pageable);
    }

    public Page<OrganizationResponseDto> getOrganizationsByType(OrganizationEnums.OrganizationType organizationType, Pageable pageable) {
        return queryService.getOrganizationsByType(organizationType, pageable);
    }

    public Page<OrganizationResponseDto> getOrganizationsBySubscriptionStatus(OrganizationEnums.SubscriptionStatus status, Pageable pageable) {
        return queryService.getOrganizationsBySubscriptionStatus(status, pageable);
    }

    public List<OrganizationResponseDto> getOrganizationsWithTrialEndingSoon(int days) {
        return queryService.getOrganizationsWithTrialEndingSoon(days);
    }

    public List<OrganizationResponseDto> getOrganizationsWithExpiredSubscriptions() {
        return queryService.getOrganizationsWithExpiredSubscriptions();
    }

    public Page<OrganizationResponseDto> getOrganizationsWithIncompleteOnboarding(Pageable pageable) {
        return queryService.getOrganizationsWithIncompleteOnboarding(pageable);
    }

    public OrganizationStatsDto getOrganizationStats() {
        return queryService.getOrganizationStats();
    }

    public boolean existsByName(String name) {
        return queryService.existsByName(name);
    }

    public boolean existsByEmail(String email) {
        return queryService.existsByEmail(email);
    }

    public OrganizationResponseDto getOrganizationByName(String name) {
        return queryService.getOrganizationByName(name);
    }

    public OrganizationResponseDto getOrganizationByEmail(String email) {
        return queryService.getOrganizationByEmail(email);
    }

    public Page<OrganizationResponseDto> getOrganizationsBySuperAdmin(Long superAdminId, Pageable pageable) {
        return queryService.getOrganizationsBySuperAdmin(superAdminId, pageable);
    }

    public List<OrganizationResponseDto> getOrganizationsCreatedBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return queryService.getOrganizationsCreatedBetween(startDate, endDate);
    }

    public List<OrganizationResponseDto> getOrganizationsWithActivityBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return queryService.getOrganizationsWithActivityBetween(startDate, endDate);
    }

    public long countBySubscriptionStatus(OrganizationEnums.SubscriptionStatus status) {
        return queryService.countBySubscriptionStatus(status);
    }

    public long countByCompanySize(OrganizationEnums.CompanySize companySize) {
        return queryService.countByCompanySize(companySize);
    }

    public long countByIndustry(String industry) {
        return queryService.countByIndustry(industry);
    }

    public long countActiveOrganizations() {
        return queryService.countActiveOrganizations();
    }

    public long countVerifiedOrganizations() {
        return queryService.countVerifiedOrganizations();
    }

    // Batch operations
    public List<OrganizationResponseDto> createOrganizationsBatch(List<OrganizationRequestDto> requestDtos, Long createdBySuperAdmin) {
        return batchService.createOrganizationsBatch(requestDtos, createdBySuperAdmin);
    }

    public List<OrganizationResponseDto> updateOrganizationsBatch(Map<Long, OrganizationRequestDto> updates, Long updatedBySuperAdmin) {
        return batchService.updateOrganizationsBatch(updates, updatedBySuperAdmin);
    }

    public List<OrganizationResponseDto> activateOrganizationsBatch(List<Long> ids, Long activatedBySuperAdmin) {
        return batchService.activateOrganizationsBatch(ids, activatedBySuperAdmin);
    }

    public List<OrganizationResponseDto> deactivateOrganizationsBatch(List<Long> ids, Long deactivatedBySuperAdmin) {
        return batchService.deactivateOrganizationsBatch(ids, deactivatedBySuperAdmin);
    }

    public List<OrganizationResponseDto> verifyOrganizationsBatch(List<Long> ids, Long verifiedBySuperAdmin) {
        return batchService.verifyOrganizationsBatch(ids, verifiedBySuperAdmin);
    }

    public List<OrganizationResponseDto> getOrganizationsByIds(List<Long> ids) {
        return batchService.getOrganizationsByIds(ids);
    }

    // Statistics operations
    public Map<OrganizationEnums.CompanySize, Long> getStatsByCompanySize() {
        return statsService.getStatsByCompanySize();
    }

    public Map<String, Long> getStatsByIndustry() {
        return statsService.getStatsByIndustry();
    }

    public Map<OrganizationEnums.SubscriptionStatus, Long> getStatsBySubscriptionStatus() {
        return statsService.getStatsBySubscriptionStatus();
    }

    public Map<OrganizationEnums.OrganizationType, Long> getStatsByOrganizationType() {
        return statsService.getStatsByOrganizationType();
    }

    public Map<Long, Long> getStatsByCountry() {
        return statsService.getStatsByCountry();
    }

    public Map<String, Long> getGrowthStats(LocalDateTime startDate, LocalDateTime endDate) {
        return statsService.getGrowthStats(startDate, endDate);
    }

    public Map<String, Long> getTrialStats() {
        return statsService.getTrialStats();
    }

    public Map<String, Long> getOnboardingStats() {
        return statsService.getOnboardingStats();
    }

    public Map<String, Long> getActivityStats(int days) {
        return statsService.getActivityStats(days);
    }
}