package com.ecommerce.reglog.service;

import com.ecommerce.reglog.dto.request.ChatRequest;
import com.ecommerce.reglog.dto.response.ChatResponse;
import com.ecommerce.reglog.security.UserPrincipal;

import java.util.Map;

public interface ChatService {

    ChatResponse processChat(UserPrincipal principal, ChatRequest request);

    Map<String, Object> getStatus();
}
