package com.aigreentick.services.organization.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * DTO for organization audit log.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationAuditLogDto {
    private Long id;
    private Long organizationId;
    private String action;
    private String description;
    private String oldValues;
    private String newValues;
    private Long performedBySuperAdmin;
    private LocalDateTime performedAt;
    private String ipAddress;
    private String userAgent;
}
