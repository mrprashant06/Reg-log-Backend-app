package com.ecommerce.reglog.service.chatbot;

import com.ecommerce.reglog.dto.request.AddToCartRequest;
import com.ecommerce.reglog.dto.request.UpdateCartItemRequest;
import com.ecommerce.reglog.dto.response.CartItemResponse;
import com.ecommerce.reglog.dto.response.CartResponse;
import com.ecommerce.reglog.dto.response.ChatResponse.QuickAction;
import com.ecommerce.reglog.entity.ChatConversation;
import com.ecommerce.reglog.entity.Product;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.service.CartService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

/**
 * Controlled shopping bag retrieval & explicit-confirmation-gated cart mutations
 * delegated strictly to CartService for the authenticated customer.
 */
@Service
public class ChatbotCartService {

    private final CartService cartService;
    private final ChatbotProductService productService;
    private final ObjectMapper objectMapper;

    public ChatbotCartService(CartService cartService, ChatbotProductService productService, ObjectMapper objectMapper) {
        this.cartService = cartService;
        this.productService = productService;
        this.objectMapper = objectMapper;
    }

    public ChatbotDomainResult handleCartQuery(User customer, ChatConversation conv, String rawMessage, String action, boolean confirmed) {
        String lower = rawMessage != null ? rawMessage.toLowerCase(Locale.ENGLISH) : "";

        // Handle explicit confirmation or cancellation of a pending cart change
        if (conv != null && conv.getPendingActionType() != null && !conv.getPendingActionType().isBlank()) {
            if ("CANCEL_CART_ACTION".equals(action) || lower.matches(".*\\b(no|cancel|nevermind|stop)\\b.*")) {
                conv.setPendingActionType(null);
                conv.setPendingActionPayload(null);
                return ChatbotDomainResult.textOnly(
                        "CART",
                        "Pending cart change cancelled by customer.",
                        "No problem — I cancelled that pending bag update without changing your cart.",
                        List.of(new QuickAction("View Shopping Bag", "ROUTE", "/cart"))
                );
            }
            if (confirmed || "CONFIRM_CART_ACTION".equals(action) || lower.matches("^(yes|confirm|proceed|ok|do it)\\b.*")) {
                return executePendingCartAction(customer, conv);
            }
        }

        // General unauthenticated guidance when logged out
        if (customer == null) {
            String msg = "To add an item, open any product page, select your size & color, and tap ADD TO CART (or BUY NOW). Sign in first to view or modify your personal shopping bag.";
            return ChatbotDomainResult.textOnly(
                    "CART",
                    msg,
                    msg,
                    List.of(
                            new QuickAction("Account Login", "ROUTE", "/login"),
                            new QuickAction("Browse Collection", "ROUTE", "/products")
                    )
            );
        }

        // Check if customer wants to modify their cart (always requires confirmation first!)
        if (lower.contains("add") && (lower.contains("to cart") || lower.contains("to bag") || lower.contains("to my cart"))) {
            return prepareAddFromContext(conv, rawMessage);
        }
        if ((lower.contains("remove") || lower.contains("delete")) && (lower.contains("cart") || lower.contains("bag") || lower.contains("item"))) {
            return prepareRemoveFromCart(customer, conv, lower);
        }

        CartResponse cart = safeGetCart(customer.getId());
        String context = buildCartContext(cart);
        String reply = buildCartReply(cart, lower);

        List<QuickAction> actions = new ArrayList<>();
        actions.add(new QuickAction("Open Shopping Bag", "ROUTE", "/cart"));
        if (cart.getTotalItems() > 0) {
            actions.add(new QuickAction("Proceed to Checkout", "ROUTE", "/checkout"));
        } else {
            actions.add(new QuickAction("Browse Garments", "ROUTE", "/products"));
        }
        return ChatbotDomainResult.textOnly("CART", context, reply, actions);
    }

    private ChatbotDomainResult prepareAddFromContext(ChatConversation conv, String rawMessage) {
        List<Product> candidates = conv != null ? productService.loadProductsByCsvIds(conv.getLastProductIds()) : Collections.emptyList();
        if (candidates.isEmpty()) {
            return ChatbotDomainResult.textOnly(
                    "CART",
                    "No product previously selected to add.",
                    "Search for a product first (for example \"black shirt under 2000\"), or open any product page and tap ADD TO CART.",
                    List.of(new QuickAction("Browse Collection", "ROUTE", "/products"))
            );
        }

        Product target = candidates.get(0);
        String size = target.getVariants() != null && !target.getVariants().isEmpty()
                ? target.getVariants().get(0).getSize()
                : "M";
        String color = target.getVariants() != null && !target.getVariants().isEmpty()
                ? target.getVariants().get(0).getColor()
                : "Standard";

        try {
            Map<String, Object> payload = new LinkedHashMap<>();
            payload.put("productId", target.getId());
            payload.put("productName", target.getName());
            payload.put("selectedSize", size);
            payload.put("selectedColor", color);
            payload.put("quantity", 1);
            payload.put("price", target.getSellingPrice());
            conv.setPendingActionType("ADD_TO_CART");
            conv.setPendingActionPayload(objectMapper.writeValueAsString(payload));
        } catch (Exception ignored) {}

        String prompt = "Please confirm: add 1x " + target.getName() + " (Size " + size + ", " + color
                + ", ₹" + formatAmount(target.getSellingPrice()) + ") to your shopping bag?";
        return new ChatbotDomainResult(
                "CART_CONFIRM",
                prompt,
                prompt,
                List.of(target),
                Collections.emptyList(),
                Collections.emptyMap(),
                List.of(
                        new QuickAction("Confirm Add to Bag", "CONFIRM_CART_ACTION", "CONFIRM_CART_ACTION"),
                        new QuickAction("Cancel", "CANCEL_CART_ACTION", "CANCEL_CART_ACTION")
                ),
                true
        );
    }

    private ChatbotDomainResult prepareRemoveFromCart(User customer, ChatConversation conv, String lower) {
        CartResponse cart = safeGetCart(customer.getId());
        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            return ChatbotDomainResult.textOnly("CART", "Shopping bag is already empty.", "Your shopping bag is currently empty.", List.of(new QuickAction("Shop Now", "ROUTE", "/products")));
        }
        CartItemResponse target = cart.getItems().stream()
                .filter(i -> i.getProductName() != null && lower.contains(i.getProductName().toLowerCase(Locale.ENGLISH)))
                .findFirst()
                .orElse(cart.getItems().get(0));

        try {
            Map<String, Object> payload = Map.of(
                    "itemId", target.getId(),
                    "productName", target.getProductName()
            );
            conv.setPendingActionType("REMOVE_CART_ITEM");
            conv.setPendingActionPayload(objectMapper.writeValueAsString(payload));
        } catch (Exception ignored) {}

        String prompt = "Please confirm: remove \"" + target.getProductName() + "\" from your shopping bag?";
        return new ChatbotDomainResult(
                "CART_CONFIRM",
                prompt,
                prompt,
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyMap(),
                List.of(
                        new QuickAction("Confirm Remove", "CONFIRM_CART_ACTION", "CONFIRM_CART_ACTION"),
                        new QuickAction("Keep Item", "CANCEL_CART_ACTION", "CANCEL_CART_ACTION")
                ),
                true
        );
    }

    private ChatbotDomainResult executePendingCartAction(User customer, ChatConversation conv) {
        if (customer == null) {
            return ChatbotDomainResult.textOnly("CART", "Authentication required.", "Please sign in first to update your cart.", List.of(new QuickAction("Login", "ROUTE", "/login")));
        }

        String type = conv.getPendingActionType();
        String rawPayload = conv.getPendingActionPayload();
        conv.setPendingActionType(null);
        conv.setPendingActionPayload(null);

        try {
            JsonNode node = objectMapper.readTree(rawPayload != null ? rawPayload : "{}");
            if ("ADD_TO_CART".equals(type)) {
                AddToCartRequest req = new AddToCartRequest();
                req.setProductId(node.path("productId").asLong());
                req.setSelectedSize(node.path("selectedSize").asText("M"));
                req.setSelectedColor(node.path("selectedColor").asText("Standard"));
                req.setQuantity(Math.max(1, node.path("quantity").asInt(1)));
                CartResponse updated = cartService.addToCart(customer.getId(), req);
                String msg = "Added " + node.path("productName").asText("item") + " to your bag. Your bag now has "
                        + updated.getTotalItems() + " item(s) (Total: ₹" + formatAmount(updated.getFinalPayableAmount()) + ").";
                return ChatbotDomainResult.textOnly("CART", msg, msg, List.of(
                        new QuickAction("View Bag", "ROUTE", "/cart"),
                        new QuickAction("Checkout", "ROUTE", "/checkout")
                ));
            }
            if ("REMOVE_CART_ITEM".equals(type)) {
                CartResponse updated = cartService.removeCartItem(customer.getId(), node.path("itemId").asLong());
                String msg = "Removed " + node.path("productName").asText("item") + " from your bag. Remaining items: " + updated.getTotalItems() + ".";
                return ChatbotDomainResult.textOnly("CART", msg, msg, List.of(new QuickAction("View Bag", "ROUTE", "/cart")));
            }
            if ("UPDATE_CART_QTY".equals(type)) {
                UpdateCartItemRequest req = new UpdateCartItemRequest();
                req.setQuantity(node.path("quantity").asInt(1));
                CartResponse updated = cartService.updateCartItem(customer.getId(), node.path("itemId").asLong(), req);
                String msg = "Updated quantity. Your bag total is now ₹" + formatAmount(updated.getFinalPayableAmount()) + ".";
                return ChatbotDomainResult.textOnly("CART", msg, msg, List.of(new QuickAction("View Bag", "ROUTE", "/cart")));
            }
        } catch (Exception ex) {
            return ChatbotDomainResult.textOnly("CART", ex.getMessage(), "Unable to update your cart: " + ex.getMessage(), List.of(new QuickAction("Open Bag", "ROUTE", "/cart")));
        }

        return ChatbotDomainResult.textOnly("CART", "No cart change executed.", "Your shopping bag was not modified.", List.of(new QuickAction("Open Bag", "ROUTE", "/cart")));
    }

    private CartResponse safeGetCart(Long userId) {
        try {
            CartResponse c = cartService.getCartForUser(userId);
            return c != null ? c : new CartResponse();
        } catch (Exception ex) {
            return new CartResponse();
        }
    }

    private String buildCartReply(CartResponse cart, String lower) {
        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            return "Your shopping bag is empty. To add garments, open any product, pick your size & color, and tap ADD TO CART. Free shipping applies on orders of ₹999+.";
        }
        StringBuilder sb = new StringBuilder("Your shopping bag has ").append(cart.getTotalItems()).append(" item(s):\n");
        for (CartItemResponse item : cart.getItems().stream().limit(4).toList()) {
            sb.append("• ").append(item.getProductName())
                    .append(" (").append(item.getSelectedSize() != null ? item.getSelectedSize() : "M")
                    .append(" × ").append(item.getQuantity()).append(") — ₹").append(formatAmount(item.getSubtotal())).append("\n");
        }
        sb.append("Subtotal: ₹").append(formatAmount(cart.getSubtotal()))
                .append(" | Delivery: ").append(cart.getDeliveryCharge().compareTo(BigDecimal.ZERO) == 0 ? "FREE" : "₹" + formatAmount(cart.getDeliveryCharge()))
                .append(" | Final Total: ₹").append(formatAmount(cart.getFinalPayableAmount()));
        if (lower.contains("different") || lower.contains("why") || lower.contains("charge")) {
            sb.append("\n(Standard ₹99 shipping is added below ₹999; orders ₹999+ ship free.)");
        }
        return sb.toString();
    }

    private String buildCartContext(CartResponse cart) {
        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            return "Customer Cart: Empty (0 items). Free shipping threshold: ₹999, otherwise ₹99 shipping fee.\n";
        }
        StringBuilder sb = new StringBuilder("Customer Cart:\n");
        for (CartItemResponse item : cart.getItems()) {
            sb.append("- Item=").append(item.getProductName())
                    .append(" | Size=").append(item.getSelectedSize())
                    .append(" | Qty=").append(item.getQuantity())
                    .append(" | LineTotal=₹").append(formatAmount(item.getSubtotal())).append("\n");
        }
        sb.append("Subtotal=₹").append(formatAmount(cart.getSubtotal()))
                .append(" | Delivery=₹").append(formatAmount(cart.getDeliveryCharge()))
                .append(" | FinalPayable=₹").append(formatAmount(cart.getFinalPayableAmount())).append("\n");
        return sb.toString();
    }

    private String formatAmount(BigDecimal value) {
        if (value == null) return "0";
        return value.stripTrailingZeros().scale() <= 0
                ? String.valueOf(value.longValue())
                : value.toPlainString();
    }
}
