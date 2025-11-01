package com.aigreentick.services.organization.config;

import com.aigreentick.services.organization.model.Organization;
import com.aigreentick.services.organization.model.OrganizationAddress;
import com.aigreentick.services.organization.model.OrganizationContact;
import com.aigreentick.services.organization.model.OrganizationEnums;
import com.aigreentick.services.organization.model.OrganizationSubscription;
import com.aigreentick.services.organization.model.OrganizationSettings;
import com.aigreentick.services.organization.repository.OrganizationRepository;
import com.aigreentick.services.superadmin.model.SuperAdmin;
import com.aigreentick.services.superadmin.repository.SuperAdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Database initializer for Organization module.
 * Creates initial data and ensures tables are properly set up.
 */
@Component
@Order(2) // Run after SuperAdmin initialization
public class OrganizationDatabaseInitializer implements CommandLineRunner {

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private SuperAdminRepository superAdminRepository;

    @Override
    public void run(String... args) throws Exception {
        initializeOrganizations();
    }

    private void initializeOrganizations() {
        // Check if organizations already exist
        if (organizationRepository.count() > 0) {
            return;
        }

        // Get the default super admin
        SuperAdmin defaultSuperAdmin = superAdminRepository.findByUsername("admin")
                .orElse(null);

        if (defaultSuperAdmin == null) {
            return; // SuperAdmin not initialized yet
        }

        // Create sample organizations
        createSampleOrganizations(defaultSuperAdmin.getId());
    }

    private void createSampleOrganizations(Long superAdminId) {
        // Sample Organization 1
        Organization org1 = new Organization();
        org1.setName("AIGreenTick Corp");
        org1.setDisplayName("AIGreenTick Corporation");
        org1.setDescription("Leading AI solutions provider for environmental sustainability");
        // Set address using embedded OrganizationAddress
        OrganizationAddress address1 = new OrganizationAddress();
        address1.setAddress("123 Green Street, Eco City, EC 12345");
        address1.setCity("Eco City");
        address1.setState("Green State");
        address1.setPostalCode("12345");
        address1.setCountryId(1L);
        org1.setAddress(address1);
        
        // Set contact using embedded OrganizationContact
        OrganizationContact contact1 = new OrganizationContact();
        contact1.setEmail("info@aigreentick.com");
        contact1.setPhone("+1-555-0123");
        contact1.setWebsite("https://www.aigreentick.com");
        contact1.setContactPersonName("John Doe");
        contact1.setContactPersonEmail("john.doe@aigreentick.com");
        contact1.setContactPersonPhone("+1-555-0124");
        org1.setContact(contact1);
        
        // Set subscription using embedded OrganizationSubscription
        OrganizationSubscription subscription1 = new OrganizationSubscription();
        subscription1.setSubscriptionPlan("ENTERPRISE");
        subscription1.setSubscriptionStatus(OrganizationEnums.SubscriptionStatus.ACTIVE);
        subscription1.setSubscriptionStartDate(LocalDateTime.now());
        subscription1.setSubscriptionEndDate(LocalDateTime.now().plusYears(1));
        subscription1.setMaxUsers(1000);
        subscription1.setMaxProjects(100);
        subscription1.setTrialEndsAt(LocalDateTime.now().plusDays(30));
        org1.setSubscription(subscription1);
        
        // Set settings using embedded OrganizationSettings
        OrganizationSettings settings1 = new OrganizationSettings();
        settings1.setTimezone("America/New_York");
        settings1.setCurrency("USD");
        settings1.setLanguage("en");
        settings1.setOnboardingCompleted(true);
        settings1.setOnboardingStep(5);
        org1.setSettings(settings1);
        org1.setIndustry("Technology");
        org1.setCompanySize(OrganizationEnums.CompanySize.LARGE);
        org1.setOrganizationType(OrganizationEnums.OrganizationType.CORPORATION);
        org1.setLegalName("AIGreenTick Corporation Inc.");
        org1.setTaxId("TAX123456789");
        org1.setRegistrationNumber("REG987654321");
        org1.setIsActive(true);
        org1.setIsVerified(true);
        org1.setVerificationDate(LocalDateTime.now());
        org1.setEmail("info@aigreentick.com");
        org1.setCreatedBySuperAdmin(superAdminId);

        organizationRepository.save(org1);

        // Sample Organization 2
        Organization org2 = new Organization();
        org2.setName("GreenTech Solutions");
        org2.setDisplayName("GreenTech Solutions LLC");
        org2.setDescription("Sustainable technology solutions for small and medium businesses");
        // Set address using embedded OrganizationAddress
        OrganizationAddress address2 = new OrganizationAddress();
        address2.setAddress("456 Eco Avenue, Green Valley, GV 67890");
        address2.setCity("Green Valley");
        address2.setState("Eco State");
        address2.setPostalCode("67890");
        address2.setCountryId(1L);
        org2.setAddress(address2);
        
        // Set contact using embedded OrganizationContact
        OrganizationContact contact2 = new OrganizationContact();
        contact2.setEmail("contact@greentechsolutions.com");
        contact2.setPhone("+1-555-0456");
        contact2.setWebsite("https://www.greentechsolutions.com");
        contact2.setContactPersonName("Jane Smith");
        contact2.setContactPersonEmail("jane.smith@greentechsolutions.com");
        contact2.setContactPersonPhone("+1-555-0457");
        org2.setContact(contact2);
        
        // Set subscription using embedded OrganizationSubscription
        OrganizationSubscription subscription2 = new OrganizationSubscription();
        subscription2.setSubscriptionPlan("PROFESSIONAL");
        subscription2.setSubscriptionStatus(OrganizationEnums.SubscriptionStatus.TRIAL);
        subscription2.setSubscriptionStartDate(LocalDateTime.now());
        subscription2.setSubscriptionEndDate(LocalDateTime.now().plusDays(30));
        subscription2.setMaxUsers(50);
        subscription2.setMaxProjects(10);
        subscription2.setTrialEndsAt(LocalDateTime.now().plusDays(15));
        org2.setSubscription(subscription2);
        
        // Set settings using embedded OrganizationSettings
        OrganizationSettings settings2 = new OrganizationSettings();
        settings2.setTimezone("America/Los_Angeles");
        settings2.setCurrency("USD");
        settings2.setLanguage("en");
        settings2.setOnboardingCompleted(false);
        settings2.setOnboardingStep(2);
        org2.setSettings(settings2);
        
        org2.setIndustry("Environmental Technology");
        org2.setCompanySize(OrganizationEnums.CompanySize.MEDIUM);
        org2.setOrganizationType(OrganizationEnums.OrganizationType.LLC);
        org2.setLegalName("GreenTech Solutions LLC");
        org2.setTaxId("TAX987654321");
        org2.setRegistrationNumber("REG123456789");
        org2.setIsActive(true);
        org2.setIsVerified(false);
        org2.setEmail("contact@greentechsolutions.com");
        org2.setCreatedBySuperAdmin(superAdminId);

        organizationRepository.save(org2);

        // Sample Organization 3
        Organization org3 = new Organization();
        org3.setName("EcoStart Inc");
        org3.setDisplayName("EcoStart Inc");
        org3.setDescription("Startup focused on carbon footprint reduction solutions");
        // Set address using embedded OrganizationAddress
        OrganizationAddress address3 = new OrganizationAddress();
        address3.setAddress("789 Startup Blvd, Innovation City, IC 13579");
        address3.setCity("Innovation City");
        address3.setState("Tech State");
        address3.setPostalCode("13579");
        address3.setCountryId(1L);
        org3.setAddress(address3);
        
        // Set contact using embedded OrganizationContact
        OrganizationContact contact3 = new OrganizationContact();
        contact3.setEmail("hello@ecostart.com");
        contact3.setPhone("+1-555-0789");
        contact3.setWebsite("https://www.ecostart.com");
        contact3.setContactPersonName("Mike Johnson");
        contact3.setContactPersonEmail("mike.johnson@ecostart.com");
        contact3.setContactPersonPhone("+1-555-0790");
        org3.setContact(contact3);
        
        // Set subscription using embedded OrganizationSubscription
        OrganizationSubscription subscription3 = new OrganizationSubscription();
        subscription3.setSubscriptionPlan("STARTER");
        subscription3.setSubscriptionStatus(OrganizationEnums.SubscriptionStatus.ACTIVE);
        subscription3.setSubscriptionStartDate(LocalDateTime.now());
        subscription3.setSubscriptionEndDate(LocalDateTime.now().plusMonths(6));
        subscription3.setMaxUsers(10);
        subscription3.setMaxProjects(5);
        subscription3.setTrialEndsAt(LocalDateTime.now().plusDays(7));
        org3.setSubscription(subscription3);
        
        // Set settings using embedded OrganizationSettings
        OrganizationSettings settings3 = new OrganizationSettings();
        settings3.setTimezone("America/Chicago");
        settings3.setCurrency("USD");
        settings3.setLanguage("en");
        settings3.setOnboardingCompleted(true);
        settings3.setOnboardingStep(4);
        org3.setSettings(settings3);
        
        org3.setIndustry("Clean Technology");
        org3.setCompanySize(OrganizationEnums.CompanySize.STARTUP);
        org3.setOrganizationType(OrganizationEnums.OrganizationType.CORPORATION);
        org3.setLegalName("EcoStart Inc");
        org3.setTaxId("TAX135792468");
        org3.setRegistrationNumber("REG246813579");
        org3.setIsActive(true);
        org3.setIsVerified(true);
        org3.setVerificationDate(LocalDateTime.now());
        org3.setEmail("hello@ecostart.com");
        org3.setCreatedBySuperAdmin(superAdminId);

        organizationRepository.save(org3);
    }
}
