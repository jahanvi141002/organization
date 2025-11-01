package com.aigreentick.services.organization.service;

import com.aigreentick.services.organization.dto.request.OrganizationSearchRequestDto;
import com.aigreentick.services.organization.dto.response.OrganizationResponseDto;
import com.aigreentick.services.organization.dto.response.OrganizationStatsDto;
import com.aigreentick.services.organization.model.Organization;
import com.aigreentick.services.organization.model.OrganizationEnums;
import com.aigreentick.services.organization.repository.OrganizationRepository;
import com.aigreentick.services.organization.mapper.OrganizationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service for organization query operations.
 * Handles complex queries and data retrieval operations.
 */
@Service
@Transactional(readOnly = true)
public class OrganizationQueryService {

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private OrganizationMapper mapper;

    @Autowired
    private OrganizationCacheService cacheService;

    @Autowired
    private OrganizationStatsService statsService;

    /**
     * Search organizations by criteria.
     */
    public Page<OrganizationResponseDto> searchOrganizations(OrganizationSearchRequestDto searchDto) {
        Pageable pageable = createPageable(searchDto);
        
        Page<Organization> organizations = organizationRepository.searchOrganizations(
            searchDto.getName(),
            searchDto.getEmail(),
            searchDto.getIndustry(),
            searchDto.getCountryId(),
            searchDto.getCompanySize(),
            searchDto.getOrganizationType(),
            searchDto.getSubscriptionStatus(),
            searchDto.getIsActive(),
            searchDto.getIsVerified(),
            pageable
        );

        return mapper.convertToResponseDtoPage(organizations);
    }

    /**
     * Get organizations by country with caching.
     */
    public Page<OrganizationResponseDto> getOrganizationsByCountry(Long countryId, Pageable pageable) {
        Page<Organization> organizations = organizationRepository.findByCountryId(countryId, pageable);
        return mapper.convertToResponseDtoPage(organizations);
    }

    /**
     * Get organizations by industry with caching.
     */
    public Page<OrganizationResponseDto> getOrganizationsByIndustry(String industry, Pageable pageable) {
        Page<Organization> organizations = organizationRepository.findByIndustry(industry, pageable);
        return mapper.convertToResponseDtoPage(organizations);
    }

    /**
     * Get organizations by company size with caching.
     */
    public Page<OrganizationResponseDto> getOrganizationsByCompanySize(OrganizationEnums.CompanySize companySize, Pageable pageable) {
        Page<Organization> organizations = organizationRepository.findByCompanySize(companySize, pageable);
        return mapper.convertToResponseDtoPage(organizations);
    }

    /**
     * Get organizations by type with caching.
     */
    public Page<OrganizationResponseDto> getOrganizationsByType(OrganizationEnums.OrganizationType organizationType, Pageable pageable) {
        Page<Organization> organizations = organizationRepository.findByOrganizationType(organizationType, pageable);
        return mapper.convertToResponseDtoPage(organizations);
    }

    /**
     * Get organizations by subscription status with caching.
     */
    public Page<OrganizationResponseDto> getOrganizationsBySubscriptionStatus(OrganizationEnums.SubscriptionStatus status, Pageable pageable) {
        Page<Organization> organizations = organizationRepository.findBySubscriptionStatus(status, pageable);
        return mapper.convertToResponseDtoPage(organizations);
    }

    /**
     * Get organizations with trial ending soon with caching.
     */
    public List<OrganizationResponseDto> getOrganizationsWithTrialEndingSoon(int days) {
        List<Organization> organizations = cacheService.findOrganizationsWithTrialEndingSoon(days);
        return mapper.convertToResponseDtoList(organizations);
    }

    /**
     * Get organizations with expired subscriptions with caching.
     */
    public List<OrganizationResponseDto> getOrganizationsWithExpiredSubscriptions() {
        List<Organization> organizations = cacheService.findOrganizationsWithExpiredSubscriptions();
        return mapper.convertToResponseDtoList(organizations);
    }

    /**
     * Get organizations with incomplete onboarding with caching.
     */
    public Page<OrganizationResponseDto> getOrganizationsWithIncompleteOnboarding(Pageable pageable) {
        Page<Organization> organizations = organizationRepository.findOrganizationsWithIncompleteOnboarding(pageable);
        return mapper.convertToResponseDtoPage(organizations);
    }

    /**
     * Get organizations by super admin.
     */
    public Page<OrganizationResponseDto> getOrganizationsBySuperAdmin(Long superAdminId, Pageable pageable) {
        Page<Organization> organizations = organizationRepository.findByCreatedBySuperAdmin(superAdminId, pageable);
        return mapper.convertToResponseDtoPage(organizations);
    }

    /**
     * Get organizations created between dates.
     */
    public List<OrganizationResponseDto> getOrganizationsCreatedBetween(LocalDateTime startDate, LocalDateTime endDate) {
        List<Organization> organizations = organizationRepository.findOrganizationsCreatedBetween(startDate, endDate);
        return mapper.convertToResponseDtoList(organizations);
    }

    /**
     * Get organizations with activity between dates.
     */
    public List<OrganizationResponseDto> getOrganizationsWithActivityBetween(LocalDateTime startDate, LocalDateTime endDate) {
        List<Organization> organizations = organizationRepository.findOrganizationsWithActivityBetween(startDate, endDate);
        return mapper.convertToResponseDtoList(organizations);
    }

    /**
     * Get organization statistics with caching.
     */
    public OrganizationStatsDto getOrganizationStats() {
        return statsService.getComprehensiveStats();
    }

    /**
     * Check if organization exists by name with caching.
     */
    public boolean existsByName(String name) {
        return cacheService.existsByName(name);
    }

    /**
     * Check if organization exists by email with caching.
     */
    public boolean existsByEmail(String email) {
        return cacheService.existsByEmail(email);
    }

    /**
     * Get organization by ID with caching.
     */
    public OrganizationResponseDto getOrganizationById(Long id) {
        Optional<Organization> organization = cacheService.findById(id);
        if (organization.isEmpty()) {
            throw new com.aigreentick.services.organization.exception.OrganizationNotFoundException(
                "Organization not found with id: " + id
            );
        }
        return mapper.convertToResponseDto(organization.get());
    }

    /**
     * Get all organizations with pagination.
     */
    public Page<OrganizationResponseDto> getAllOrganizations(Pageable pageable) {
        Page<Organization> organizations = organizationRepository.findAll(pageable);
        return mapper.convertToResponseDtoPage(organizations);
    }

    /**
     * Get organization by name with caching.
     */
    public OrganizationResponseDto getOrganizationByName(String name) {
        Optional<Organization> organization = cacheService.findByName(name);
        if (organization.isEmpty()) {
            throw new com.aigreentick.services.organization.exception.OrganizationNotFoundException(
                "Organization not found with name: " + name
            );
        }
        return mapper.convertToResponseDto(organization.get());
    }

    /**
     * Get organization by email with caching.
     */
    public OrganizationResponseDto getOrganizationByEmail(String email) {
        Optional<Organization> organization = cacheService.findByEmail(email);
        if (organization.isEmpty()) {
            throw new com.aigreentick.services.organization.exception.OrganizationNotFoundException(
                "Organization not found with email: " + email
            );
        }
        return mapper.convertToResponseDto(organization.get());
    }

    /**
     * Count organizations by subscription status with caching.
     */
    public long countBySubscriptionStatus(OrganizationEnums.SubscriptionStatus status) {
        return cacheService.countBySubscriptionStatus(status);
    }

    /**
     * Count organizations by company size with caching.
     */
    public long countByCompanySize(OrganizationEnums.CompanySize companySize) {
        return cacheService.countByCompanySize(companySize);
    }

    /**
     * Count organizations by industry with caching.
     */
    public long countByIndustry(String industry) {
        return cacheService.countByIndustry(industry);
    }

    /**
     * Count active organizations with caching.
     */
    public long countActiveOrganizations() {
        return cacheService.countActiveOrganizations();
    }

    /**
     * Count verified organizations with caching.
     */
    public long countVerifiedOrganizations() {
        return cacheService.countVerifiedOrganizations();
    }

    /**
     * Create pageable from search request.
     */
    private Pageable createPageable(OrganizationSearchRequestDto searchDto) {
        return PageRequest.of(
            searchDto.getPage(),
            searchDto.getSize(),
            Sort.by(Sort.Direction.fromString(searchDto.getSortDirection()), searchDto.getSortBy())
        );
    }
}
