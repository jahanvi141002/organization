package com.aigreentick.services.organization.controller;

import com.aigreentick.services.common.dto.ResponseMessage;
import com.aigreentick.services.organization.constants.OrganizationConstants;
import com.aigreentick.services.organization.dto.request.OrganizationRequestDto;
import com.aigreentick.services.organization.dto.request.OrganizationUpdateRequestDto;
import com.aigreentick.services.organization.dto.response.OrganizationResponseDto;
import com.aigreentick.services.organization.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Organization management operations.
 * Provides endpoints for SuperAdmin to manage organizations.
 */
@RestController
@RequestMapping(OrganizationConstants.ORGANIZATION_BASE_URL)
@CrossOrigin(origins = "*")
public class OrganizationController {

    @Autowired
    private OrganizationService organizationService;

    /**
     * Create a new organization.
     */
    @PostMapping(OrganizationConstants.CREATE_ORGANIZATION_URL)
    public ResponseEntity<ResponseMessage<OrganizationResponseDto>> createOrganization(
            @Valid @RequestBody OrganizationRequestDto requestDto,
            @RequestHeader("X-SuperAdmin-Id") Long superAdminId) {
        
        OrganizationResponseDto responseDto = organizationService.createOrganization(requestDto, superAdminId);
        
        ResponseMessage<OrganizationResponseDto> response = new ResponseMessage<OrganizationResponseDto>(
            "success",
            OrganizationConstants.ORGANIZATION_CREATED_SUCCESSFULLY,
            responseDto
        );
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get organization by ID.
     */
    @GetMapping(OrganizationConstants.GET_ORGANIZATION_URL)
    public ResponseEntity<ResponseMessage<OrganizationResponseDto>> getOrganizationById(@PathVariable Long id) {
        OrganizationResponseDto responseDto = organizationService.getOrganizationById(id);
        
        ResponseMessage<OrganizationResponseDto> response = new ResponseMessage<OrganizationResponseDto>(
            "success",
            "Organization retrieved successfully",
            responseDto
        );
        
        return ResponseEntity.ok(response);
    }

    /**
     * Get all organizations with pagination.
     */
    @GetMapping(OrganizationConstants.GET_ALL_ORGANIZATIONS_URL)
    public ResponseEntity<ResponseMessage<Page<OrganizationResponseDto>>> getAllOrganizations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDirection) {
        
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(sortDirection), sortBy));
        Page<OrganizationResponseDto> responseDto = organizationService.getAllOrganizations(pageable);
        
        ResponseMessage<Page<OrganizationResponseDto>> response = new ResponseMessage<Page<OrganizationResponseDto>>(
            "success",
            "Organizations retrieved successfully",
            responseDto
        );
        
        return ResponseEntity.ok(response);
    }

    /**
     * Update organization by ID.
     */
    @PutMapping(OrganizationConstants.UPDATE_ORGANIZATION_URL)
    public ResponseEntity<ResponseMessage<OrganizationResponseDto>> updateOrganization(
            @PathVariable Long id,
            @Valid @RequestBody OrganizationUpdateRequestDto updateDto,
            @RequestHeader("X-SuperAdmin-Id") Long superAdminId) {
        
        OrganizationResponseDto responseDto = organizationService.updateOrganization(id, updateDto, superAdminId);
        
        ResponseMessage<OrganizationResponseDto> response = new ResponseMessage<OrganizationResponseDto>(
            "success",
            OrganizationConstants.ORGANIZATION_UPDATED_SUCCESSFULLY,
            responseDto
        );
        
        return ResponseEntity.ok(response);
    }

    /**
     * Delete organization by ID.
     */
    @DeleteMapping(OrganizationConstants.DELETE_ORGANIZATION_URL)
    public ResponseEntity<ResponseMessage<Void>> deleteOrganization(
            @PathVariable Long id,
            @RequestHeader("X-SuperAdmin-Id") Long superAdminId) {
        
        organizationService.deleteOrganization(id, superAdminId);
        
        ResponseMessage<Void> response = new ResponseMessage<Void>(
            "success",
            OrganizationConstants.ORGANIZATION_DELETED_SUCCESSFULLY,
            null
        );
        
        return ResponseEntity.ok(response);
    }

    /**
     * Activate organization.
     */
    @PostMapping(OrganizationConstants.ACTIVATE_ORGANIZATION_URL)
    public ResponseEntity<ResponseMessage<OrganizationResponseDto>> activateOrganization(
            @PathVariable Long id,
            @RequestHeader("X-SuperAdmin-Id") Long superAdminId) {
        
        OrganizationResponseDto responseDto = organizationService.activateOrganization(id, superAdminId);
        
        ResponseMessage<OrganizationResponseDto> response = new ResponseMessage<OrganizationResponseDto>(
            "success",
            OrganizationConstants.ORGANIZATION_ACTIVATED_SUCCESSFULLY,
            responseDto
        );
        
        return ResponseEntity.ok(response);
    }

    /**
     * Deactivate organization.
     */
    @PostMapping(OrganizationConstants.DEACTIVATE_ORGANIZATION_URL)
    public ResponseEntity<ResponseMessage<OrganizationResponseDto>> deactivateOrganization(
            @PathVariable Long id,
            @RequestHeader("X-SuperAdmin-Id") Long superAdminId) {
        
        OrganizationResponseDto responseDto = organizationService.deactivateOrganization(id, superAdminId);
        
        ResponseMessage<OrganizationResponseDto> response = new ResponseMessage<OrganizationResponseDto>(
            "success",
            OrganizationConstants.ORGANIZATION_DEACTIVATED_SUCCESSFULLY,
            responseDto
        );
        
        return ResponseEntity.ok(response);
    }
}
