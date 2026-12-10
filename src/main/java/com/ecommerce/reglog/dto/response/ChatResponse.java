package com.ecommerce.reglog.dto.response;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ChatResponse {

    private String assistantName = "VASTRA AI";
    private String greeting = "Hello! May I help you?";
    private String reply;
    private String mode = "STORE_ASSISTANT";
    private String sessionId;
    private boolean requiresConfirmation;
    private boolean authenticated;
    private String customerName;
    private List<ProductSummaryResponse> products = new ArrayList<>();
    private List<OrderResponse> orders = new ArrayList<>();
    private Map<String, String> paymentRefs = new LinkedHashMap<>();
    private List<QuickAction> actions = new ArrayList<>();

    public ChatResponse() {}

    public String getAssistantName() {
        return assistantName;
    }

    public void setAssistantName(String assistantName) {
        this.assistantName = assistantName;
    }

    public String getGreeting() {
        return greeting;
    }

    public void setGreeting(String greeting) {
        this.greeting = greeting;
    }

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public boolean isRequiresConfirmation() {
        return requiresConfirmation;
    }

    public void setRequiresConfirmation(boolean requiresConfirmation) {
        this.requiresConfirmation = requiresConfirmation;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public void setAuthenticated(boolean authenticated) {
        this.authenticated = authenticated;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<ProductSummaryResponse> getProducts() {
        return products;
    }

    public void setProducts(List<ProductSummaryResponse> products) {
        this.products = products != null ? products : new ArrayList<>();
    }

    public List<OrderResponse> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderResponse> orders) {
        this.orders = orders != null ? orders : new ArrayList<>();
    }

    public Map<String, String> getPaymentRefs() {
        return paymentRefs;
    }

    public void setPaymentRefs(Map<String, String> paymentRefs) {
        this.paymentRefs = paymentRefs != null ? paymentRefs : new LinkedHashMap<>();
    }

    public List<QuickAction> getActions() {
        return actions;
    }

    public void setActions(List<QuickAction> actions) {
        this.actions = actions != null ? actions : new ArrayList<>();
    }

    public static class QuickAction {
        private String label;
        private String type; // "ROUTE" or "CHAT_ACTION"
        private String target;

        public QuickAction() {}

        public QuickAction(String label, String type, String target) {
            this.label = label;
            this.type = type;
            this.target = target;
        }

        public String getLabel() {
            return label;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getTarget() {
            return target;
        }

        public void setTarget(String target) {
            this.target = target;
        }
    }
}
