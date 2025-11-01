package com.aigreentick.services.organization.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for organization contact information in requests.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationContactRequestDto {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 255, message = "Email must not exceed 255 characters")
    private String email;

    @Pattern(regexp = "^[+]?[0-9\\s\\-()]{10,20}$", message = "Invalid phone number format")
    private String phone;

    @Pattern(regexp = "^[+]?[0-9\\s\\-()]{10,20}$", message = "Invalid mobile number format")
    private String mobile;

    @Pattern(regexp = "^(https?://)?([\\da-z\\.-]+)\\.([a-z\\.]{2,6})([/\\w \\.-]*)*/?$", 
             message = "Invalid website URL format")
    private String website;

    @Size(max = 100, message = "Contact person name must not exceed 100 characters")
    private String contactPersonName;

    @Email(message = "Invalid contact person email format")
    @Size(max = 255, message = "Contact person email must not exceed 255 characters")
    private String contactPersonEmail;

    @Pattern(regexp = "^[+]?[0-9\\s\\-()]{10,20}$", message = "Invalid contact person phone format")
    private String contactPersonPhone;

    @Pattern(regexp = "^(https?://)?([\\da-z\\.-]+)\\.([a-z\\.]{2,6})([/\\w \\.-]*)*/?$", 
             message = "Invalid webhook URL format")
    private String webhookUrl;
}
