package com.ecommerce.reglog.service.chatbot;

import com.ecommerce.reglog.dto.response.AddressResponse;
import com.ecommerce.reglog.dto.response.ChatResponse.QuickAction;
import com.ecommerce.reglog.entity.User;
import com.ecommerce.reglog.service.AddressService;
import com.ecommerce.reglog.service.impl.PincodeLookupService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Provides PIN code delivery verification via PincodeLookupService, GPS/map address guidance,
 * and authenticated address summary (exposing only city/state/pincode tags, never full PII externally).
 */
@Service
public class ChatbotAddressService {

    private static final Pattern INDIAN_PIN_PATTERN = Pattern.compile("\\b([1-9][0-9]{5})\\b");

    private final AddressService addressService;
    private final PincodeLookupService pincodeLookupService;

    public ChatbotAddressService(AddressService addressService, PincodeLookupService pincodeLookupService) {
        this.addressService = addressService;
        this.pincodeLookupService = pincodeLookupService;
    }

    public ChatbotDomainResult handleAddressOrDeliveryQuery(User customer, String rawMessage) {
        String lower = rawMessage != null ? rawMessage.toLowerCase(Locale.ENGLISH) : "";
        StringBuilder reply = new StringBuilder();
        StringBuilder context = new StringBuilder();

        // 1. Check PIN code delivery if a 6-digit Indian PIN code is present
        Matcher pinMatch = INDIAN_PIN_PATTERN.matcher(rawMessage != null ? rawMessage : "");
        if (pinMatch.find()) {
            String pin = pinMatch.group(1);
            try {
                Map<String, Object> resolved = pincodeLookupService.lookupPincode(pin);
                String city = String.valueOf(resolved.getOrDefault("city", ""));
                String state = String.valueOf(resolved.getOrDefault("state", ""));
                String line = "Yes, we deliver across " + city + ", " + state + " (PIN " + pin + ") within 2–4 business days. Orders ₹999+ qualify for free shipping.";
                reply.append(line).append("\n");
                context.append("Verified PIN Lookup: ").append(pin).append(" -> ").append(city).append(", ").append(state).append(" (Serviceable, 2-4 business days)\n");
            } catch (Exception ex) {
                String line = "We couldn't verify PIN code " + pin + " right now. Please enter your 6-digit PIN in the Checkout or Profile address form to confirm availability.";
                reply.append(line).append("\n");
                context.append("PIN Lookup Note: ").append(pin).append(" unverified.\n");
            }
        }

        // 2. Map & current location guidance
        if (lower.contains("current location") || lower.contains("map") || lower.contains("gps") || lower.contains("location")) {
            String locHelp = "On Checkout (Delivery Address) or Profile → Delivery Destinations, tap \"Use My Current Location\" to grant GPS access, drag or search your pin on the OpenStreetMap map, and tap Confirm Location to auto-fill City, State, PIN Code, and Area.";
            reply.append(locHelp).append("\n");
            context.append("Location Map Flow: Use My Current Location -> GPS/Browser Permission -> Interactive OpenStreetMap Marker/Search -> Confirm Location.\n");
        } else if (lower.contains("add") || lower.contains("change") || lower.contains("default") || lower.contains("work") || lower.contains("address")) {
            String addrHelp = "You can add, edit, or set a Default address under Profile → Delivery Destinations or directly in Checkout Step 2. Choose Home (all day), Work (10 AM–5 PM), or Other.";
            reply.append(addrHelp).append("\n");
            context.append("Address Management: Supports Home, Work, Other types, Set as Default, and Map Coordinates.\n");
        } else if (reply.isEmpty()) {
            String pinPrompt = "Share a 6-digit PIN code (for example 560038 or 110001) to check delivery availability, or manage saved addresses in Profile / Checkout.";
            reply.append(pinPrompt).append("\n");
            context.append("Delivery across India in 2-4 business days.\n");
        }

        // 3. Authenticated user's saved addresses summary (city/type/pincode only, safe for LLM context)
        if (customer != null) {
            List<AddressResponse> addrs = safeGetAddresses(customer.getId());
            if (addrs.isEmpty()) {
                context.append("Customer Saved Addresses: None saved yet.\n");
                if (lower.contains("my address") || lower.contains("saved")) {
                    reply.append("You don't have any saved delivery addresses yet.");
                }
            } else {
                context.append("Customer Saved Addresses (non-PII summary):\n");
                if (lower.contains("my address") || lower.contains("saved") || lower.contains("default")) {
                    reply.append("Your saved delivery destinations:\n");
                }
                for (AddressResponse a : addrs) {
                    context.append("- ").append(a.getAddressType())
                            .append(a.isDefault() ? " [DEFAULT]" : "")
                            .append(": ").append(a.getCity()).append(", ").append(a.getState())
                            .append(" - ").append(a.getPostalCode()).append("\n");
                    if (lower.contains("my address") || lower.contains("saved") || lower.contains("default")) {
                        reply.append("• ").append(a.getAddressType())
                                .append(a.isDefault() ? " (Default)" : "")
                                .append(" — ").append(a.getCity()).append(", ").append(a.getState())
                                .append(" - ").append(a.getPostalCode()).append("\n");
                    }
                }
            }
        }

        List<QuickAction> actions = new ArrayList<>();
        if (customer != null) {
            actions.add(new QuickAction("Manage Addresses", "ROUTE", "/profile"));
            actions.add(new QuickAction("Go to Checkout", "ROUTE", "/checkout"));
        } else {
            actions.add(new QuickAction("Sign In", "ROUTE", "/login"));
            actions.add(new QuickAction("Browse Catalog", "ROUTE", "/products"));
        }

        return ChatbotDomainResult.textOnly("ADDRESS", context.toString(), reply.toString().trim(), actions);
    }

    private List<AddressResponse> safeGetAddresses(Long userId) {
        try {
            List<AddressResponse> list = addressService.getUserAddresses(userId);
            return list != null ? list : Collections.emptyList();
        } catch (Exception ex) {
            return Collections.emptyList();
        }
    }
}
