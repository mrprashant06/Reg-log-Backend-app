package com.ecommerce.reglog.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.Instant;

/**
 * Non-sensitive customer payment preferences (e.g., preferred PayU mode, masked UPI handle label, or COD).
 * Raw card numbers, CVVs, and PayU credentials are strictly prohibited from storage here.
 */
@Entity
@Table(name = "customer_payment_preferences", indexes = {
    @Index(name = "idx_cust_pay_pref_user", columnList = "user_id")
})
public class CustomerPaymentPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    @Column(name = "method_type", nullable = false, length = 40)
    private String methodType; // PAYU_UPI, PAYU_NETBANKING, PAYU_ONLINE, COD

    @Column(nullable = false, length = 100)
    private String label;

    @Column(name = "masked_reference", length = 120)
    private String maskedReference; // e.g., prashant@okhdfc or "HDFC NetBanking" (never raw PAN/CVV)

    @Column(nullable = false, length = 30)
    private String provider = "PAYU";

    @Column(name = "is_default", nullable = false)
    private Boolean isDefault = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public CustomerPaymentPreference() {}

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) this.createdAt = Instant.now();
        if (this.isDefault == null) this.isDefault = false;
        if (this.provider == null) this.provider = "PAYU";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getMethodType() { return methodType; }
    public void setMethodType(String methodType) { this.methodType = methodType; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public String getMaskedReference() { return maskedReference; }
    public void setMaskedReference(String maskedReference) { this.maskedReference = maskedReference; }

    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }

    public Boolean getIsDefault() { return Boolean.TRUE.equals(isDefault); }
    public void setIsDefault(Boolean isDefault) { this.isDefault = Boolean.TRUE.equals(isDefault); }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
