package com.aigreentick.services.organization.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for organization address information in requests.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationAddressRequestDto {

    @Size(max = 500, message = "Address must not exceed 500 characters")
    private String address;

    @Size(max = 100, message = "City must not exceed 100 characters")
    private String city;

    @Size(max = 100, message = "State must not exceed 100 characters")
    private String state;

    @Pattern(regexp = "^[0-9\\-]{5,10}$", message = "Invalid postal code format")
    private String postalCode;

    @NotNull(message = "Country ID is required")
    @Positive(message = "Country ID must be positive")
    private Long countryId;

    @Size(max = 500, message = "Billing address must not exceed 500 characters")
    private String billingAddress;

    @Size(max = 500, message = "Shipping address must not exceed 500 characters")
    private String shippingAddress;
}
