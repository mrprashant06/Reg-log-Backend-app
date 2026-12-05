package com.ecommerce.reglog.dto.request;

public class NotificationPreferencesRequest {

    private Boolean whatsappOrderUpdatesOptIn;
    private Boolean whatsappMarketingOptIn;

    public NotificationPreferencesRequest() {}

    public Boolean getWhatsappOrderUpdatesOptIn() { return whatsappOrderUpdatesOptIn; }
    public void setWhatsappOrderUpdatesOptIn(Boolean whatsappOrderUpdatesOptIn) {
        this.whatsappOrderUpdatesOptIn = whatsappOrderUpdatesOptIn;
    }

    public Boolean getWhatsappMarketingOptIn() { return whatsappMarketingOptIn; }
    public void setWhatsappMarketingOptIn(Boolean whatsappMarketingOptIn) {
        this.whatsappMarketingOptIn = whatsappMarketingOptIn;
    }
}
