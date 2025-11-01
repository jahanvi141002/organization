package com.aigreentick.services.organization.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Embedded entity for organization contact information.
 * Contains contact person details and communication information.
 */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationContact {

    @Column(name = "contact_email", unique = true, nullable = false)
    private String email;

    @Column(name = "contact_phone")
    private String phone;

    @Column(name = "contact_mobile")
    private String mobile;

    @Column(name = "contact_website")
    private String website;

    @Column(name = "contact_person_name")
    private String contactPersonName;

    @Column(name = "contact_person_email")
    private String contactPersonEmail;

    @Column(name = "contact_person_phone")
    private String contactPersonPhone;

    @Column(name = "webhook_url")
    private String webhookUrl;
}
