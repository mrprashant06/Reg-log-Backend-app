package com.ecommerce.reglog.service.chatbot;

import com.ecommerce.reglog.dto.response.ChatResponse.QuickAction;
import com.ecommerce.reglog.entity.Product;
import com.ecommerce.reglog.entity.PurchaseOrder;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Structured output from a controlled domain retrieval service for VASTRA AI.
 */
public record ChatbotDomainResult(
        String domainName,
        String contextFacts,
        String fallbackReply,
        List<Product> products,
        List<PurchaseOrder> orders,
        Map<String, String> paymentRefs,
        List<QuickAction> actions,
        boolean requiresConfirmation
) {
    public static ChatbotDomainResult textOnly(String domain, String context, String reply, List<QuickAction> actions) {
        return new ChatbotDomainResult(
                domain,
                context,
                reply,
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyMap(),
                actions != null ? actions : Collections.emptyList(),
                false
        );
    }
}
