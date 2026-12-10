package com.ecommerce.reglog.service.chatbot;

import com.ecommerce.reglog.dto.request.ProductFilterRequest;
import com.ecommerce.reglog.dto.response.ChatResponse.QuickAction;
import com.ecommerce.reglog.entity.Category;
import com.ecommerce.reglog.entity.ChatConversation;
import com.ecommerce.reglog.entity.Product;
import com.ecommerce.reglog.entity.ProductVariant;
import com.ecommerce.reglog.enums.Gender;
import com.ecommerce.reglog.repository.CategoryRepository;
import com.ecommerce.reglog.repository.ProductRepository;
import com.ecommerce.reglog.repository.spec.ProductSpecification;
import org.hibernate.Hibernate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Retrieval-grounded catalog discovery, follow-up refinement, variant stock checking,
 * and product comparison service backed solely by live ProductRepository data.
 */
@Service
public class ChatbotProductService {

    private static final Pattern BUDGET_MAX_PATTERN = Pattern.compile(
            "(?:under|below|less\\s+than|max(?:imum)?|within|upto|up\\s+to)\\s*(?:rs\\.?|inr|₹)?\\s*([0-9][0-9,]{1,7})",
            Pattern.CASE_INSENSITIVE
    );
    private static final Pattern BUDGET_MIN_PATTERN = Pattern.compile(
            "(?:above|over|more\\s+than|min(?:imum)?|starting(?:\\s+from)?)\\s*(?:rs\\.?|inr|₹)?\\s*([0-9][0-9,]{1,7})",
            Pattern.CASE_INSENSITIVE
    );
    private static final Pattern SIZE_CONTEXT_PATTERN = Pattern.compile(
            "(?:\\b(?:size|sizes)\\s*(?:is|in|:|=)?\\s*|\\bin\\s+)(XS|S|M|L|XL|XXL|2XL|3XL|28|30|32|34|36|38|40|UK\\s*\\d{1,2}|Free\\s*Size)\\b",
            Pattern.CASE_INSENSITIVE
    );
    private static final Pattern SIZE_SUFFIX_PATTERN = Pattern.compile(
            "(?<![\\p{L}'’])(XS|S|M|L|XL|XXL|2XL|3XL)\\s+size\\b",
            Pattern.CASE_INSENSITIVE
    );
    private static final Pattern SIZE_UNAMBIGUOUS_PATTERN = Pattern.compile(
            "(?<![\\p{L}'’])(XS|XL|XXL|2XL|3XL|UK\\s*\\d{1,2}|Free\\s*Size)\\b",
            Pattern.CASE_INSENSITIVE
    );

    private static final List<String> KNOWN_COLORS = List.of(
            "black", "white", "navy", "blue", "olive", "beige", "cream", "ivory",
            "grey", "gray", "charcoal", "brown", "tan", "khaki", "green", "emerald",
            "red", "maroon", "burgundy", "pink", "blush", "gold", "silver", "indigo"
    );

    private static final Set<String> STOP_WORDS = Set.of(
            "hi", "hello", "hey", "please", "help", "me", "find", "show", "search", "for",
            "with", "the", "and", "in", "on", "of", "to", "a", "an", "any", "is", "are",
            "do", "did", "does", "you", "have", "has", "had", "got", "can", "i", "want",
            "need", "looking", "see", "buy", "vastra", "ai", "under", "below", "above",
            "over", "less", "than", "max", "within", "price", "priced", "rupees", "budget",
            "range", "rs", "inr", "what", "which", "one", "ones", "those", "these", "this",
            "that", "there", "available", "size", "sizes", "fit", "fits", "comes", "come",
            "color", "colour", "recommend", "suggest", "outfit", "product", "products",
            "clothes", "clothing", "items", "garment", "garments", "sell", "latest",
            "trending", "popular", "new", "collection", "collections", "casual", "party",
            "formal", "compare", "between", "versus", "vs", "stock", "from", "your",
            "store", "only", "just", "best", "good", "nice", "some", "more", "other",
            "else", "cheaper", "affordable", "give", "get", "work", "works"
    );

    private static final Map<String, String> CATEGORY_SYNONYMS = Map.ofEntries(
            Map.entry("shirts", "shirt"),
            Map.entry("shirt", "shirt"),
            Map.entry("tshirts", "t-shirt"),
            Map.entry("t-shirts", "t-shirt"),
            Map.entry("tees", "t-shirt"),
            Map.entry("dresses", "dress"),
            Map.entry("dress", "dress"),
            Map.entry("jeans", "jeans"),
            Map.entry("denim", "jeans"),
            Map.entry("trousers", "trouser"),
            Map.entry("pants", "trouser"),
            Map.entry("chinos", "trouser"),
            Map.entry("cargos", "cargo"),
            Map.entry("shorts", "short"),
            Map.entry("jackets", "jacket"),
            Map.entry("blazers", "blazer"),
            Map.entry("suits", "suit"),
            Map.entry("hoodies", "hoodie"),
            Map.entry("sweaters", "sweater"),
            Map.entry("kurtis", "kurti"),
            Map.entry("kurtas", "kurta"),
            Map.entry("sarees", "saree"),
            Map.entry("heels", "heel"),
            Map.entry("sneakers", "sneaker"),
            Map.entry("shoes", "shoe"),
            Map.entry("flats", "flat"),
            Map.entry("sandals", "sandal"),
            Map.entry("watches", "watch"),
            Map.entry("handbags", "handbag"),
            Map.entry("bags", "bag"),
            Map.entry("skirts", "skirt"),
            Map.entry("jumpsuits", "jumpsuit"),
            Map.entry("tops", "top"),
            Map.entry("polos", "polo"),
            Map.entry("ethnic", "ethnic")
    );

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ChatbotProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public ChatbotDomainResult handleSaleQuery(boolean authenticated) {
        List<Product> saleProducts = safeList(
                productRepository.findTop6ByIsActiveTrueAndDiscountPercentageGreaterThanOrderByDiscountPercentageDesc(0)
        );
        initializeProducts(saleProducts);

        StringBuilder reply = new StringBuilder();
        if (saleProducts.isEmpty()) {
            reply.append("There are no discounted products live at the moment. You can still browse our featured collection.");
        } else {
            reply.append("Here are the top live VASTRA sale picks right now:\n");
            for (Product p : saleProducts.stream().limit(4).toList()) {
                reply.append("• ").append(p.getName())
                        .append(" — ₹").append(formatAmount(p.getSellingPrice()))
                        .append(" (").append(p.getDiscountPercentage()).append("% OFF, MRP ₹")
                        .append(formatAmount(p.getOriginalPrice())).append(")\n");
            }
        }

        List<QuickAction> actions = new ArrayList<>();
        actions.add(new QuickAction("View All Sale Items", "ROUTE", "/products?onSale=true"));
        if (!authenticated) {
            actions.add(new QuickAction("Account Login", "ROUTE", "/login"));
        }

        return new ChatbotDomainResult(
                "SALE",
                buildProductsContext(saleProducts, "Live Discounted Products"),
                reply.toString().trim(),
                saleProducts.stream().limit(5).toList(),
                Collections.emptyList(),
                Collections.emptyMap(),
                actions,
                false
        );
    }

    public ChatbotDomainResult handleDiscoveryOrFollowUp(String rawMessage, ChatConversation conv, boolean authenticated) {
        String lower = rawMessage != null ? rawMessage.toLowerCase(Locale.ENGLISH) : "";
        boolean isCompare = lower.contains("compare") || lower.contains(" vs ") || lower.contains("difference");
        boolean isTrending = lower.contains("trending") || lower.contains("popular") || lower.contains("bestseller") || lower.contains("best seller");
        boolean isLatest = lower.contains("latest") || lower.contains("new arrival") || lower.contains("new collection") || lower.contains("just arrived");
        boolean isCatalogOverview = lower.contains("what products do you sell") || lower.contains("what do you sell") || lower.contains("categories");

        ParsedCriteria criteria = parseCriteria(rawMessage, lower);
        boolean isFollowUp = isLikelyFollowUp(lower, criteria, conv);
        boolean pureRefinementBeforeMerge = criteria.isPureRefinementOnly();

        // If user asks to compare previously shown items
        if (isCompare && conv != null && conv.getLastProductIds() != null && !conv.getLastProductIds().isBlank()) {
            List<Product> previous = loadProductsByCsvIds(conv.getLastProductIds());
            if (previous.size() >= 2) {
                return buildComparisonResult(previous, authenticated);
            }
        }

        // Carry forward conversational criteria on follow-up questions
        if (isFollowUp && conv != null) {
            criteria.mergeFromConversation(conv);
        }

        List<Product> priorProducts = isFollowUp ? loadProductsByCsvIds(conv != null ? conv.getLastProductIds() : null) : Collections.emptyList();
        List<Product> matched = findMatchingProducts(criteria, priorProducts, pureRefinementBeforeMerge, isTrending, isLatest);
        initializeProducts(matched);

        // Save active criteria & shown product IDs into conversation memory
        if (conv != null) {
            conv.setLastGender(criteria.gender);
            conv.setLastQueryTerm(criteria.searchTerm);
            conv.setLastColor(criteria.color);
            conv.setLastSize(criteria.size);
            conv.setLastMaxPrice(criteria.maxPrice);
            if (!matched.isEmpty()) {
                conv.setLastProductIds(matched.stream().map(p -> String.valueOf(p.getId())).collect(Collectors.joining(",")));
            }
        }

        if (isCompare && matched.size() >= 2) {
            return buildComparisonResult(matched, authenticated);
        }

        String context = buildDiscoveryContext(matched, isCatalogOverview, criteria);
        String fallback = buildDiscoveryReply(rawMessage, matched, isCatalogOverview, isTrending, isLatest, criteria);
        List<QuickAction> actions = buildDiscoveryActions(criteria, matched, authenticated);

        return new ChatbotDomainResult(
                "PRODUCTS",
                context,
                fallback,
                matched.stream().limit(5).toList(),
                Collections.emptyList(),
                Collections.emptyMap(),
                actions,
                false
        );
    }

    public List<Product> loadProductsByCsvIds(String csvIds) {
        if (csvIds == null || csvIds.isBlank()) return Collections.emptyList();
        List<Long> ids = Arrays.stream(csvIds.split(","))
                .map(String::trim)
                .filter(s -> s.matches("\\d+"))
                .map(Long::parseLong)
                .toList();
        if (ids.isEmpty()) return Collections.emptyList();
        List<Product> fetched = productRepository.findAllById(ids);
        initializeProducts(fetched);
        // Preserve display ordering
        Map<Long, Product> byId = fetched.stream().collect(Collectors.toMap(Product::getId, p -> p, (a, b) -> a));
        List<Product> ordered = new ArrayList<>();
        for (Long id : ids) {
            if (byId.containsKey(id)) ordered.add(byId.get(id));
        }
        return ordered;
    }

    private ChatbotDomainResult buildComparisonResult(List<Product> products, boolean authenticated) {
        List<Product> pair = products.stream().limit(3).toList();
        StringBuilder reply = new StringBuilder("Here is a side-by-side comparison from our catalog:\n\n");
        for (Product p : pair) {
            reply.append("• ").append(p.getName()).append(" (").append(p.getBrand()).append(")\n")
                    .append("  Price: ₹").append(formatAmount(p.getSellingPrice()));
            if (p.getDiscountPercentage() != null && p.getDiscountPercentage() > 0) {
                reply.append(" (").append(p.getDiscountPercentage()).append("% off)");
            }
            reply.append(" | Rating: ").append(p.getRating() != null ? p.getRating() : 4.5).append("/5\n")
                    .append("  Sizes in stock: ").append(inStockSizesLabel(p))
                    .append(" | Colors: ").append(colorsLabel(p)).append("\n");
        }
        List<QuickAction> actions = new ArrayList<>();
        for (Product p : pair.stream().limit(2).toList()) {
            actions.add(new QuickAction("View " + truncate(p.getName(), 18), "ROUTE", "/products/" + p.getId()));
        }
        return new ChatbotDomainResult(
                "PRODUCT_COMPARE",
                buildProductsContext(pair, "Comparison Candidates"),
                reply.toString().trim(),
                pair,
                Collections.emptyList(),
                Collections.emptyMap(),
                actions,
                false
        );
    }

    private List<Product> findMatchingProducts(ParsedCriteria c, List<Product> priorProducts, boolean pureRefinement, boolean isTrending, boolean isLatest) {
        // Check if refining a specific prior list first (e.g., "which one has size M?")
        if (priorProducts != null && !priorProducts.isEmpty() && pureRefinement) {
            List<Product> narrowed = priorProducts.stream()
                    .filter(p -> matchesCriteriaInMemory(p, c))
                    .toList();
            if (!narrowed.isEmpty()) {
                return narrowed;
            }
        }

        // Direct curated queries for trending / latest / featured
        if (c.isUnfiltered()) {
            if (isTrending) {
                return safeList(productRepository.findTop8ByIsActiveTrueOrderByRatingDesc()).stream().limit(5).toList();
            }
            if (isLatest) {
                return safeList(productRepository.findTop8ByIsFeaturedTrueAndIsActiveTrueOrderByCreatedAtDesc()).stream().limit(5).toList();
            }
        }

        // Full specification-backed catalog filter
        ProductFilterRequest specReq = new ProductFilterRequest();
        specReq.setGender(c.gender);
        specReq.setMaxPrice(c.maxPrice);
        specReq.setMinPrice(c.minPrice);
        if (c.color != null) specReq.setColors(List.of(c.color));
        if (c.size != null) specReq.setSizes(List.of(c.size));
        if (c.searchTerm != null && !c.searchTerm.isBlank()) specReq.setQuery(c.searchTerm);

        Sort sort = isTrending ? Sort.by(Sort.Direction.DESC, "rating") : Sort.by(Sort.Direction.DESC, "isFeatured", "createdAt");
        Pageable pageable = PageRequest.of(0, 12, sort);

        Page<Product> specPage = productRepository.findAll(ProductSpecification.build(specReq), pageable);
        List<Product> results = new ArrayList<>(
                specPage != null
                        ? specPage.getContent().stream().filter(p -> matchesCriteriaInMemory(p, c)).toList()
                        : Collections.emptyList()
        );

        // Broaden if overly strict combined color+keyword+gender returned nothing
        if (results.isEmpty() && c.color != null && c.searchTerm != null) {
            ProductFilterRequest relaxed = new ProductFilterRequest();
            relaxed.setGender(c.gender);
            relaxed.setMaxPrice(c.maxPrice);
            relaxed.setMinPrice(c.minPrice);
            relaxed.setQuery(c.searchTerm);
            Page<Product> relaxedPage = productRepository.findAll(ProductSpecification.build(relaxed), pageable);
            if (relaxedPage != null) {
                results.addAll(relaxedPage.getContent().stream()
                        .filter(p -> p.getName().toLowerCase(Locale.ENGLISH).contains(c.color)
                                || (p.getDescription() != null && p.getDescription().toLowerCase(Locale.ENGLISH).contains(c.color))
                                || hasColorInStock(p, c.color))
                        .toList());
            }
        }

        // Legacy suggestion fallback if specification mock/table returned empty on simple term
        if (results.isEmpty() && c.searchTerm != null && !c.searchTerm.isBlank()) {
            for (String token : c.searchTerm.split("\\s+")) {
                if (token.length() < 3) continue;
                for (Product p : safeList(productRepository.findTop10Suggestions(token))) {
                    if (results.stream().noneMatch(r -> Objects.equals(r.getId(), p.getId()))) {
                        results.add(p);
                    }
                }
            }
            results = results.stream().filter(p -> matchesCriteriaInMemory(p, c)).collect(Collectors.toList());
        }

        if (results.isEmpty() && c.gender != null && c.searchTerm == null && c.color == null) {
            results.addAll(safeList(productRepository.findTop8ByIsFeaturedTrueAndIsActiveTrueOrderByCreatedAtDesc())
                    .stream().filter(p -> matchesCriteriaInMemory(p, c)).toList());
        }

        if (results.isEmpty()) {
            results.addAll(safeList(productRepository.findTop6ByIsActiveTrueOrderByIsFeaturedDescRatingDesc())
                    .stream().filter(p -> matchesCriteriaInMemory(p, c)).toList());
        }

        // Enforce in-stock size check strictly when customer asked for a specific size
        if (c.size != null) {
            results = results.stream().filter(p -> hasSizeInStock(p, c.size)).toList();
        }

        return results.stream().limit(5).toList();
    }

    private boolean matchesCriteriaInMemory(Product p, ParsedCriteria c) {
        if (Boolean.FALSE.equals(p.getIsActive())) return false;
        if (c.gender != null && p.getGender() != null) {
            if (!c.gender.equalsIgnoreCase(p.getGender().name()) && p.getGender() != Gender.UNISEX) {
                return false;
            }
        }
        if (c.maxPrice != null && p.getSellingPrice() != null && p.getSellingPrice().compareTo(c.maxPrice) > 0) {
            return false;
        }
        if (c.minPrice != null && p.getSellingPrice() != null && p.getSellingPrice().compareTo(c.minPrice) < 0) {
            return false;
        }
        if (c.size != null && !hasSizeInStock(p, c.size)) {
            return false;
        }
        if (c.color != null && !hasColorInStock(p, c.color)) {
            return false;
        }
        return true;
    }

    private boolean hasSizeInStock(Product p, String requestedSize) {
        initializeProducts(List.of(p));
        if (p.getVariants() == null || p.getVariants().isEmpty()) {
            return p.getAvailableStock() != null && p.getAvailableStock() > 0;
        }
        return p.getVariants().stream().anyMatch(v ->
                v.getSize() != null
                        && v.getSize().equalsIgnoreCase(requestedSize.trim())
                        && v.getStockQuantity() != null
                        && v.getStockQuantity() > 0
        );
    }

    private boolean hasColorInStock(Product p, String requestedColor) {
        initializeProducts(List.of(p));
        String target = requestedColor.trim().toLowerCase(Locale.ENGLISH);
        boolean variantHit = p.getVariants() != null && p.getVariants().stream().anyMatch(v ->
                v.getColor() != null && v.getColor().toLowerCase(Locale.ENGLISH).contains(target)
                        && (v.getStockQuantity() == null || v.getStockQuantity() > 0)
        );
        if (variantHit) return true;
        return p.getName() != null && p.getName().toLowerCase(Locale.ENGLISH).contains(target);
    }

    private ParsedCriteria parseCriteria(String rawMessage, String lower) {
        ParsedCriteria c = new ParsedCriteria();

        if (lower.matches(".*\\b(women|womens|women's|woman|ladies|female|her)\\b.*")) {
            c.gender = "WOMEN";
        } else if (lower.matches(".*\\b(men|mens|men's|man|male|him|homme)\\b.*")) {
            c.gender = "MEN";
        } else if (lower.contains("unisex")) {
            c.gender = "UNISEX";
        }

        Matcher maxM = BUDGET_MAX_PATTERN.matcher(rawMessage != null ? rawMessage : "");
        if (maxM.find()) {
            c.maxPrice = parseDecimalSafe(maxM.group(1));
        }
        Matcher minM = BUDGET_MIN_PATTERN.matcher(rawMessage != null ? rawMessage : "");
        if (minM.find()) {
            c.minPrice = parseDecimalSafe(minM.group(1));
        }

        for (String col : KNOWN_COLORS) {
            if (lower.matches(".*\\b" + Pattern.quote(col) + "\\b.*")) {
                c.color = col;
                break;
            }
        }

        Matcher sizeM = SIZE_CONTEXT_PATTERN.matcher(rawMessage != null ? rawMessage : "");
        if (sizeM.find()) {
            c.size = sizeM.group(1).toUpperCase(Locale.ENGLISH).replaceAll("\\s+", " ").trim();
        } else {
            Matcher suffixM = SIZE_SUFFIX_PATTERN.matcher(rawMessage != null ? rawMessage : "");
            if (suffixM.find()) {
                c.size = suffixM.group(1).toUpperCase(Locale.ENGLISH).replaceAll("\\s+", " ").trim();
            } else {
                Matcher unambigM = SIZE_UNAMBIGUOUS_PATTERN.matcher(rawMessage != null ? rawMessage : "");
                if (unambigM.find()) {
                    c.size = unambigM.group(1).toUpperCase(Locale.ENGLISH).replaceAll("\\s+", " ").trim();
                }
            }
        }

        // Occasion / style enrichment -> map natural intent keywords to real garment styles
        if (lower.contains("party") || lower.contains("evening") || lower.contains("festive")) {
            c.styleNote = lower.contains("women") ? "dress blazer kurti saree" : "blazer shirt suit";
        } else if (lower.contains("casual") || lower.contains("everyday")) {
            c.styleNote = "t-shirt polo jeans linen";
        } else if (lower.contains("office") || lower.contains("formal")) {
            c.styleNote = "shirt trouser blazer suit";
        }

        String sanitizedLower = lower.replaceAll("['’]s\\b", "");
        List<String> tokens = Arrays.stream(sanitizedLower.replaceAll("[^a-z0-9\\s-]", " ").split("\\s+"))
                .map(String::trim)
                .filter(w -> w.length() >= 3)
                .filter(w -> !STOP_WORDS.contains(w))
                .filter(w -> !w.matches("\\d+"))
                .filter(w -> !w.matches("women|womens|woman|ladies|men|mens|man|homme|him|her"))
                .filter(w -> c.color == null || !w.equalsIgnoreCase(c.color))
                .filter(w -> c.size == null || !w.equalsIgnoreCase(c.size))
                .map(w -> CATEGORY_SYNONYMS.getOrDefault(w, w))
                .distinct()
                .toList();

        if (!tokens.isEmpty()) {
            c.searchTerm = String.join(" ", tokens);
        } else if (c.styleNote != null) {
            c.searchTerm = c.styleNote.split("\\s+")[0];
        }
        return c;
    }

    private boolean isLikelyFollowUp(String lower, ParsedCriteria current, ChatConversation conv) {
        if (conv == null) return false;
        boolean hasPrev = (conv.getLastQueryTerm() != null && !conv.getLastQueryTerm().isBlank())
                || (conv.getLastProductIds() != null && !conv.getLastProductIds().isBlank())
                || (conv.getLastGender() != null && !conv.getLastGender().isBlank());
        if (!hasPrev) return false;

        if (lower.contains("which one") || lower.contains("any of these") || lower.contains("those") || lower.contains("previous") || lower.contains("also show")) {
            return true;
        }
        return current.searchTerm == null && (current.maxPrice != null || current.size != null || current.color != null);
    }

    private String buildDiscoveryContext(List<Product> matched, boolean isCatalogOverview, ParsedCriteria c) {
        StringBuilder sb = new StringBuilder();
        if (isCatalogOverview) {
            List<Category> cats = safeList(categoryRepository.findByIsActiveTrueOrderByDisplayOrderAsc());
            if (!cats.isEmpty()) {
                sb.append("Active Store Categories: ")
                        .append(cats.stream().limit(18).map(Category::getName).collect(Collectors.joining(", ")))
                        .append("\n");
            }
        }
        sb.append(buildProductsContext(matched, "Retrieved Live Products"));
        if (c.size != null) sb.append("Requested Size Filter: ").append(c.size).append("\n");
        if (c.maxPrice != null) sb.append("Requested Max Budget: ₹").append(formatAmount(c.maxPrice)).append("\n");
        return sb.toString();
    }

    private String buildDiscoveryReply(String query, List<Product> matched, boolean isOverview, boolean isTrending, boolean isLatest, ParsedCriteria c) {
        if (matched.isEmpty()) {
            return "I couldn't find an active product matching all of those exact filters right now"
                    + (c.size != null ? " in Size " + c.size : "")
                    + (c.maxPrice != null ? " under ₹" + formatAmount(c.maxPrice) : "")
                    + ". Try broadening your budget or color, or explore our Men's & Women's collections.";
        }
        StringBuilder sb = new StringBuilder();
        if (isOverview) {
            sb.append("VASTRA Atelier offers curated Men's and Women's clothing, shoes, watches, accessories, and ethnic wear. Featured pieces right now:\n");
        } else if (isTrending) {
            sb.append("Here are our highest-rated trending pieces right now:\n");
        } else if (isLatest) {
            sb.append("Here are the latest arrivals in our collection:\n");
        } else {
            sb.append("Here are matching VASTRA garments from our live catalog");
            if (c.maxPrice != null) sb.append(" under ₹").append(formatAmount(c.maxPrice));
            if (c.size != null) sb.append(" with Size ").append(c.size).append(" in stock");
            sb.append(":\n");
        }
        for (Product p : matched.stream().limit(4).toList()) {
            sb.append("• ").append(p.getName())
                    .append(" (").append(p.getBrand()).append(") — ₹").append(formatAmount(p.getSellingPrice()));
            if (p.getDiscountPercentage() != null && p.getDiscountPercentage() > 0) {
                sb.append(" [").append(p.getDiscountPercentage()).append("% OFF]");
            }
            sb.append(" | Sizes: ").append(inStockSizesLabel(p))
                    .append(" | Stock: ").append(p.getAvailableStock() != null ? p.getAvailableStock() : 0)
                    .append("\n");
        }
        return sb.toString().trim();
    }

    private List<QuickAction> buildDiscoveryActions(ParsedCriteria c, List<Product> matched, boolean authenticated) {
        List<QuickAction> actions = new ArrayList<>();
        if ("WOMEN".equalsIgnoreCase(c.gender)) {
            actions.add(new QuickAction("Browse Women", "ROUTE", "/women"));
        } else if ("MEN".equalsIgnoreCase(c.gender)) {
            actions.add(new QuickAction("Browse Men", "ROUTE", "/men"));
        } else {
            actions.add(new QuickAction("Explore Catalog", "ROUTE", "/products"));
        }
        if (matched.size() >= 2) {
            actions.add(new QuickAction("Compare Top Picks", "CHAT_ACTION", "COMPARE_LAST_PRODUCTS"));
        }
        if (!authenticated) {
            actions.add(new QuickAction("Sign In", "ROUTE", "/login"));
        }
        return actions;
    }

    public String buildProductsContext(List<Product> products, String heading) {
        if (products == null || products.isEmpty()) return heading + ": None found.\n";
        StringBuilder sb = new StringBuilder(heading).append(":\n");
        for (Product p : products) {
            sb.append("- ID=").append(p.getId())
                    .append(" | Name=").append(p.getName())
                    .append(" | Brand=").append(p.getBrand())
                    .append(" | Category=").append(p.getCategory() != null ? p.getCategory().getName() : "Fashion")
                    .append(" | Gender=").append(p.getGender() != null ? p.getGender().name() : "UNISEX")
                    .append(" | Price=₹").append(formatAmount(p.getSellingPrice()))
                    .append(" | MRP=₹").append(formatAmount(p.getOriginalPrice()))
                    .append(" | Discount=").append(p.getDiscountPercentage() != null ? p.getDiscountPercentage() : 0).append("%")
                    .append(" | TotalStock=").append(p.getAvailableStock() != null ? p.getAvailableStock() : 0)
                    .append(" | SizesInStock=").append(inStockSizesLabel(p))
                    .append(" | Colors=").append(colorsLabel(p))
                    .append(" | Summary=").append(truncate(p.getDescription(), 120))
                    .append("\n");
        }
        return sb.toString();
    }

    private String inStockSizesLabel(Product p) {
        if (p.getVariants() == null || p.getVariants().isEmpty()) {
            return p.getAvailableStock() != null && p.getAvailableStock() > 0 ? "Standard" : "Out of Stock";
        }
        String joined = p.getVariants().stream()
                .filter(v -> v.getSize() != null && !v.getSize().isBlank() && (v.getStockQuantity() == null || v.getStockQuantity() > 0))
                .map(ProductVariant::getSize)
                .distinct()
                .limit(6)
                .collect(Collectors.joining(", "));
        return joined.isBlank() ? "Out of Stock" : joined;
    }

    private String colorsLabel(Product p) {
        if (p.getVariants() == null || p.getVariants().isEmpty()) return "Standard";
        String joined = p.getVariants().stream()
                .map(ProductVariant::getColor)
                .filter(col -> col != null && !col.isBlank())
                .distinct()
                .limit(4)
                .collect(Collectors.joining(", "));
        return joined.isBlank() ? "Standard" : joined;
    }

    private void initializeProducts(List<Product> products) {
        if (products == null) return;
        for (Product p : products) {
            if (p == null) continue;
            try {
                Hibernate.initialize(p.getImages());
                Hibernate.initialize(p.getVariants());
            } catch (Exception ignored) {}
        }
    }

    private <T> List<T> safeList(List<T> raw) {
        return raw != null ? raw : Collections.emptyList();
    }

    private BigDecimal parseDecimalSafe(String raw) {
        try {
            return new BigDecimal(raw.replace(",", "").trim());
        } catch (Exception e) {
            return null;
        }
    }

    private String formatAmount(BigDecimal value) {
        if (value == null) return "0";
        return value.stripTrailingZeros().scale() <= 0
                ? String.valueOf(value.longValue())
                : value.toPlainString();
    }

    private String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() > max ? s.substring(0, max) : s;
    }

    private static class ParsedCriteria {
        String gender;
        String searchTerm;
        String color;
        String size;
        BigDecimal minPrice;
        BigDecimal maxPrice;
        String styleNote;

        boolean isUnfiltered() {
            return gender == null && searchTerm == null && color == null && size == null && minPrice == null && maxPrice == null;
        }

        boolean isPureRefinementOnly() {
            return searchTerm == null && (maxPrice != null || size != null || color != null);
        }

        void mergeFromConversation(ChatConversation conv) {
            if (this.gender == null && conv.getLastGender() != null && !conv.getLastGender().isBlank()) {
                this.gender = conv.getLastGender();
            }
            if (this.searchTerm == null && conv.getLastQueryTerm() != null && !conv.getLastQueryTerm().isBlank()) {
                this.searchTerm = conv.getLastQueryTerm();
            }
            if (this.color == null && conv.getLastColor() != null && !conv.getLastColor().isBlank()) {
                this.color = conv.getLastColor();
            }
            if (this.size == null && conv.getLastSize() != null && !conv.getLastSize().isBlank()) {
                this.size = conv.getLastSize();
            }
            if (this.maxPrice == null && conv.getLastMaxPrice() != null) {
                this.maxPrice = conv.getLastMaxPrice();
            }
        }
    }
}
