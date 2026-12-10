package com.ecommerce.reglog.dto.request;

import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

public class ChatRequest {

    @Size(max = 1000, message = "Message must be under 1000 characters")
    private String message;

    @Size(max = 50)
    private String action;

    @Size(max = 80)
    private String sessionId;

    private boolean confirmed;

    private List<ChatHistoryTurn> history = new ArrayList<>();

    public ChatRequest() {}

    public ChatRequest(String message, String action) {
        this.message = message;
        this.action = action;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void setConfirmed(boolean confirmed) {
        this.confirmed = confirmed;
    }

    public List<ChatHistoryTurn> getHistory() {
        return history;
    }

    public void setHistory(List<ChatHistoryTurn> history) {
        this.history = history != null ? history : new ArrayList<>();
    }

    public static class ChatHistoryTurn {
        private String role;
        private String content;

        public ChatHistoryTurn() {}

        public ChatHistoryTurn(String role, String content) {
            this.role = role;
            this.content = content;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }
}
