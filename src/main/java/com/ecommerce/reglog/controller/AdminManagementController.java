package com.ecommerce.reglog.controller;

import com.ecommerce.reglog.dto.response.ApiResponse;
import com.ecommerce.reglog.entity.*;
import com.ecommerce.reglog.enums.Gender;
import com.ecommerce.reglog.enums.OrderStatus;
import com.ecommerce.reglog.enums.PaymentMethod;
import com.ecommerce.reglog.enums.PaymentStatus;
import com.ecommerce.reglog.repository.*;
import com.ecommerce.reglog.service.AdminMetricsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ADMIN') or hasRole('ADMIN')")
@Tag(name = "Enterprise Admin Management", description = "100% Database-backed enterprise catalog, inventory, CRM, financial P&L, promotions, reports, and settings")
public class AdminManagementController {

    private static final DateTimeFormatter MONTH_FMT = DateTimeFormatter.ofPattern("MMM yyyy", Locale.ENGLISH);

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final PaymentRepository paymentRepository;
    private final ProductImageRepository imageRepository;
    private final ProductVariantRepository variantRepository;
    private final AdminExpenseRepository expenseRepository;
    private final AdminPromotionRepository promotionRepository;
    private final AdminCollectionRepository collectionRepository;
    private final AdminStockMovementRepository stockMovementRepository;
    private final AdminSettingRepository settingRepository;
    private final AdminMetricsService metricsService;

    public AdminManagementController(ProductRepository productRepository,
                                     CategoryRepository categoryRepository,
                                     OrderRepository orderRepository,
                                     UserRepository userRepository,
                                     PaymentRepository paymentRepository,
                                     ProductImageRepository imageRepository,
                                     ProductVariantRepository variantRepository,
                                     AdminExpenseRepository expenseRepository,
                                     AdminPromotionRepository promotionRepository,
                                     AdminCollectionRepository collectionRepository,
                                     AdminStockMovementRepository stockMovementRepository,
                                     AdminSettingRepository settingRepository,
                                     AdminMetricsService metricsService) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.paymentRepository = paymentRepository;
        this.imageRepository = imageRepository;
        this.variantRepository = variantRepository;
        this.expenseRepository = expenseRepository;
        this.promotionRepository = promotionRepository;
        this.collectionRepository = collectionRepository;
        this.stockMovementRepository = stockMovementRepository;
        this.settingRepository = settingRepository;
        this.metricsService = metricsService;
    }

    // ==========================================
    // 1. PRODUCT & CATALOG MANAGEMENT (CRUD)
    // ==========================================

    @GetMapping("/products/detail/{id}")
    @Operation(summary = "Get Full Product Detail for Admin Edit")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getProductDetail(@PathVariable Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        Map<String, Object> data = new HashMap<>();
        data.put("id", p.getId());
        data.put("name", p.getName());
        data.put("slug", p.getSlug());
        data.put("description", p.getDescription());
        data.put("brand", p.getBrand());
        data.put("categoryId", p.getCategory() != null ? p.getCategory().getId() : null);
        data.put("categoryName", p.getCategory() != null ? p.getCategory().getName() : "");
        data.put("originalPrice", p.getOriginalPrice());
        data.put("sellingPrice", p.getSellingPrice());
        data.put("costPrice", p.getCostPrice() != null ? p.getCostPrice() : BigDecimal.ZERO);
        data.put("availableStock", p.getAvailableStock());
        data.put("gender", p.getGender() != null ? p.getGender().name() : "UNISEX");
        data.put("isFeatured", p.getIsFeatured());
        data.put("isActive", p.getIsActive());

        List<String> images = new ArrayList<>();
        for (ProductImage img : imageRepository.findByProductIdOrderByDisplayOrderAsc(p.getId())) {
            images.add(img.getImageUrl());
        }
        data.put("images", images);

        List<Map<String, Object>> variants = new ArrayList<>();
        if (p.getVariants() != null) {
            for (ProductVariant v : p.getVariants()) {
                Map<String, Object> vm = new HashMap<>();
                vm.put("id", v.getId());
                vm.put("size", v.getSize());
                vm.put("color", v.getColor());
                vm.put("sku", v.getSku());
                vm.put("stockQuantity", v.getStockQuantity());
                variants.add(vm);
            }
        }
        data.put("variants", variants);

        return ResponseEntity.ok(ApiResponse.success("Product details retrieved", data));
    }

    @PostMapping("/products")
    @Transactional
    @Operation(summary = "Create New Garment with Variants & Multiple Images")
    public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody Map<String, Object> payload) {
        String name = (String) payload.get("name");
        String brand = payload.get("brand") != null ? (String) payload.get("brand") : "VASTRA";
        String description = payload.get("description") != null ? (String) payload.get("description") : "Contemporary sartorial garment crafted from curated natural textiles.";
        BigDecimal sellingPrice = new BigDecimal(payload.get("sellingPrice").toString());
        BigDecimal originalPrice = payload.get("originalPrice") != null
                ? new BigDecimal(payload.get("originalPrice").toString())
                : sellingPrice;
        BigDecimal costPrice = payload.get("costPrice") != null
                ? new BigDecimal(payload.get("costPrice").toString())
                : sellingPrice.multiply(new BigDecimal("0.55"));
        int availableStock = payload.get("availableStock") != null
                ? Integer.parseInt(payload.get("availableStock").toString())
                : 25;
        String genderStr = payload.get("gender") != null ? (String) payload.get("gender") : "UNISEX";
        Boolean isFeatured = payload.get("isFeatured") != null ? (Boolean) payload.get("isFeatured") : false;

        Long categoryId = payload.get("categoryId") != null
                ? Long.parseLong(payload.get("categoryId").toString())
                : null;
        Category category = null;
        if (categoryId != null) {
            category = categoryRepository.findById(categoryId).orElse(null);
        }
        if (category == null) {
            category = categoryRepository.findAll().stream().findFirst().orElseGet(() -> {
                Category c = new Category("Atelier Garments", "atelier-garments", "Designer garments", "", 1);
                return categoryRepository.save(c);
            });
        }

        Product product = new Product();
        product.setName(name);
        product.setBrand(brand);
        product.setDescription(description);
        product.setOriginalPrice(originalPrice);
        product.setSellingPrice(sellingPrice);
        product.setCostPrice(costPrice);
        product.setAvailableStock(availableStock);
        product.setCategory(category);
        product.setIsFeatured(isFeatured);
        product.setIsActive(true);
        try {
            product.setGender(Gender.valueOf(genderStr.toUpperCase()));
        } catch (Exception e) {
            product.setGender(Gender.UNISEX);
        }

        String baseSlug = name.toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
        product.setSlug(baseSlug + "-" + System.currentTimeMillis() % 10000);

        Product savedProduct = productRepository.save(product);

        Object imagesObj = payload.get("images");
        if (imagesObj instanceof List<?> imgList) {
            int order = 0;
            for (Object item : imgList) {
                if (item instanceof String str && !str.isBlank()) {
                    imageRepository.save(new ProductImage(savedProduct, str, order == 0, order));
                    order++;
                }
            }
        }

        Object variantsObj = payload.get("variants");
        if (variantsObj instanceof List<?> vList && !vList.isEmpty()) {
            for (Object vItem : vList) {
                if (vItem instanceof Map<?, ?> vm) {
                    String size = vm.get("size") != null ? vm.get("size").toString() : "M";
                    String color = vm.get("color") != null ? vm.get("color").toString() : "Black";
                    int qty = vm.get("stockQuantity") != null ? Integer.parseInt(vm.get("stockQuantity").toString()) : 10;
                    ProductVariant variant = new ProductVariant(savedProduct, size, color, "#111111", qty);
                    variant.setSku("VAS-" + savedProduct.getId() + "-" + size.toUpperCase());
                    variantRepository.save(variant);
                }
            }
        } else {
            String[] defaultSizes = {"S", "M", "L", "XL"};
            int perSize = Math.max(1, availableStock / 4);
            for (String s : defaultSizes) {
                ProductVariant variant = new ProductVariant(savedProduct, s, "Black", "#111111", perSize);
                variant.setSku("VAS-" + savedProduct.getId() + "-" + s);
                variantRepository.save(variant);
            }
        }

        persistStockMovement(savedProduct.getId(), savedProduct.getName(), "INITIAL_CATALOG_ENTRY", availableStock, availableStock, "Catalog introduction");

        return ResponseEntity.ok(ApiResponse.success("Garment created successfully", savedProduct));
    }

    @PutMapping("/products/{id}")
    @Transactional
    @Operation(summary = "Update Existing Product")
    public ResponseEntity<ApiResponse<Product>> updateProduct(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        if (payload.containsKey("name")) product.setName((String) payload.get("name"));
        if (payload.containsKey("brand")) product.setBrand((String) payload.get("brand"));
        if (payload.containsKey("description")) product.setDescription((String) payload.get("description"));
        if (payload.containsKey("sellingPrice")) product.setSellingPrice(new BigDecimal(payload.get("sellingPrice").toString()));
        if (payload.containsKey("originalPrice")) product.setOriginalPrice(new BigDecimal(payload.get("originalPrice").toString()));
        if (payload.containsKey("costPrice")) product.setCostPrice(new BigDecimal(payload.get("costPrice").toString()));
        if (payload.containsKey("availableStock")) {
            int oldStock = product.getAvailableStock();
            int newStock = Integer.parseInt(payload.get("availableStock").toString());
            product.setAvailableStock(newStock);
            if (oldStock != newStock) {
                persistStockMovement(product.getId(), product.getName(), "STOCK_UPDATE", newStock - oldStock, newStock, "Manual admin inventory update");
            }
        }
        if (payload.containsKey("isFeatured")) product.setIsFeatured((Boolean) payload.get("isFeatured"));
        if (payload.containsKey("isActive")) product.setIsActive((Boolean) payload.get("isActive"));

        if (payload.containsKey("categoryId") && payload.get("categoryId") != null) {
            Long catId = Long.parseLong(payload.get("categoryId").toString());
            categoryRepository.findById(catId).ifPresent(product::setCategory);
        }

        if (payload.containsKey("images") && payload.get("images") instanceof List<?> imgList) {
            List<ProductImage> existing = imageRepository.findByProductIdOrderByDisplayOrderAsc(product.getId());
            imageRepository.deleteAll(existing);
            int order = 0;
            for (Object item : imgList) {
                if (item instanceof String str && !str.isBlank()) {
                    imageRepository.save(new ProductImage(product, str.trim(), order == 0, order));
                    order++;
                }
            }
        }

        Product saved = productRepository.save(product);
        return ResponseEntity.ok(ApiResponse.success("Product updated successfully", saved));
    }

    @DeleteMapping("/products/{id}")
    @Transactional
    @Operation(summary = "Delete Product")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        productRepository.delete(product);
        return ResponseEntity.ok(ApiResponse.success("Product deleted successfully", null));
    }

    @PatchMapping("/products/{id}/status")
    @Operation(summary = "Toggle Product Active / Inactive Status")
    public ResponseEntity<ApiResponse<Boolean>> toggleProductStatus(@PathVariable Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        product.setIsActive(!Boolean.TRUE.equals(product.getIsActive()));
        productRepository.save(product);
        return ResponseEntity.ok(ApiResponse.success("Status updated", product.getIsActive()));
    }

    // ==========================================
    // 2. INVENTORY & WAREHOUSE MOVEMENTS
    // ==========================================

    @GetMapping("/inventory/summary")
    @Operation(summary = "Warehouse Valuation & Low Stock Analytics")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getInventorySummary() {
        List<Product> products = productRepository.findAll();

        long totalSkus = products.size();
        long totalUnits = 0;
        BigDecimal totalValuationCost = BigDecimal.ZERO;
        BigDecimal totalValuationRetail = BigDecimal.ZERO;
        long lowStockCount = 0;
        long outOfStockCount = 0;
        long healthySkuCount = 0;

        Map<String, Integer> rawUnitsByCat = new HashMap<>();
        Map<String, BigDecimal> rawRetailByCat = new HashMap<>();
        Map<String, BigDecimal> rawCostByCat = new HashMap<>();
        Map<String, Integer> rawSkusByCat = new HashMap<>();

        for (Product p : products) {
            int stock = p.getAvailableStock() != null ? p.getAvailableStock() : 0;
            totalUnits += stock;

            BigDecimal cost = (p.getCostPrice() != null && p.getCostPrice().compareTo(BigDecimal.ZERO) > 0)
                    ? p.getCostPrice()
                    : (p.getSellingPrice() != null ? p.getSellingPrice().multiply(new BigDecimal("0.55")) : BigDecimal.ZERO);
            BigDecimal retail = p.getSellingPrice() != null ? p.getSellingPrice() : BigDecimal.ZERO;

            BigDecimal lineCost = cost.multiply(BigDecimal.valueOf(stock));
            BigDecimal lineRetail = retail.multiply(BigDecimal.valueOf(stock));
            totalValuationCost = totalValuationCost.add(lineCost);
            totalValuationRetail = totalValuationRetail.add(lineRetail);

            if (stock == 0) outOfStockCount++;
            else if (stock <= 5) lowStockCount++;
            else healthySkuCount++;

            String catLabel = formatCategoryLabel(p.getCategory());
            rawUnitsByCat.put(catLabel, rawUnitsByCat.getOrDefault(catLabel, 0) + stock);
            rawRetailByCat.put(catLabel, rawRetailByCat.getOrDefault(catLabel, BigDecimal.ZERO).add(lineRetail));
            rawCostByCat.put(catLabel, rawCostByCat.getOrDefault(catLabel, BigDecimal.ZERO).add(lineCost));
            rawSkusByCat.put(catLabel, rawSkusByCat.getOrDefault(catLabel, 0) + 1);
        }

        // Arrange categories strictly descending by warehouse units
        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(rawUnitsByCat.entrySet());
        sortedEntries.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        Map<String, Integer> stockByCategory = new LinkedHashMap<>();
        List<Map<String, Object>> categoryBreakdown = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : sortedEntries) {
            String name = entry.getKey();
            int units = entry.getValue();
            stockByCategory.put(name, units);

            Map<String, Object> catRow = new LinkedHashMap<>();
            catRow.put("name", name);
            catRow.put("units", units);
            catRow.put("skuCount", rawSkusByCat.getOrDefault(name, 0));
            catRow.put("retailValuation", rawRetailByCat.getOrDefault(name, BigDecimal.ZERO).setScale(0, RoundingMode.HALF_UP));
            catRow.put("costValuation", rawCostByCat.getOrDefault(name, BigDecimal.ZERO).setScale(0, RoundingMode.HALF_UP));
            categoryBreakdown.add(catRow);
        }

        double stockHealthPercent = totalSkus > 0
                ? BigDecimal.valueOf(healthySkuCount * 100.0 / totalSkus).setScale(1, RoundingMode.HALF_UP).doubleValue()
                : 100.0;

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalSkus", totalSkus);
        summary.put("totalUnits", totalUnits);
        summary.put("healthySkuCount", healthySkuCount);
        summary.put("lowStockCount", lowStockCount);
        summary.put("outOfStockCount", outOfStockCount);
        summary.put("stockHealthPercent", stockHealthPercent);
        summary.put("categoryCount", categoryRepository.count());
        summary.put("totalValuationCost", totalValuationCost);
        summary.put("totalValuationRetail", totalValuationRetail);
        summary.put("potentialProfit", totalValuationRetail.subtract(totalValuationCost));
        summary.put("stockByCategory", stockByCategory);
        summary.put("categoryBreakdown", categoryBreakdown);

        return ResponseEntity.ok(ApiResponse.success("Inventory summary fetched", summary));
    }

    @PostMapping("/inventory/adjust")
    @Transactional
    @Operation(summary = "Adjust Stock with Audit Reason")
    public ResponseEntity<ApiResponse<Map<String, Object>>> adjustStock(@RequestBody Map<String, Object> payload) {
        Long productId = Long.parseLong(payload.get("productId").toString());
        int adjustment = Integer.parseInt(payload.get("adjustment").toString());
        String reason = payload.get("reason") != null ? (String) payload.get("reason") : "Manual adjustment";

        Product p = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        int oldStock = p.getAvailableStock();
        int newStock = Math.max(0, oldStock + adjustment);
        p.setAvailableStock(newStock);
        productRepository.save(p);

        AdminStockMovement saved = persistStockMovement(
                p.getId(), p.getName(), adjustment >= 0 ? "RESTOCK" : "WRITE_OFF", adjustment, newStock, reason
        );

        return ResponseEntity.ok(ApiResponse.success("Stock adjusted successfully", toMovementMap(saved)));
    }

    @GetMapping("/inventory/movements")
    @Operation(summary = "Real Database Warehouse Stock Movements")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getStockMovements() {
        List<Map<String, Object>> combined = new ArrayList<>();

        for (AdminStockMovement m : stockMovementRepository.findTop50ByOrderByCreatedAtDesc()) {
            combined.add(toMovementMap(m));
        }

        // Also derive genuine order fulfillment stock deductions / cancellations from real purchase orders
        Page<PurchaseOrder> recentOrders = orderRepository.findAll(PageRequest.of(0, 25, Sort.by(Sort.Direction.DESC, "createdAt")));
        for (PurchaseOrder o : recentOrders.getContent()) {
            if (o.getItems() == null) continue;
            for (OrderItem item : o.getItems()) {
                int qty = item.getQuantity() != null ? item.getQuantity() : 1;
                boolean cancelled = o.getOrderStatus() == OrderStatus.CANCELLED;
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("productId", item.getProduct() != null ? item.getProduct().getId() : 0L);
                row.put("productName", item.getProductName());
                row.put("action", cancelled ? "CANCEL_RESTOCK" : "ORDER_DISPATCH");
                row.put("quantityChanged", cancelled ? qty : -qty);
                row.put("newStock", item.getProduct() != null ? item.getProduct().getAvailableStock() : 0);
                row.put("reason", (cancelled ? "Cancelled order restore " : "Customer order ") + "#" + o.getOrderNumber());
                row.put("timestamp", (cancelled && o.getCancelledAt() != null ? o.getCancelledAt() : o.getCreatedAt()).toString());
                combined.add(row);
            }
        }

        combined.sort((a, b) -> String.valueOf(b.get("timestamp")).compareTo(String.valueOf(a.get("timestamp"))));
        if (combined.size() > 50) {
            combined = new ArrayList<>(combined.subList(0, 50));
        }

        return ResponseEntity.ok(ApiResponse.success("Movements fetched", combined));
    }

    // ==========================================
    // 3. ADVANCED SALES & PROFIT ANALYTICS
    // ==========================================

    @GetMapping("/analytics/sales")
    @Operation(summary = "Time-Filtered Sales Analytics with Real DB Charts")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getSalesAnalytics(
            @RequestParam(defaultValue = "30d") String range) {

        List<PurchaseOrder> allOrders = orderRepository.findAll(Sort.by(Sort.Direction.ASC, "createdAt"));
        List<AdminExpense> allExpenses = expenseRepository.findAll();

        List<PurchaseOrder> filtered = metricsService.filterOrdersByRange(allOrders, range);
        List<PurchaseOrder> prev = metricsService.filterPreviousPeriodOrders(allOrders, range);

        AdminMetricsService.OrderFinancialSummary currSum = metricsService.summarizeOrders(filtered);
        AdminMetricsService.OrderFinancialSummary prevSum = metricsService.summarizeOrders(prev);

        List<Map<String, Object>> chartPoints = metricsService.buildChronologicalSeries(filtered, allExpenses, range);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("grossSales", currSum.billedRevenue());
        result.put("discounts", currSum.catalogSavings());
        result.put("netSales", currSum.billedRevenue());
        result.put("totalOrders", currSum.totalOrders());
        result.put("activeOrders", currSum.activeOrders());
        result.put("completedOrders", currSum.completedOrders());
        result.put("cancelledOrders", currSum.cancelledOrders());
        result.put("unitsSold", currSum.unitsSold());
        result.put("averageOrderValue", currSum.averageOrderValue());
        result.put("growthPercent", metricsService.computeDeltaPercent(currSum.billedRevenue(), prevSum.billedRevenue()));
        result.put("chartData", chartPoints);

        return ResponseEntity.ok(ApiResponse.success("Sales analytics fetched", result));
    }

    @GetMapping("/analytics/profit")
    @Operation(summary = "P&L Financial Statement (Real DB Revenue, COGS, OpEx, Net Margin)")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getProfitAnalytics() {
        List<PurchaseOrder> allOrders = orderRepository.findAll();
        List<AdminExpense> allExpenses = expenseRepository.findAll();

        AdminMetricsService.OrderFinancialSummary sum = metricsService.summarizeOrders(allOrders);
        BigDecimal totalExpenses = metricsService.sumExpensesInRange(allExpenses, "all");

        BigDecimal billedSales = sum.billedRevenue();
        BigDecimal catalogValuePreMarkdown = billedSales.add(sum.catalogSavings());
        BigDecimal cogs = sum.cogs();
        BigDecimal grossProfit = sum.grossProfit();
        BigDecimal netOperatingProfit = grossProfit.subtract(totalExpenses);

        double grossMarginPercent = billedSales.compareTo(BigDecimal.ZERO) > 0
                ? grossProfit.multiply(BigDecimal.valueOf(100)).divide(billedSales, 1, RoundingMode.HALF_UP).doubleValue()
                : 0.0;
        double netMarginPercent = billedSales.compareTo(BigDecimal.ZERO) > 0
                ? netOperatingProfit.multiply(BigDecimal.valueOf(100)).divide(billedSales, 1, RoundingMode.HALF_UP).doubleValue()
                : 0.0;

        Map<String, Object> pnl = new LinkedHashMap<>();
        pnl.put("grossRevenue", billedSales);
        pnl.put("catalogListValue", catalogValuePreMarkdown);
        pnl.put("discounts", sum.catalogSavings());
        pnl.put("netSales", billedSales);
        pnl.put("cogs", cogs);
        pnl.put("grossProfit", grossProfit);
        pnl.put("grossMarginPercent", grossMarginPercent);
        pnl.put("operatingExpenses", totalExpenses);
        pnl.put("netOperatingProfit", netOperatingProfit);
        pnl.put("netMarginPercent", netMarginPercent);

        return ResponseEntity.ok(ApiResponse.success("P&L statement generated", pnl));
    }

    // ==========================================
    // 4. OPERATIONAL EXPENSES MANAGEMENT (MySQL)
    // ==========================================

    @GetMapping("/expenses")
    @Operation(summary = "List Operating Expenses")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getExpenses() {
        List<Map<String, Object>> out = new ArrayList<>();
        for (AdminExpense exp : expenseRepository.findAllByOrderByExpenseDateDescCreatedAtDesc()) {
            out.add(toExpenseMap(exp));
        }
        return ResponseEntity.ok(ApiResponse.success("Expenses fetched", out));
    }

    @PostMapping("/expenses")
    @Operation(summary = "Record New Expense")
    public ResponseEntity<ApiResponse<Map<String, Object>>> addExpense(@RequestBody Map<String, Object> payload) {
        AdminExpense exp = new AdminExpense();
        exp.setCategory(payload.get("category") != null ? payload.get("category").toString().toUpperCase(Locale.ROOT) : "OPERATIONS");
        exp.setTitle(String.valueOf(payload.get("title")));
        exp.setAmount(new BigDecimal(payload.get("amount").toString()));
        exp.setExpenseDate(payload.get("date") != null && !payload.get("date").toString().isBlank()
                ? LocalDate.parse(payload.get("date").toString())
                : LocalDate.now());
        exp.setNotes(payload.get("notes") != null ? payload.get("notes").toString() : "");
        AdminExpense saved = expenseRepository.save(exp);
        return ResponseEntity.ok(ApiResponse.success("Expense recorded", toExpenseMap(saved)));
    }

    @DeleteMapping("/expenses/{id}")
    @Operation(summary = "Delete Expense Record")
    public ResponseEntity<ApiResponse<Void>> deleteExpense(@PathVariable Long id) {
        expenseRepository.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success("Expense removed", null));
    }

    // ==========================================
    // 5. CRM & CUSTOMER DIRECTORY
    // ==========================================

    @GetMapping("/customers")
    @Operation(summary = "Customer CRM Directory with Real Spend & Tiers")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size,
            @RequestParam(required = false) String search) {

        Page<User> userPage = userRepository.findAll(
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"))
        );

        List<PurchaseOrder> allOrders = orderRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
        Map<Long, List<PurchaseOrder>> userOrdersMap = new HashMap<>();
        for (PurchaseOrder o : allOrders) {
            if (o.getUser() != null) {
                userOrdersMap.computeIfAbsent(o.getUser().getId(), k -> new ArrayList<>()).add(o);
            }
        }

        List<Map<String, Object>> customerList = new ArrayList<>();
        String q = search != null ? search.trim().toLowerCase(Locale.ROOT) : "";
        for (User u : userPage.getContent()) {
            if (!q.isEmpty()) {
                boolean match = (u.getFullName() != null && u.getFullName().toLowerCase(Locale.ROOT).contains(q))
                        || (u.getEmail() != null && u.getEmail().toLowerCase(Locale.ROOT).contains(q))
                        || (u.getPhone() != null && u.getPhone().contains(q));
                if (!match) continue;
            }

            Map<String, Object> cm = new LinkedHashMap<>();
            cm.put("id", u.getId());
            cm.put("fullName", u.getFullName());
            cm.put("email", u.getEmail());
            cm.put("phone", u.getPhone());
            cm.put("createdAt", u.getCreatedAt());
            cm.put("status", u.getStatus() != null ? u.getStatus().name() : "ACTIVE");

            List<PurchaseOrder> orders = userOrdersMap.getOrDefault(u.getId(), Collections.emptyList());
            int orderCount = orders.size();
            BigDecimal totalSpend = BigDecimal.ZERO;
            String lastOrderDate = null;

            for (PurchaseOrder po : orders) {
                if (po.getOrderStatus() != OrderStatus.CANCELLED && po.getOrderStatus() != OrderStatus.RETURNED) {
                    totalSpend = totalSpend.add(po.getTotalAmount() != null ? po.getTotalAmount() : BigDecimal.ZERO);
                }
                if (lastOrderDate == null && po.getCreatedAt() != null) {
                    lastOrderDate = po.getCreatedAt().toString();
                }
            }

            cm.put("orderCount", orderCount);
            cm.put("totalSpend", totalSpend);
            cm.put("lastOrderDate", lastOrderDate);

            String tier = "NEW";
            if (totalSpend.compareTo(new BigDecimal("25000")) >= 0) {
                tier = "VIP";
            } else if (orderCount > 1) {
                tier = "REPEAT";
            } else if (orderCount == 0) {
                tier = "PROSPECT";
            }
            cm.put("tier", tier);

            customerList.add(cm);
        }

        // Arrange buyers highest LTV first, then newest joiners
        customerList.sort((a, b) -> {
            int cmp = ((BigDecimal) b.get("totalSpend")).compareTo((BigDecimal) a.get("totalSpend"));
            if (cmp != 0) return cmp;
            return Integer.compare((Integer) b.get("orderCount"), (Integer) a.get("orderCount"));
        });

        Map<String, Object> result = new HashMap<>();
        result.put("content", customerList);
        result.put("totalElements", userPage.getTotalElements());
        result.put("totalPages", userPage.getTotalPages());

        return ResponseEntity.ok(ApiResponse.success("Customers fetched", result));
    }

    // ==========================================
    // 6. FASHION COLLECTIONS MANAGEMENT (DB + Real Catalog Categories)
    // ==========================================

    @GetMapping("/collections")
    @Operation(summary = "Fashion Collections Derived from Catalog Categories & Admin Campaigns")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getCollections() {
        List<Map<String, Object>> out = new ArrayList<>();

        for (AdminCollection col : collectionRepository.findAllByOrderByCreatedAtDesc()) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", col.getId());
            m.put("name", col.getName());
            m.put("season", col.getSeason());
            m.put("description", col.getDescription());
            m.put("bannerUrl", col.getBannerUrl());
            m.put("itemCount", col.getItemCount());
            m.put("status", col.getStatus());
            m.put("featured", col.getFeatured());
            m.put("deletable", true);
            out.add(m);
        }

        // Also include real database category collections sorted descending by SKU count & units
        List<Product> allProducts = productRepository.findAll();
        Map<Long, List<Product>> byCat = new HashMap<>();
        for (Product p : allProducts) {
            if (p.getCategory() != null) {
                byCat.computeIfAbsent(p.getCategory().getId(), k -> new ArrayList<>()).add(p);
            }
        }
        Map<Long, String> firstImgByProduct = new HashMap<>();
        for (ProductImage img : imageRepository.findAll(Sort.by(Sort.Direction.ASC, "displayOrder", "id"))) {
            if (img.getProduct() != null && img.getImageUrl() != null) {
                firstImgByProduct.putIfAbsent(img.getProduct().getId(), img.getImageUrl());
            }
        }

        List<Category> cats = categoryRepository.findAll();
        cats.sort((a, b) -> Integer.compare(
                byCat.getOrDefault(b.getId(), Collections.emptyList()).size(),
                byCat.getOrDefault(a.getId(), Collections.emptyList()).size()));

        for (Category c : cats) {
            List<Product> catProducts = byCat.getOrDefault(c.getId(), Collections.emptyList());
            if (catProducts.isEmpty()) continue;

            int totalUnits = catProducts.stream().mapToInt(p -> p.getAvailableStock() != null ? p.getAvailableStock() : 0).sum();
            String banner = c.getImageUrl();
            if (banner == null || banner.isBlank()) {
                for (Product cp : catProducts) {
                    banner = firstImgByProduct.get(cp.getId());
                    if (banner != null && !banner.isBlank()) break;
                }
            }

            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", "cat-" + c.getId());
            m.put("categoryId", c.getId());
            m.put("name", formatCategoryLabel(c));
            m.put("season", c.getGender() != null ? c.getGender().name() + " CATALOG COLLECTION" : "LIVE CATALOG");
            m.put("description", (c.getDescription() != null && !c.getDescription().isBlank())
                    ? c.getDescription()
                    : totalUnits + " units in stock across " + catProducts.size() + " curated SKUs.");
            m.put("bannerUrl", banner);
            m.put("itemCount", catProducts.size());
            m.put("totalUnits", totalUnits);
            m.put("status", Boolean.TRUE.equals(c.getIsActive()) ? "ACTIVE" : "INACTIVE");
            m.put("featured", catProducts.stream().anyMatch(p -> Boolean.TRUE.equals(p.getIsFeatured())));
            m.put("deletable", false);
            out.add(m);
        }

        return ResponseEntity.ok(ApiResponse.success("Collections fetched", out));
    }

    @PostMapping("/collections")
    @Operation(summary = "Create Custom Fashion Collection")
    public ResponseEntity<ApiResponse<Map<String, Object>>> createCollection(@RequestBody Map<String, Object> payload) {
        AdminCollection col = new AdminCollection();
        col.setName(String.valueOf(payload.get("name")));
        col.setSeason(payload.get("season") != null ? payload.get("season").toString() : "Current Season");
        col.setDescription(payload.get("description") != null ? payload.get("description").toString() : "");
        col.setBannerUrl(payload.get("bannerUrl") != null ? payload.get("bannerUrl").toString() : "");
        col.setItemCount(payload.get("itemCount") != null ? Integer.parseInt(payload.get("itemCount").toString()) : 0);
        col.setStatus(payload.get("status") != null ? payload.get("status").toString() : "ACTIVE");
        col.setFeatured(payload.get("featured") != null && Boolean.parseBoolean(payload.get("featured").toString()));
        AdminCollection saved = collectionRepository.save(col);

        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", saved.getId());
        m.put("name", saved.getName());
        m.put("season", saved.getSeason());
        m.put("description", saved.getDescription());
        m.put("bannerUrl", saved.getBannerUrl());
        m.put("itemCount", saved.getItemCount());
        m.put("status", saved.getStatus());
        m.put("featured", saved.getFeatured());
        m.put("deletable", true);
        return ResponseEntity.ok(ApiResponse.success("Collection created", m));
    }

    @DeleteMapping("/collections/{id}")
    @Operation(summary = "Delete Custom Fashion Collection")
    public ResponseEntity<ApiResponse<Void>> deleteCollection(@PathVariable Long id) {
        collectionRepository.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success("Collection removed", null));
    }

    // ==========================================
    // 7. PROMOTIONS & COUPONS (MySQL)
    // ==========================================

    @GetMapping("/promotions")
    @Operation(summary = "List Real Database Promotions and Coupons")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getPromotions() {
        List<Map<String, Object>> out = new ArrayList<>();
        for (AdminPromotion p : promotionRepository.findAllByOrderByCreatedAtDesc()) {
            out.add(toPromoMap(p));
        }
        return ResponseEntity.ok(ApiResponse.success("Promotions fetched", out));
    }

    @PostMapping("/promotions")
    @Operation(summary = "Create Promotion Coupon")
    public ResponseEntity<ApiResponse<Map<String, Object>>> createPromotion(@RequestBody Map<String, Object> payload) {
        AdminPromotion p = new AdminPromotion();
        p.setCode(payload.get("code").toString().trim().toUpperCase(Locale.ROOT));
        p.setDiscountType(payload.get("discountType") != null ? payload.get("discountType").toString() : "PERCENT");
        p.setDiscountValue(new BigDecimal(payload.get("discountValue").toString()));
        p.setMinOrder(payload.get("minOrder") != null ? new BigDecimal(payload.get("minOrder").toString()) : BigDecimal.ZERO);
        p.setUsageCount(0);
        p.setIsActive(true);
        if (payload.get("expiresAt") != null && !payload.get("expiresAt").toString().isBlank()) {
            p.setExpiresAt(LocalDate.parse(payload.get("expiresAt").toString()));
        }
        AdminPromotion saved = promotionRepository.save(p);
        return ResponseEntity.ok(ApiResponse.success("Coupon created", toPromoMap(saved)));
    }

    @PatchMapping("/promotions/{id}/toggle")
    @Operation(summary = "Toggle Coupon Active State")
    public ResponseEntity<ApiResponse<Void>> togglePromotion(@PathVariable Long id) {
        promotionRepository.findById(id).ifPresent(p -> {
            p.setIsActive(!Boolean.TRUE.equals(p.getIsActive()));
            promotionRepository.save(p);
        });
        return ResponseEntity.ok(ApiResponse.success("Promotion status updated", null));
    }

    @DeleteMapping("/promotions/{id}")
    @Operation(summary = "Delete Coupon")
    public ResponseEntity<ApiResponse<Void>> deletePromotion(@PathVariable Long id) {
        promotionRepository.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success("Coupon removed", null));
    }

    // ==========================================
    // 8. PAYMENTS & GATEWAY SETTLEMENTS (MySQL)
    // ==========================================

    @GetMapping("/payments/summary")
    @Operation(summary = "Real Database Payment Gateway Settlement Analytics")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getPaymentSummary() {
        List<PurchaseOrder> orders = orderRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));

        BigDecimal payuVolume = BigDecimal.ZERO;
        BigDecimal codVolume = BigDecimal.ZERO;
        BigDecimal cardVolume = BigDecimal.ZERO;
        BigDecimal historicalRazorpayVolume = BigDecimal.ZERO;
        int payuCount = 0;
        int codCount = 0;
        int cardCount = 0;
        int historicalRazorpayCount = 0;
        int paidCount = 0;
        int pendingCount = 0;
        int failedCount = 0;
        int refundedCount = 0;

        for (PurchaseOrder o : orders) {
            BigDecimal amt = o.getTotalAmount() != null ? o.getTotalAmount() : BigDecimal.ZERO;
            PaymentMethod pm = o.getPaymentMethod();
            if (pm == PaymentMethod.PAYU || pm == PaymentMethod.UPI || pm == PaymentMethod.NET_BANKING || pm == PaymentMethod.WALLET) {
                payuVolume = payuVolume.add(amt);
                payuCount++;
            } else if (pm == PaymentMethod.CARD) {
                cardVolume = cardVolume.add(amt);
                cardCount++;
            } else if (pm == PaymentMethod.RAZORPAY) {
                historicalRazorpayVolume = historicalRazorpayVolume.add(amt);
                historicalRazorpayCount++;
            } else {
                codVolume = codVolume.add(amt);
                codCount++;
            }

            PaymentStatus ps = o.getPaymentStatus();
            if (ps == PaymentStatus.PAID || ps == PaymentStatus.SUCCESS) {
                paidCount++;
            } else if (ps == PaymentStatus.FAILED) {
                failedCount++;
            } else if (ps == PaymentStatus.REFUNDED) {
                refundedCount++;
            } else {
                pendingCount++;
            }
        }

        double successRate = !orders.isEmpty()
                ? BigDecimal.valueOf(paidCount * 100.0 / orders.size()).setScale(1, RoundingMode.HALF_UP).doubleValue()
                : 0.0;

        List<Map<String, Object>> recentTxns = new ArrayList<>();
        for (Payment p : paymentRepository.findAllByOrderByCreatedAtDesc()) {
            if (recentTxns.size() >= 25) break;
            Map<String, Object> tx = new LinkedHashMap<>();
            tx.put("id", p.getId());
            tx.put("orderId", p.getOrder() != null ? p.getOrder().getId() : null);
            tx.put("orderNumber", p.getOrder() != null ? p.getOrder().getOrderNumber() : "N/A");
            tx.put("paymentMethod", p.getPaymentMethod() != null ? p.getPaymentMethod() : "N/A");
            tx.put("status", p.getStatus() != null ? p.getStatus().name() : "PENDING");
            tx.put("amount", p.getAmount());
            tx.put("transactionId", p.getTransactionId());
            tx.put("createdAt", p.getCreatedAt());
            recentTxns.add(tx);
        }

        BigDecimal totalVolume = payuVolume.add(codVolume).add(cardVolume).add(historicalRazorpayVolume);

        Map<String, Object> sum = new LinkedHashMap<>();
        sum.put("totalVolume", totalVolume);
        sum.put("totalOrders", orders.size());
        sum.put("payuVolume", payuVolume);
        sum.put("payuCount", payuCount);
        sum.put("codVolume", codVolume);
        sum.put("codCount", codCount);
        sum.put("cardVolume", cardVolume);
        sum.put("cardCount", cardCount);
        sum.put("historicalRazorpayVolume", historicalRazorpayVolume);
        sum.put("historicalRazorpayCount", historicalRazorpayCount);
        sum.put("paidCount", paidCount);
        sum.put("pendingCount", pendingCount);
        sum.put("failedCount", failedCount);
        sum.put("refundedCount", refundedCount);
        sum.put("successRate", successRate);
        sum.put("recentTransactions", recentTxns);

        return ResponseEntity.ok(ApiResponse.success("Payment summary fetched", sum));
    }

    // ==========================================
    // 9. MONTHLY BI REPORTS (100% Real DB Grouping)
    // ==========================================

    @GetMapping("/reports/monthly")
    @Operation(summary = "Monthly Business Performance Aggregated Strictly from Database")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getMonthlyReports() {
        List<PurchaseOrder> allOrders = orderRepository.findAll(Sort.by(Sort.Direction.ASC, "createdAt"));
        List<AdminExpense> allExpenses = expenseRepository.findAll();

        Map<YearMonth, List<PurchaseOrder>> byMonth = new TreeMap<>(Collections.reverseOrder());
        for (PurchaseOrder o : allOrders) {
            if (o.getOrderStatus() == OrderStatus.CANCELLED || o.getOrderStatus() == OrderStatus.RETURNED) continue;
            YearMonth ym = YearMonth.from(metricsService.toIstDate(o.getCreatedAt()));
            byMonth.computeIfAbsent(ym, k -> new ArrayList<>()).add(o);
        }
        for (AdminExpense exp : allExpenses) {
            if (exp.getExpenseDate() != null) {
                byMonth.computeIfAbsent(YearMonth.from(exp.getExpenseDate()), k -> new ArrayList<>());
            }
        }

        List<Map<String, Object>> reports = new ArrayList<>();
        for (Map.Entry<YearMonth, List<PurchaseOrder>> entry : byMonth.entrySet()) {
            YearMonth ym = entry.getKey();
            List<PurchaseOrder> orders = entry.getValue();

            BigDecimal rev = BigDecimal.ZERO;
            BigDecimal cost = BigDecimal.ZERO;
            for (PurchaseOrder o : orders) {
                rev = rev.add(o.getTotalAmount() != null ? o.getTotalAmount() : BigDecimal.ZERO);
                cost = cost.add(metricsService.computeOrderCogs(o));
            }
            BigDecimal grossProfit = rev.subtract(cost);
            BigDecimal opex = metricsService.sumExpensesForMonth(allExpenses, ym);
            BigDecimal netProfit = grossProfit.subtract(opex);
            double netMargin = rev.compareTo(BigDecimal.ZERO) > 0
                    ? netProfit.multiply(BigDecimal.valueOf(100)).divide(rev, 1, RoundingMode.HALF_UP).doubleValue()
                    : 0.0;
            BigDecimal aov = !orders.isEmpty()
                    ? rev.divide(BigDecimal.valueOf(orders.size()), 0, RoundingMode.HALF_UP)
                    : BigDecimal.ZERO;

            Map<String, Object> m = new LinkedHashMap<>();
            m.put("month", ym.format(MONTH_FMT));
            m.put("grossRevenue", rev.setScale(2, RoundingMode.HALF_UP));
            m.put("cogs", cost.setScale(2, RoundingMode.HALF_UP));
            m.put("grossProfit", grossProfit.setScale(2, RoundingMode.HALF_UP));
            m.put("operatingExpenses", opex.setScale(2, RoundingMode.HALF_UP));
            m.put("netProfit", netProfit.setScale(2, RoundingMode.HALF_UP));
            m.put("netMarginPercent", netMargin);
            m.put("orderCount", orders.size());
            m.put("aov", aov);
            reports.add(m);
        }

        return ResponseEntity.ok(ApiResponse.success("Monthly reports generated", reports));
    }

    // ==========================================
    // 10. ENTERPRISE SETTINGS (MySQL)
    // ==========================================

    @GetMapping("/settings")
    @Operation(summary = "Get Enterprise Commerce Settings")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getSettings() {
        Map<String, Object> result = defaultSettingsMap();
        for (AdminSetting s : settingRepository.findAll()) {
            result.put(s.getSettingKey(), parseSettingValue(s.getSettingValue()));
        }
        return ResponseEntity.ok(ApiResponse.success("Settings fetched", result));
    }

    @PostMapping("/settings")
    @Transactional
    @Operation(summary = "Update Enterprise Commerce Settings")
    public ResponseEntity<ApiResponse<Map<String, Object>>> updateSettings(@RequestBody Map<String, Object> payload) {
        for (Map.Entry<String, Object> entry : payload.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                settingRepository.save(new AdminSetting(entry.getKey(), String.valueOf(entry.getValue())));
            }
        }
        return getSettings();
    }

    private Map<String, Object> defaultSettingsMap() {
        Map<String, Object> s = new LinkedHashMap<>();
        s.put("storeName", "VASTRA ATELIER");
        s.put("legalEntity", "VASTRA Atelier Commerce");
        s.put("gstin", "");
        s.put("supportEmail", "concierge@vastra-atelier.com");
        s.put("currency", "INR");
        s.put("currencySymbol", "₹");
        s.put("taxRatePercent", 12.0);
        s.put("freeShippingThreshold", 999.0);
        s.put("standardShippingFee", 99.0);
        s.put("returnWindowDays", 15);
        s.put("autoFulfillment", true);
        return s;
    }

    private Object parseSettingValue(String val) {
        if ("true".equalsIgnoreCase(val) || "false".equalsIgnoreCase(val)) return Boolean.parseBoolean(val);
        try {
            if (val != null && val.matches("-?\\d+(\\.\\d+)?")) return Double.parseDouble(val);
        } catch (NumberFormatException ignored) {}
        return val;
    }

    private String formatCategoryLabel(Category c) {
        if (c == null) return "Unassigned";
        if (c.getGender() != null && c.getGender() != Gender.UNISEX) {
            String g = c.getGender().name();
            String prettyGender = g.charAt(0) + g.substring(1).toLowerCase(Locale.ENGLISH);
            if (!c.getName().toLowerCase(Locale.ENGLISH).contains(prettyGender.toLowerCase(Locale.ENGLISH))) {
                return c.getName() + " (" + prettyGender + ")";
            }
        }
        return c.getName();
    }

    private AdminStockMovement persistStockMovement(Long productId, String productName, String action, int qtyChanged, int newStock, String reason) {
        AdminStockMovement m = new AdminStockMovement();
        m.setProductId(productId);
        m.setProductName(productName);
        m.setAction(action);
        m.setQuantityChanged(qtyChanged);
        m.setNewStock(newStock);
        m.setReason(reason);
        m.setCreatedAt(Instant.now());
        return stockMovementRepository.save(m);
    }

    private Map<String, Object> toMovementMap(AdminStockMovement m) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", m.getId());
        map.put("productId", m.getProductId());
        map.put("productName", m.getProductName());
        map.put("action", m.getAction());
        map.put("quantityChanged", m.getQuantityChanged());
        map.put("newStock", m.getNewStock());
        map.put("reason", m.getReason());
        map.put("timestamp", m.getCreatedAt().toString());
        return map;
    }

    private Map<String, Object> toExpenseMap(AdminExpense exp) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", exp.getId());
        m.put("category", exp.getCategory());
        m.put("title", exp.getTitle());
        m.put("amount", exp.getAmount());
        m.put("date", exp.getExpenseDate() != null ? exp.getExpenseDate().toString() : null);
        m.put("notes", exp.getNotes());
        return m;
    }

    private Map<String, Object> toPromoMap(AdminPromotion p) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", p.getId());
        m.put("code", p.getCode());
        m.put("discountType", p.getDiscountType());
        m.put("discountValue", p.getDiscountValue());
        m.put("minOrder", p.getMinOrder());
        m.put("usageCount", p.getUsageCount());
        m.put("isActive", p.getIsActive());
        m.put("expiresAt", p.getExpiresAt() != null ? p.getExpiresAt().toString() : null);
        return m;
    }
}
