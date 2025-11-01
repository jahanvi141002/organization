package com.aigreentick.services.organization.service;

import com.aigreentick.services.organization.dto.request.OrganizationRequestDto;
import com.aigreentick.services.organization.dto.request.OrganizationUpdateRequestDto;
import com.aigreentick.services.organization.dto.response.OrganizationResponseDto;
import com.aigreentick.services.organization.exception.OrganizationNotFoundException;
import com.aigreentick.services.organization.model.Organization;
import com.aigreentick.services.organization.model.OrganizationEnums;
import com.aigreentick.services.organization.model.OrganizationSettings;
import com.aigreentick.services.organization.repository.OrganizationRepository;
import com.aigreentick.services.organization.util.OrganizationApiKeyGenerator;
import com.aigreentick.services.organization.constants.OrganizationConstants;
import com.aigreentick.services.organization.mapper.OrganizationMapper;
import com.aigreentick.services.organization.util.OrganizationValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Service for organization command operations.
 * Handles create, update, delete operations.
 */
@Service
@Transactional
public class OrganizationCommandService {

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private OrganizationMapper mapper;

    @Autowired
    private OrganizationValidator validator;

    @Autowired
    private OrganizationApiKeyGenerator apiKeyGenerator;

    @Autowired
    private OrganizationCacheService cacheService;

    /**
     * Create a new organization.
     */
    public OrganizationResponseDto createOrganization(OrganizationRequestDto requestDto, Long createdBySuperAdmin) {
        validator.validateCreateRequest(requestDto);

        Organization organization = mapper.toEntity(requestDto);
        organization.setCreatedBySuperAdmin(createdBySuperAdmin);
        organization.setApiKey(apiKeyGenerator.generateApiKey());
        organization.setTrialEndsAt(LocalDateTime.now().plusDays(OrganizationConstants.DEFAULT_TRIAL_DAYS));

        Organization savedOrganization = organizationRepository.save(organization);
        cacheService.evictAllCaches();
        return mapper.toResponseDto(savedOrganization);
    }

    /**
     * Update organization by ID.
     */
    public OrganizationResponseDto updateOrganization(Long id, OrganizationUpdateRequestDto updateDto, Long updatedBySuperAdmin) {
        Organization organization = getOrganizationById(id);
        validator.validateUpdateRequest(updateDto, organization);

        mapper.updateEntity(organization, updateDto);
        organization.setUpdatedBySuperAdmin(updatedBySuperAdmin);

        Organization updatedOrganization = organizationRepository.save(organization);
        cacheService.evictOrganization(updatedOrganization);
        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Delete organization by ID.
     */
    public void deleteOrganization(Long id, Long deletedBySuperAdmin) {
        Organization organization = getOrganizationById(id);
        validator.validateDeleteOperation(organization);

        organization.setDeletedAt(LocalDateTime.now());
        organization.setUpdatedBySuperAdmin(deletedBySuperAdmin);
        organizationRepository.save(organization);
        cacheService.evictOrganization(organization);
    }

    /**
     * Activate organization.
     */
    public OrganizationResponseDto activateOrganization(Long id, Long activatedBySuperAdmin) {
        Organization organization = getOrganizationById(id);
        validator.validateActivateOperation(organization);

        organization.setIsActive(true);
        organization.setUpdatedBySuperAdmin(activatedBySuperAdmin);
        Organization updatedOrganization = organizationRepository.save(organization);
        cacheService.evictOrganization(updatedOrganization);

        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Deactivate organization.
     */
    public OrganizationResponseDto deactivateOrganization(Long id, Long deactivatedBySuperAdmin) {
        Organization organization = getOrganizationById(id);
        validator.validateDeactivateOperation(organization);

        organization.setIsActive(false);
        organization.setUpdatedBySuperAdmin(deactivatedBySuperAdmin);
        Organization updatedOrganization = organizationRepository.save(organization);

        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Verify organization.
     */
    public OrganizationResponseDto verifyOrganization(Long id, Long verifiedBySuperAdmin) {
        Organization organization = getOrganizationById(id);
        validator.validateVerifyOperation(organization);

        organization.setIsVerified(true);
        organization.setVerificationDate(LocalDateTime.now());
        organization.setUpdatedBySuperAdmin(verifiedBySuperAdmin);
        Organization updatedOrganization = organizationRepository.save(organization);

        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Unverify organization.
     */
    public OrganizationResponseDto unverifyOrganization(Long id, Long unverifiedBySuperAdmin) {
        Organization organization = getOrganizationById(id);
        validator.validateUnverifyOperation(organization);

        organization.setIsVerified(false);
        organization.setVerificationDate(null);
        organization.setUpdatedBySuperAdmin(unverifiedBySuperAdmin);
        Organization updatedOrganization = organizationRepository.save(organization);

        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Update organization subscription.
     */
    public OrganizationResponseDto updateSubscription(Long id, String subscriptionPlan, 
                                                   OrganizationEnums.SubscriptionStatus status,
                                                   LocalDateTime startDate, LocalDateTime endDate,
                                                   Long updatedBySuperAdmin) {
        Organization organization = getOrganizationById(id);

        organization.setSubscriptionPlan(subscriptionPlan);
        organization.setSubscriptionStatus(status);
        organization.setSubscriptionStartDate(startDate);
        organization.setSubscriptionEndDate(endDate);
        organization.setUpdatedBySuperAdmin(updatedBySuperAdmin);

        Organization updatedOrganization = organizationRepository.save(organization);
        cacheService.evictOrganization(updatedOrganization);
        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Update organization settings.
     */
    public OrganizationResponseDto updateSettings(Long id, String settings, Long updatedBySuperAdmin) {
        Organization organization = getOrganizationById(id);

        if (organization.getSettings() == null) {
            organization.setSettings(new OrganizationSettings());
        }
        organization.getSettings().setSettings(settings);
        organization.setUpdatedBySuperAdmin(updatedBySuperAdmin);

        Organization updatedOrganization = organizationRepository.save(organization);
        cacheService.evictOrganization(updatedOrganization);
        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Update organization features.
     */
    public OrganizationResponseDto updateFeatures(Long id, String features, Long updatedBySuperAdmin) {
        Organization organization = getOrganizationById(id);

        if (organization.getSettings() == null) {
            organization.setSettings(new OrganizationSettings());
        }
        organization.getSettings().setFeatures(features);
        organization.setUpdatedBySuperAdmin(updatedBySuperAdmin);

        Organization updatedOrganization = organizationRepository.save(organization);
        cacheService.evictOrganization(updatedOrganization);
        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Update organization contact information.
     */
    public OrganizationResponseDto updateContactInfo(Long id, String contactPersonName, 
                                                   String contactPersonEmail, String contactPersonPhone,
                                                   Long updatedBySuperAdmin) {
        Organization organization = getOrganizationById(id);

        organization.setContactPersonName(contactPersonName);
        organization.setContactPersonEmail(contactPersonEmail);
        organization.setContactPersonPhone(contactPersonPhone);
        organization.setUpdatedBySuperAdmin(updatedBySuperAdmin);

        Organization updatedOrganization = organizationRepository.save(organization);
        cacheService.evictOrganization(updatedOrganization);
        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Update organization onboarding progress.
     */
    public OrganizationResponseDto updateOnboardingProgress(Long id, Integer step, Boolean completed, 
                                                          Long updatedBySuperAdmin) {
        Organization organization = getOrganizationById(id);

        if (organization.getSettings() == null) {
            organization.setSettings(new OrganizationSettings());
        }
        organization.getSettings().setOnboardingStep(step);
        organization.getSettings().setOnboardingCompleted(completed);
        organization.setUpdatedBySuperAdmin(updatedBySuperAdmin);

        Organization updatedOrganization = organizationRepository.save(organization);
        cacheService.evictOrganization(updatedOrganization);
        return mapper.toResponseDto(updatedOrganization);
    }

    /**
     * Get organization by ID (internal method).
     */
    private Organization getOrganizationById(Long id) {
        return organizationRepository.findById(id)
            .orElseThrow(() -> new OrganizationNotFoundException(
                OrganizationConstants.ORGANIZATION_NOT_FOUND + id
            ));
    }

}
