package com.aigreentick.services.organization.service;

import com.aigreentick.services.organization.dto.request.OrganizationRequestDto;
import com.aigreentick.services.organization.dto.request.OrganizationUpdateRequestDto;
import com.aigreentick.services.organization.dto.response.OrganizationResponseDto;
import com.aigreentick.services.organization.model.Organization;
import com.aigreentick.services.organization.model.OrganizationEnums;
import com.aigreentick.services.organization.repository.OrganizationRepository;
import com.aigreentick.services.organization.util.OrganizationApiKeyGenerator;
import com.aigreentick.services.organization.constants.OrganizationConstants;
import com.aigreentick.services.organization.mapper.OrganizationMapper;
import com.aigreentick.services.organization.util.OrganizationValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service for batch operations on organizations to minimize database calls.
 * Handles bulk operations efficiently to reduce database hits.
 */
@Service
@Transactional
public class OrganizationBatchService {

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
     * Create multiple organizations in batch.
     */
    public List<OrganizationResponseDto> createOrganizationsBatch(List<OrganizationRequestDto> requestDtos, Long createdBySuperAdmin) {
        // Validate batch size
        if (requestDtos.size() > OrganizationConstants.MAX_BATCH_SIZE) {
            throw new IllegalArgumentException("Batch size cannot exceed " + OrganizationConstants.MAX_BATCH_SIZE);
        }

        // Validate all requests first
        for (OrganizationRequestDto requestDto : requestDtos) {
            validator.validateCreateRequest(requestDto);
        }

        // Convert to entities
        List<Organization> organizations = requestDtos.stream()
            .map(dto -> {
                Organization org = mapper.toEntity(dto);
                org.setCreatedBySuperAdmin(createdBySuperAdmin);
                org.setApiKey(apiKeyGenerator.generateApiKey());
                org.setTrialEndsAt(LocalDateTime.now().plusDays(OrganizationConstants.DEFAULT_TRIAL_DAYS));
                return org;
            })
            .collect(Collectors.toList());

        // Save all at once
        List<Organization> savedOrganizations = organizationRepository.saveAll(organizations);

        // Evict caches
        cacheService.evictAllCaches();

        return mapper.convertToResponseDtoList(savedOrganizations);
    }

    /**
     * Update multiple organizations in batch.
     */
    public List<OrganizationResponseDto> updateOrganizationsBatch(Map<Long, OrganizationRequestDto> updates, Long updatedBySuperAdmin) {
        // Get all organizations at once
        List<Long> ids = updates.keySet().stream().collect(Collectors.toList());
        List<Organization> organizations = organizationRepository.findAllById(ids);

        if (organizations.size() != ids.size()) {
            throw new IllegalArgumentException("Some organizations not found");
        }

        // Update entities
        for (Organization organization : organizations) {
            OrganizationRequestDto updateDto = updates.get(organization.getId());
            if (updateDto != null) {
                // Convert OrganizationRequestDto to OrganizationUpdateRequestDto for updateEntity method
                OrganizationUpdateRequestDto updateRequestDto = convertToUpdateRequestDto(updateDto);
                mapper.updateEntity(organization, updateRequestDto);
                organization.setUpdatedBySuperAdmin(updatedBySuperAdmin);
            }
        }

        // Save all at once
        List<Organization> savedOrganizations = organizationRepository.saveAll(organizations);

        // Evict caches
        cacheService.evictAllCaches();

        return mapper.convertToResponseDtoList(savedOrganizations);
    }

    /**
     * Activate multiple organizations in batch.
     */
    public List<OrganizationResponseDto> activateOrganizationsBatch(List<Long> ids, Long activatedBySuperAdmin) {
        List<Organization> organizations = organizationRepository.findAllById(ids);

        for (Organization organization : organizations) {
            validator.validateActivateOperation(organization);
            organization.setIsActive(true);
            organization.setUpdatedBySuperAdmin(activatedBySuperAdmin);
        }

        List<Organization> savedOrganizations = organizationRepository.saveAll(organizations);
        cacheService.evictAllCaches();

        return mapper.convertToResponseDtoList(savedOrganizations);
    }

    /**
     * Deactivate multiple organizations in batch.
     */
    public List<OrganizationResponseDto> deactivateOrganizationsBatch(List<Long> ids, Long deactivatedBySuperAdmin) {
        List<Organization> organizations = organizationRepository.findAllById(ids);

        for (Organization organization : organizations) {
            validator.validateDeactivateOperation(organization);
            organization.setIsActive(false);
            organization.setUpdatedBySuperAdmin(deactivatedBySuperAdmin);
        }

        List<Organization> savedOrganizations = organizationRepository.saveAll(organizations);
        cacheService.evictAllCaches();

        return mapper.convertToResponseDtoList(savedOrganizations);
    }

    /**
     * Verify multiple organizations in batch.
     */
    public List<OrganizationResponseDto> verifyOrganizationsBatch(List<Long> ids, Long verifiedBySuperAdmin) {
        List<Organization> organizations = organizationRepository.findAllById(ids);

        for (Organization organization : organizations) {
            validator.validateVerifyOperation(organization);
            organization.setIsVerified(true);
            organization.setVerificationDate(LocalDateTime.now());
            organization.setUpdatedBySuperAdmin(verifiedBySuperAdmin);
        }

        List<Organization> savedOrganizations = organizationRepository.saveAll(organizations);
        cacheService.evictAllCaches();

        return mapper.convertToResponseDtoList(savedOrganizations);
    }

    /**
     * Update subscription for multiple organizations in batch.
     */
    public List<OrganizationResponseDto> updateSubscriptionsBatch(Map<Long, SubscriptionUpdate> updates, Long updatedBySuperAdmin) {
        List<Long> ids = updates.keySet().stream().collect(Collectors.toList());
        List<Organization> organizations = organizationRepository.findAllById(ids);

        for (Organization organization : organizations) {
            SubscriptionUpdate update = updates.get(organization.getId());
            if (update != null) {
                organization.setSubscriptionPlan(update.subscriptionPlan);
                organization.setSubscriptionStatus(update.status);
                organization.setSubscriptionStartDate(update.startDate);
                organization.setSubscriptionEndDate(update.endDate);
                organization.setUpdatedBySuperAdmin(updatedBySuperAdmin);
            }
        }

        List<Organization> savedOrganizations = organizationRepository.saveAll(organizations);
        cacheService.evictAllCaches();

        return mapper.convertToResponseDtoList(savedOrganizations);
    }

    /**
     * Get multiple organizations by IDs efficiently.
     */
    @Transactional(readOnly = true)
    public List<OrganizationResponseDto> getOrganizationsByIds(List<Long> ids) {
        List<Organization> organizations = cacheService.findByIds(ids);
        return mapper.convertToResponseDtoList(organizations);
    }

    /**
     * Get organizations by multiple criteria efficiently.
     */
    @Transactional(readOnly = true)
    public List<OrganizationResponseDto> getOrganizationsByCriteria(OrganizationCacheService.OrganizationCriteria criteria) {
        List<Organization> organizations = cacheService.findByCriteria(criteria);
        return mapper.convertToResponseDtoList(organizations);
    }

    /**
     * Convert OrganizationRequestDto to OrganizationUpdateRequestDto.
     */
    private OrganizationUpdateRequestDto convertToUpdateRequestDto(OrganizationRequestDto requestDto) {
        OrganizationUpdateRequestDto updateDto = new OrganizationUpdateRequestDto();
        updateDto.setName(requestDto.getName());
        updateDto.setDisplayName(requestDto.getDisplayName());
        updateDto.setDescription(requestDto.getDescription());
        updateDto.setLogoUrl(requestDto.getLogoUrl());
        updateDto.setBannerUrl(requestDto.getBannerUrl());
        updateDto.setIndustry(requestDto.getIndustry());
        updateDto.setCompanySize(requestDto.getCompanySize());
        updateDto.setOrganizationType(requestDto.getOrganizationType());
        updateDto.setTaxId(requestDto.getTaxId());
        updateDto.setRegistrationNumber(requestDto.getRegistrationNumber());
        updateDto.setLegalName(requestDto.getLegalName());
        updateDto.setIsActive(requestDto.getIsActive());
        updateDto.setIsVerified(requestDto.getIsVerified());
        updateDto.setNotes(requestDto.getNotes());
        updateDto.setAddress(requestDto.getAddress());
        updateDto.setContact(requestDto.getContact());
        updateDto.setSubscription(requestDto.getSubscription());
        updateDto.setSettings(requestDto.getSettings());
        return updateDto;
    }

    /**
     * Inner class for subscription updates.
     */
    public static class SubscriptionUpdate {
        public String subscriptionPlan;
        public OrganizationEnums.SubscriptionStatus status;
        public LocalDateTime startDate;
        public LocalDateTime endDate;

        public SubscriptionUpdate(String subscriptionPlan, OrganizationEnums.SubscriptionStatus status, 
                                LocalDateTime startDate, LocalDateTime endDate) {
            this.subscriptionPlan = subscriptionPlan;
            this.status = status;
            this.startDate = startDate;
            this.endDate = endDate;
        }
    }
}
