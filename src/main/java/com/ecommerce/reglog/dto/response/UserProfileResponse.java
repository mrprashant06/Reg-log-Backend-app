package com.ecommerce.reglog.dto.response;

import com.ecommerce.reglog.enums.UserStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class UserProfileResponse {

    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String fullName;
    private String phoneNumber;
    private String phone;
    private String gender;
    private LocalDate dateOfBirth;
    private String profileImageUrl;
    private String authPreference;
    private Boolean isEmailVerified;
    private Boolean isPhoneVerified;
    private String preferredPaymentMethod;
    private Boolean marketingEmailOptIn;
    private Boolean securityAlertsOptIn;
    private UserStatus status;
    private Set<String> roles;
    private List<AddressResponse> addresses;
    private Boolean whatsappOrderUpdatesOptIn;
    private Boolean whatsappMarketingOptIn;
    private Instant lastLoginAt;
    private Instant createdAt;

    public UserProfileResponse() {}

    public UserProfileResponse(Long id, String email, String firstName, String lastName,
                               String phoneNumber, UserStatus status, Set<String> roles,
                               List<AddressResponse> addresses, Instant lastLoginAt, Instant createdAt) {
        this.id = id;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fullName = firstName + " " + lastName;
        this.phoneNumber = phoneNumber;
        this.status = status;
        this.roles = roles;
        this.addresses = addresses;
        this.lastLoginAt = lastLoginAt;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }

    public List<AddressResponse> getAddresses() {
        return addresses;
    }

    public void setAddresses(List<AddressResponse> addresses) {
        this.addresses = addresses;
    }

    public Instant getLastLoginAt() {
        return lastLoginAt;
    }

    public void setLastLoginAt(Instant lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getWhatsappOrderUpdatesOptIn() {
        return whatsappOrderUpdatesOptIn;
    }

    public void setWhatsappOrderUpdatesOptIn(Boolean whatsappOrderUpdatesOptIn) {
        this.whatsappOrderUpdatesOptIn = whatsappOrderUpdatesOptIn;
    }

    public Boolean getWhatsappMarketingOptIn() {
        return whatsappMarketingOptIn;
    }

    public void setWhatsappMarketingOptIn(Boolean whatsappMarketingOptIn) {
        this.whatsappMarketingOptIn = whatsappMarketingOptIn;
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    public String getAuthPreference() { return authPreference; }
    public void setAuthPreference(String authPreference) { this.authPreference = authPreference; }

    public Boolean getIsEmailVerified() { return isEmailVerified; }
    public void setIsEmailVerified(Boolean isEmailVerified) { this.isEmailVerified = isEmailVerified; }

    public Boolean getIsPhoneVerified() { return isPhoneVerified; }
    public void setIsPhoneVerified(Boolean isPhoneVerified) { this.isPhoneVerified = isPhoneVerified; }

    public String getPreferredPaymentMethod() { return preferredPaymentMethod; }
    public void setPreferredPaymentMethod(String preferredPaymentMethod) { this.preferredPaymentMethod = preferredPaymentMethod; }

    public Boolean getMarketingEmailOptIn() { return marketingEmailOptIn; }
    public void setMarketingEmailOptIn(Boolean marketingEmailOptIn) { this.marketingEmailOptIn = marketingEmailOptIn; }

    public Boolean getSecurityAlertsOptIn() { return securityAlertsOptIn; }
    public void setSecurityAlertsOptIn(Boolean securityAlertsOptIn) { this.securityAlertsOptIn = securityAlertsOptIn; }
}
