package com.aigreentick.services.organization.mapper;

import com.aigreentick.services.organization.dto.request.*;
import com.aigreentick.services.organization.dto.response.*;
import com.aigreentick.services.organization.model.*;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper class for converting between Organization entity and DTOs.
 * Provides methods for entity-DTO conversion in both directions.
 * Updated to work with embedded entities structure.
 */
@Component
public class OrganizationMapper {

    /**
     * Convert OrganizationRequestDto to Organization entity.
     */
    public Organization toEntity(OrganizationRequestDto requestDto) {
        if (requestDto == null) {
            return null;
        }

        Organization organization = new Organization();
        organization.setName(requestDto.getName());
        organization.setDisplayName(requestDto.getDisplayName());
        organization.setDescription(requestDto.getDescription());
        organization.setLogoUrl(requestDto.getLogoUrl());
        organization.setBannerUrl(requestDto.getBannerUrl());
        organization.setIndustry(requestDto.getIndustry());
        organization.setCompanySize(requestDto.getCompanySize());
        organization.setOrganizationType(requestDto.getOrganizationType());
        organization.setTaxId(requestDto.getTaxId());
        organization.setRegistrationNumber(requestDto.getRegistrationNumber());
        organization.setLegalName(requestDto.getLegalName());
        organization.setIsActive(requestDto.getIsActive());
        organization.setIsVerified(requestDto.getIsVerified());
        organization.setNotes(requestDto.getNotes());

        // Map embedded entities
        organization.setAddress(mapAddressFromRequest(requestDto.getAddress()));
        organization.setContact(mapContactFromRequest(requestDto.getContact()));
        organization.setSubscription(mapSubscriptionFromRequest(requestDto.getSubscription()));
        organization.setSettings(mapSettingsFromRequest(requestDto.getSettings()));
        
        // Synchronize email field
        if (requestDto.getContact() != null && requestDto.getContact().getEmail() != null) {
            organization.setEmail(requestDto.getContact().getEmail());
        }

        return organization;
    }

    /**
     * Convert Organization entity to OrganizationResponseDto.
     */
    public OrganizationResponseDto toResponseDto(Organization organization) {
        if (organization == null) {
            return null;
        }

        OrganizationResponseDto responseDto = new OrganizationResponseDto();
        responseDto.setId(organization.getId());
        responseDto.setName(organization.getName());
        responseDto.setDisplayName(organization.getDisplayName());
        responseDto.setDescription(organization.getDescription());
        responseDto.setLogoUrl(organization.getLogoUrl());
        responseDto.setBannerUrl(organization.getBannerUrl());
        responseDto.setIndustry(organization.getIndustry());
        responseDto.setCompanySize(organization.getCompanySize());
        responseDto.setOrganizationType(organization.getOrganizationType());
        responseDto.setTaxId(organization.getTaxId());
        responseDto.setRegistrationNumber(organization.getRegistrationNumber());
        responseDto.setLegalName(organization.getLegalName());
        responseDto.setIsActive(organization.getIsActive());
        responseDto.setIsVerified(organization.getIsVerified());
        responseDto.setVerificationDate(organization.getVerificationDate());
        responseDto.setCreatedAt(organization.getCreatedAt());
        responseDto.setUpdatedAt(organization.getUpdatedAt());
        responseDto.setCreatedBySuperAdmin(organization.getCreatedBySuperAdmin());
        responseDto.setUpdatedBySuperAdmin(organization.getUpdatedBySuperAdmin());
        responseDto.setNotes(organization.getNotes());

        // Map embedded entities
        responseDto.setAddress(mapAddressToResponse(organization.getAddress()));
        responseDto.setContact(mapContactToResponse(organization.getContact()));
        responseDto.setSubscription(mapSubscriptionToResponse(organization.getSubscription()));
        responseDto.setSettings(mapSettingsToResponse(organization.getSettings()));

        return responseDto;
    }

    /**
     * Update Organization entity with OrganizationUpdateRequestDto.
     */
    public void updateEntity(Organization organization, OrganizationUpdateRequestDto updateDto) {
        if (organization == null || updateDto == null) {
            return;
        }

        // Update main fields
        if (updateDto.getName() != null) {
            organization.setName(updateDto.getName());
        }
        if (updateDto.getDisplayName() != null) {
            organization.setDisplayName(updateDto.getDisplayName());
        }
        if (updateDto.getDescription() != null) {
            organization.setDescription(updateDto.getDescription());
        }
        if (updateDto.getLogoUrl() != null) {
            organization.setLogoUrl(updateDto.getLogoUrl());
        }
        if (updateDto.getBannerUrl() != null) {
            organization.setBannerUrl(updateDto.getBannerUrl());
        }
        if (updateDto.getIndustry() != null) {
            organization.setIndustry(updateDto.getIndustry());
        }
        if (updateDto.getCompanySize() != null) {
            organization.setCompanySize(updateDto.getCompanySize());
        }
        if (updateDto.getOrganizationType() != null) {
            organization.setOrganizationType(updateDto.getOrganizationType());
        }
        if (updateDto.getTaxId() != null) {
            organization.setTaxId(updateDto.getTaxId());
        }
        if (updateDto.getRegistrationNumber() != null) {
            organization.setRegistrationNumber(updateDto.getRegistrationNumber());
        }
        if (updateDto.getLegalName() != null) {
            organization.setLegalName(updateDto.getLegalName());
        }
        if (updateDto.getIsActive() != null) {
            organization.setIsActive(updateDto.getIsActive());
        }
        if (updateDto.getIsVerified() != null) {
            organization.setIsVerified(updateDto.getIsVerified());
        }
        if (updateDto.getNotes() != null) {
            organization.setNotes(updateDto.getNotes());
        }

        // Update embedded entities
        updateAddressEntity(organization, updateDto.getAddress());
        updateContactEntity(organization, updateDto.getContact());
        updateSubscriptionEntity(organization, updateDto.getSubscription());
        updateSettingsEntity(organization, updateDto.getSettings());
        
        // Synchronize email field if contact email is updated
        if (updateDto.getContact() != null && updateDto.getContact().getEmail() != null) {
            organization.setEmail(updateDto.getContact().getEmail());
        }
    }

    /**
     * Convert list of Organization entities to list of OrganizationResponseDto.
     */
    public List<OrganizationResponseDto> toResponseDtoList(List<Organization> organizations) {
        if (organizations == null) {
            return null;
        }
        return organizations.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Convert page of entities to page of response DTOs.
     */
    public Page<OrganizationResponseDto> convertToResponseDtoPage(Page<Organization> organizations) {
        return organizations.map(this::toResponseDto);
    }

    /**
     * Convert list of entities to list of response DTOs.
     */
    public List<OrganizationResponseDto> convertToResponseDtoList(List<Organization> organizations) {
        return organizations.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Convert single Organization entity to OrganizationResponseDto.
     * This method is an alias for toResponseDto for consistency.
     */
    public OrganizationResponseDto convertToResponseDto(Organization organization) {
        return toResponseDto(organization);
    }


    // Helper methods for mapping embedded entities

    private OrganizationAddress mapAddressFromRequest(OrganizationAddressRequestDto dto) {
        if (dto == null) {
            return null;
        }
        OrganizationAddress address = new OrganizationAddress();
        address.setAddress(dto.getAddress());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setPostalCode(dto.getPostalCode());
        address.setCountryId(dto.getCountryId());
        address.setBillingAddress(dto.getBillingAddress());
        address.setShippingAddress(dto.getShippingAddress());
        return address;
    }

    private OrganizationContact mapContactFromRequest(OrganizationContactRequestDto dto) {
        if (dto == null) {
            return null;
        }
        OrganizationContact contact = new OrganizationContact();
        contact.setEmail(dto.getEmail());
        contact.setPhone(dto.getPhone());
        contact.setMobile(dto.getMobile());
        contact.setWebsite(dto.getWebsite());
        contact.setContactPersonName(dto.getContactPersonName());
        contact.setContactPersonEmail(dto.getContactPersonEmail());
        contact.setContactPersonPhone(dto.getContactPersonPhone());
        contact.setWebhookUrl(dto.getWebhookUrl());
        return contact;
    }

    private OrganizationSubscription mapSubscriptionFromRequest(OrganizationSubscriptionRequestDto dto) {
        if (dto == null) {
            return null;
        }
        OrganizationSubscription subscription = new OrganizationSubscription();
        subscription.setSubscriptionPlan(dto.getSubscriptionPlan());
        subscription.setSubscriptionStatus(dto.getSubscriptionStatus());
        subscription.setSubscriptionStartDate(dto.getSubscriptionStartDate());
        subscription.setSubscriptionEndDate(dto.getSubscriptionEndDate());
        subscription.setMaxUsers(dto.getMaxUsers());
        subscription.setMaxProjects(dto.getMaxProjects());
        subscription.setTrialEndsAt(dto.getTrialEndsAt());
        return subscription;
    }

    private OrganizationSettings mapSettingsFromRequest(OrganizationSettingsRequestDto dto) {
        if (dto == null) {
            return null;
        }
        OrganizationSettings settings = new OrganizationSettings();
        settings.setSettings(dto.getSettings());
        settings.setFeatures(dto.getFeatures());
        settings.setTimezone(dto.getTimezone());
        settings.setCurrency(dto.getCurrency());
        settings.setLanguage(dto.getLanguage());
        settings.setOnboardingCompleted(dto.getOnboardingCompleted());
        settings.setOnboardingStep(dto.getOnboardingStep());
        return settings;
    }

    private OrganizationAddressResponseDto mapAddressToResponse(OrganizationAddress address) {
        if (address == null) {
            return null;
        }
        OrganizationAddressResponseDto dto = new OrganizationAddressResponseDto();
        dto.setAddress(address.getAddress());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setPostalCode(address.getPostalCode());
        dto.setCountryId(address.getCountryId());
        dto.setBillingAddress(address.getBillingAddress());
        dto.setShippingAddress(address.getShippingAddress());
        return dto;
    }

    private OrganizationContactResponseDto mapContactToResponse(OrganizationContact contact) {
        if (contact == null) {
            return null;
        }
        OrganizationContactResponseDto dto = new OrganizationContactResponseDto();
        dto.setEmail(contact.getEmail());
        dto.setPhone(contact.getPhone());
        dto.setMobile(contact.getMobile());
        dto.setWebsite(contact.getWebsite());
        dto.setContactPersonName(contact.getContactPersonName());
        dto.setContactPersonEmail(contact.getContactPersonEmail());
        dto.setContactPersonPhone(contact.getContactPersonPhone());
        dto.setWebhookUrl(contact.getWebhookUrl());
        return dto;
    }

    private OrganizationSubscriptionResponseDto mapSubscriptionToResponse(OrganizationSubscription subscription) {
        if (subscription == null) {
            return null;
        }
        OrganizationSubscriptionResponseDto dto = new OrganizationSubscriptionResponseDto();
        dto.setSubscriptionPlan(subscription.getSubscriptionPlan());
        dto.setSubscriptionStatus(subscription.getSubscriptionStatus());
        dto.setSubscriptionStartDate(subscription.getSubscriptionStartDate());
        dto.setSubscriptionEndDate(subscription.getSubscriptionEndDate());
        dto.setMaxUsers(subscription.getMaxUsers());
        dto.setMaxProjects(subscription.getMaxProjects());
        dto.setCurrentUsers(subscription.getCurrentUsers());
        dto.setCurrentProjects(subscription.getCurrentProjects());
        dto.setTrialEndsAt(subscription.getTrialEndsAt());
        dto.setLastActivity(subscription.getLastActivity());
        return dto;
    }

    private OrganizationSettingsResponseDto mapSettingsToResponse(OrganizationSettings settings) {
        if (settings == null) {
            return null;
        }
        OrganizationSettingsResponseDto dto = new OrganizationSettingsResponseDto();
        dto.setSettings(settings.getSettings());
        dto.setFeatures(settings.getFeatures());
        dto.setTimezone(settings.getTimezone());
        dto.setCurrency(settings.getCurrency());
        dto.setLanguage(settings.getLanguage());
        dto.setOnboardingCompleted(settings.getOnboardingCompleted());
        dto.setOnboardingStep(settings.getOnboardingStep());
        return dto;
    }

    // Helper methods for updating embedded entities

    private void updateAddressEntity(Organization organization, OrganizationAddressRequestDto dto) {
        if (dto == null) {
            return;
        }
        OrganizationAddress address = organization.getAddress();
        if (address == null) {
            address = new OrganizationAddress();
            organization.setAddress(address);
        }
        if (dto.getAddress() != null) {
            address.setAddress(dto.getAddress());
        }
        if (dto.getCity() != null) {
            address.setCity(dto.getCity());
        }
        if (dto.getState() != null) {
            address.setState(dto.getState());
        }
        if (dto.getPostalCode() != null) {
            address.setPostalCode(dto.getPostalCode());
        }
        if (dto.getCountryId() != null) {
            address.setCountryId(dto.getCountryId());
        }
        if (dto.getBillingAddress() != null) {
            address.setBillingAddress(dto.getBillingAddress());
        }
        if (dto.getShippingAddress() != null) {
            address.setShippingAddress(dto.getShippingAddress());
        }
    }

    private void updateContactEntity(Organization organization, OrganizationContactRequestDto dto) {
        if (dto == null) {
            return;
        }
        OrganizationContact contact = organization.getContact();
        if (contact == null) {
            contact = new OrganizationContact();
            organization.setContact(contact);
        }
        if (dto.getEmail() != null) {
            contact.setEmail(dto.getEmail());
        }
        if (dto.getPhone() != null) {
            contact.setPhone(dto.getPhone());
        }
        if (dto.getMobile() != null) {
            contact.setMobile(dto.getMobile());
        }
        if (dto.getWebsite() != null) {
            contact.setWebsite(dto.getWebsite());
        }
        if (dto.getContactPersonName() != null) {
            contact.setContactPersonName(dto.getContactPersonName());
        }
        if (dto.getContactPersonEmail() != null) {
            contact.setContactPersonEmail(dto.getContactPersonEmail());
        }
        if (dto.getContactPersonPhone() != null) {
            contact.setContactPersonPhone(dto.getContactPersonPhone());
        }
        if (dto.getWebhookUrl() != null) {
            contact.setWebhookUrl(dto.getWebhookUrl());
        }
    }

    private void updateSubscriptionEntity(Organization organization, OrganizationSubscriptionRequestDto dto) {
        if (dto == null) {
            return;
        }
        OrganizationSubscription subscription = organization.getSubscription();
        if (subscription == null) {
            subscription = new OrganizationSubscription();
            organization.setSubscription(subscription);
        }
        if (dto.getSubscriptionPlan() != null) {
            subscription.setSubscriptionPlan(dto.getSubscriptionPlan());
        }
        if (dto.getSubscriptionStatus() != null) {
            subscription.setSubscriptionStatus(dto.getSubscriptionStatus());
        }
        if (dto.getSubscriptionStartDate() != null) {
            subscription.setSubscriptionStartDate(dto.getSubscriptionStartDate());
        }
        if (dto.getSubscriptionEndDate() != null) {
            subscription.setSubscriptionEndDate(dto.getSubscriptionEndDate());
        }
        if (dto.getMaxUsers() != null) {
            subscription.setMaxUsers(dto.getMaxUsers());
        }
        if (dto.getMaxProjects() != null) {
            subscription.setMaxProjects(dto.getMaxProjects());
        }
        if (dto.getTrialEndsAt() != null) {
            subscription.setTrialEndsAt(dto.getTrialEndsAt());
        }
    }

    private void updateSettingsEntity(Organization organization, OrganizationSettingsRequestDto dto) {
        if (dto == null) {
            return;
        }
        OrganizationSettings settings = organization.getSettings();
        if (settings == null) {
            settings = new OrganizationSettings();
            organization.setSettings(settings);
        }
        if (dto.getSettings() != null) {
            settings.setSettings(dto.getSettings());
        }
        if (dto.getFeatures() != null) {
            settings.setFeatures(dto.getFeatures());
        }
        if (dto.getTimezone() != null) {
            settings.setTimezone(dto.getTimezone());
        }
        if (dto.getCurrency() != null) {
            settings.setCurrency(dto.getCurrency());
        }
        if (dto.getLanguage() != null) {
            settings.setLanguage(dto.getLanguage());
        }
        if (dto.getOnboardingCompleted() != null) {
            settings.setOnboardingCompleted(dto.getOnboardingCompleted());
        }
        if (dto.getOnboardingStep() != null) {
            settings.setOnboardingStep(dto.getOnboardingStep());
        }
    }
}