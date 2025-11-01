package com.aigreentick.services.organization.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Organization entity representing a company or organization that can be managed by SuperAdmin.
 * Each organization can have multiple users and projects associated with it.
 * This entity now uses embedded entities for better organization of related fields.
 */
@Entity
@Table(name = "organizations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 255)
    private String name;

    @Column(name = "display_name")
    private String displayName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "logo_url")
    private String logoUrl;

    @Column(name = "banner_url")
    private String bannerUrl;

    @Column(name = "industry")
    private String industry;

    @Column(name = "company_size")
    @Enumerated(EnumType.STRING)
    private OrganizationEnums.CompanySize companySize;

    @Column(name = "organization_type")
    @Enumerated(EnumType.STRING)
    private OrganizationEnums.OrganizationType organizationType;

    @Column(name = "tax_id")
    private String taxId; /// gst table diffrenet

    @Column(name = "registration_number")
    private String registrationNumber;

    @Column(name = "legal_name")
    private String legalName;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "is_verified")
    private Boolean isVerified = false;

    @Column(name = "verification_date")
    private LocalDateTime verificationDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "created_by_superadmin")
    private Long createdBySuperAdmin;

    @Column(name = "updated_by_superadmin")
    private Long updatedBySuperAdmin;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "api_key")
    @JsonIgnore
    private String apiKey;

    // Additional fields for legacy compatibility and direct access
    @Column(name = "email")
    private String email;

    // Embedded entities
    @Embedded
    private OrganizationAddress address;

    @Embedded
    private OrganizationContact contact;

    @Embedded
    private OrganizationSubscription subscription;

    @Embedded
    private OrganizationSettings settings;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (subscription != null && subscription.getTrialEndsAt() == null) {
            subscription.setTrialEndsAt(LocalDateTime.now().plusDays(30)); // 30-day trial
        }
    }
    
    // Convenience methods for accessing embedded entity fields
    public String getContactPersonName() {
        return contact != null ? contact.getContactPersonName() : null;
    }
    
    public void setContactPersonName(String contactPersonName) {
        if (contact == null) {
            contact = new OrganizationContact();
        }
        contact.setContactPersonName(contactPersonName);
    }
    
    public String getContactPersonEmail() {
        return contact != null ? contact.getContactPersonEmail() : null;
    }
    
    public void setContactPersonEmail(String contactPersonEmail) {
        if (contact == null) {
            contact = new OrganizationContact();
        }
        contact.setContactPersonEmail(contactPersonEmail);
    }
    
    public String getContactPersonPhone() {
        return contact != null ? contact.getContactPersonPhone() : null;
    }
    
    public void setContactPersonPhone(String contactPersonPhone) {
        if (contact == null) {
            contact = new OrganizationContact();
        }
        contact.setContactPersonPhone(contactPersonPhone);
    }
    
    public String getSubscriptionPlan() {
        return subscription != null ? subscription.getSubscriptionPlan() : null;
    }
    
    public void setSubscriptionPlan(String subscriptionPlan) {
        if (subscription == null) {
            subscription = new OrganizationSubscription();
        }
        subscription.setSubscriptionPlan(subscriptionPlan);
    }
    
    public OrganizationEnums.SubscriptionStatus getSubscriptionStatus() {
        return subscription != null ? subscription.getSubscriptionStatus() : null;
    }
    
    public void setSubscriptionStatus(OrganizationEnums.SubscriptionStatus subscriptionStatus) {
        if (subscription == null) {
            subscription = new OrganizationSubscription();
        }
        subscription.setSubscriptionStatus(subscriptionStatus);
    }
    
    public LocalDateTime getSubscriptionStartDate() {
        return subscription != null ? subscription.getSubscriptionStartDate() : null;
    }
    
    public void setSubscriptionStartDate(LocalDateTime subscriptionStartDate) {
        if (subscription == null) {
            subscription = new OrganizationSubscription();
        }
        subscription.setSubscriptionStartDate(subscriptionStartDate);
    }
    
    public LocalDateTime getSubscriptionEndDate() {
        return subscription != null ? subscription.getSubscriptionEndDate() : null;
    }
    
    public void setSubscriptionEndDate(LocalDateTime subscriptionEndDate) {
        if (subscription == null) {
            subscription = new OrganizationSubscription();
        }
        subscription.setSubscriptionEndDate(subscriptionEndDate);
    }
    
    public LocalDateTime getTrialEndsAt() {
        return subscription != null ? subscription.getTrialEndsAt() : null;
    }
    
    public void setTrialEndsAt(LocalDateTime trialEndsAt) {
        if (subscription == null) {
            subscription = new OrganizationSubscription();
        }
        subscription.setTrialEndsAt(trialEndsAt);
    }
    
    public LocalDateTime getLastActivity() {
        return subscription != null ? subscription.getLastActivity() : null;
    }
    
    public void setLastActivity(LocalDateTime lastActivity) {
        if (subscription == null) {
            subscription = new OrganizationSubscription();
        }
        subscription.setLastActivity(lastActivity);
    }
    
    // Convenience method for email synchronization
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
        if (contact == null) {
            contact = new OrganizationContact();
        }
        contact.setEmail(email);
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}