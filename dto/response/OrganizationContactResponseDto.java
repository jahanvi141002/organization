package com.aigreentick.services.organization.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for organization contact information in responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationContactResponseDto {

    private String email;
    private String phone;
    private String mobile;
    private String website;
    private String contactPersonName;
    private String contactPersonEmail;
    private String contactPersonPhone;
    private String webhookUrl;
}
