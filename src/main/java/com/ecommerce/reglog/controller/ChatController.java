package com.ecommerce.reglog.controller;

import com.ecommerce.reglog.dto.request.ChatRequest;
import com.ecommerce.reglog.dto.response.ApiResponse;
import com.ecommerce.reglog.dto.response.ChatResponse;
import com.ecommerce.reglog.security.UserPrincipal;
import com.ecommerce.reglog.service.ChatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(originPatterns = "*", allowCredentials = "true")
@Tag(name = "VASTRA AI Concierge", description = "Interactive storefront, catalog, cart, order, location, and payment assistant backed by MySQL and Hugging Face / local GGUF models")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    @Operation(summary = "Send a message or quick action to VASTRA AI")
    public ResponseEntity<ApiResponse<ChatResponse>> chat(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody ChatRequest request) {
        ChatResponse response = chatService.processChat(principal, request);
        return ResponseEntity.ok(ApiResponse.success("Response generated", response));
    }

    @GetMapping("/history")
    @Operation(summary = "Load conversation history for current user or guest session")
    public ResponseEntity<ApiResponse<List<ChatRequest.ChatHistoryTurn>>> history(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) String sessionId) {
        return ResponseEntity.ok(ApiResponse.success("History loaded", chatService.getHistory(principal, sessionId)));
    }

    @DeleteMapping("/history")
    @Operation(summary = "Clear conversation history for current user or guest session")
    public ResponseEntity<ApiResponse<Void>> clearHistory(
            @AuthenticationPrincipal UserPrincipal principal,
            @RequestParam(required = false) String sessionId) {
        chatService.clearHistory(principal, sessionId);
        return ResponseEntity.ok(ApiResponse.success("Conversation cleared"));
    }

    @GetMapping("/status")
    @Operation(summary = "Check VASTRA AI model configuration status")
    public ResponseEntity<ApiResponse<Map<String, Object>>> status() {
        return ResponseEntity.ok(ApiResponse.success("AI status loaded", chatService.getStatus()));
    }
}
