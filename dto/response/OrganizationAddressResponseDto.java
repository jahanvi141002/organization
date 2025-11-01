package com.aigreentick.services.organization.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for organization address information in responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationAddressResponseDto {

    private String address;
    private String city;
    private String state;
    private String postalCode;
    private Long countryId;
    private String billingAddress;
    private String shippingAddress;
}
