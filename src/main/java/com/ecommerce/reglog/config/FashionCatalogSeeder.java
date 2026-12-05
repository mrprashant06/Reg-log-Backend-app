package com.ecommerce.reglog.config;

import com.ecommerce.reglog.entity.*;
import com.ecommerce.reglog.enums.Gender;
import com.ecommerce.reglog.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Component
public class FashionCatalogSeeder {

    private static final Logger logger = LoggerFactory.getLogger(FashionCatalogSeeder.class);

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final ProductImageRepository imageRepository;
    private final ProductVariantRepository variantRepository;
    private final JdbcTemplate jdbcTemplate;

    public FashionCatalogSeeder(CategoryRepository categoryRepository,
                                ProductRepository productRepository,
                                ProductImageRepository imageRepository,
                                ProductVariantRepository variantRepository,
                                JdbcTemplate jdbcTemplate) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.imageRepository = imageRepository;
        this.variantRepository = variantRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    public record VariantSeedItem(String size, String color, String colorHex, int stockQuantity) {}

    public record ProductSeedItem(
        String categorySlug,
        String name,
        String slug,
        String description,
        String brand,
        BigDecimal originalPrice,
        BigDecimal sellingPrice,
        int availableStock,
        Gender gender,
        double rating,
        int reviewsCount,
        boolean isFeatured,
        List<String> imageUrls,
        List<VariantSeedItem> variants
    ) {}

    public void seedFashionCatalog() {
        // Step 0: Drop legacy unique index on categories(name) if exists in MySQL
        dropLegacyCategoryNameUniqueConstraint();

        logger.info("Starting VASTRA Fashion Catalog Seeding...");

        // 1. Seed 20 Men's & 20 Women's Categories
        Map<String, Category> categoryMap = seedCategories();

        // 2. Check if products need seeding
        long existingCount = productRepository.count();
        if (existingCount >= 300) {
            logger.info("Fashion catalog already populated with {} products.", existingCount);
            return;
        }

        // 3. Seed Men's Products
        List<ProductSeedItem> menItems = MenCatalogData.getMenProducts();
        logger.info("Seeding {} Men's fashion products...", menItems.size());
        seedProductBatch(menItems, categoryMap);

        // 4. Seed Women's Products
        List<ProductSeedItem> womenItems = WomenCatalogData.getWomenProducts();
        logger.info("Seeding {} Women's fashion products...", womenItems.size());
        seedProductBatch(womenItems, categoryMap);

        logger.info("VASTRA Fashion Catalog Seeding completed successfully! Total products: {}", productRepository.count());
    }

    private void dropLegacyCategoryNameUniqueConstraint() {
        try {
            List<String> indexNames = jdbcTemplate.query(
                "SELECT DISTINCT INDEX_NAME FROM INFORMATION_SCHEMA.STATISTICS " +
                "WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'categories' " +
                "AND COLUMN_NAME = 'name' AND NON_UNIQUE = 0 AND INDEX_NAME != 'PRIMARY'",
                (rs, rowNum) -> rs.getString("INDEX_NAME")
            );
            for (String idx : indexNames) {
                logger.info("Dropping legacy unique constraint on categories.name: {}", idx);
                jdbcTemplate.execute("ALTER TABLE categories DROP INDEX `" + idx + "`");
                logger.info("Successfully dropped index `{}`", idx);
            }
        } catch (Exception e) {
            logger.warn("Note on legacy index check: {}", e.getMessage());
        }
    }

    private Map<String, Category> seedCategories() {
        Map<String, Category> map = new HashMap<>();

        // Ensure legacy fashion root categories carry exact gender metadata
        categoryRepository.findBySlug("mens-fashion").ifPresent(c -> {
            c.setGender(Gender.MEN);
            categoryRepository.save(c);
        });
        categoryRepository.findBySlug("womens-fashion").ifPresent(c -> {
            c.setGender(Gender.WOMEN);
            categoryRepository.save(c);
        });

        map.put("men-t-shirts", createOrUpdateCategory("T-Shirts", "men-t-shirts", "Minimalist, oversized, graphic and premium Supima cotton t-shirts.", "https://images.unsplash.com/photo-1562157873-818bc0726f68?q=80&w=800&auto=format&fit=crop", 1, Gender.MEN));
        map.put("men-shirts", createOrUpdateCategory("Shirts", "men-shirts", "Crisp Italian linen, oxford cotton, and tailored evening shirts.", "https://images.unsplash.com/photo-1602810318383-e386cc2a3ccf?q=80&w=800&auto=format&fit=crop", 2, Gender.MEN));
        map.put("men-polo-t-shirts", createOrUpdateCategory("Polo T-Shirts", "men-polo-t-shirts", "Refined knitted pique, mercerised cotton, and zip-collar polos.", "https://images.unsplash.com/photo-1586363104862-3a5e2ab60d99?q=80&w=800&auto=format&fit=crop", 3, Gender.MEN));
        map.put("men-jeans", createOrUpdateCategory("Jeans", "men-jeans", "Japanese selvedge denim, tapered fits, and relaxed straight jeans.", "https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?q=80&w=800&auto=format&fit=crop", 4, Gender.MEN));
        map.put("men-trousers", createOrUpdateCategory("Trousers", "men-trousers", "Single-pleated sartorial trousers, wool blends, and structured chinos.", "https://images.unsplash.com/photo-1473966968600-fa801b869a1a?q=80&w=800&auto=format&fit=crop", 5, Gender.MEN));
        map.put("men-cargo-pants", createOrUpdateCategory("Cargo Pants", "men-cargo-pants", "Modern utility cargos, tech nylon finishes, and tapered pocket silhouettes.", "https://live.staticflickr.com/7225/7260347994_cf07964c6a_b.jpg", 6, Gender.MEN));
        map.put("men-shorts", createOrUpdateCategory("Shorts", "men-shorts", "Tailored linen-blend resort shorts, pleated swim shorts, and jersey sweat shorts.", "https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b8/2010_Run_to_the_Sun_Fashion_Show_in_Anchorage_Alaska_06.jpg/960px-2010_Run_to_the_Sun_Fashion_Show_in_Anchorage_Alaska_06.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail", 7, Gender.MEN));
        map.put("men-jackets", createOrUpdateCategory("Jackets", "men-jackets", "Supple lambskin bikers, minimalist overshirts, bombers, and trench coats.", "https://images.unsplash.com/photo-1551028719-00167b16eac5?q=80&w=800&auto=format&fit=crop", 8, Gender.MEN));
        map.put("men-hoodies-sweatshirts", createOrUpdateCategory("Hoodies & Sweatshirts", "men-hoodies-sweatshirts", "Heavyweight 450 GSM French terry hoodies, loopback crewnecks, and zip-ups.", "https://live.staticflickr.com/3926/15186687416_69d7e18458_b.jpg", 9, Gender.MEN));
        map.put("men-blazers", createOrUpdateCategory("Blazers", "men-blazers", "Unstructured Italian wool blazers, double-breasted jackets, and summer linen coats.", "https://thumb.wikimedia.org/wikipedia/commons/thumb/e/e4/Business_Professional_%28Unsplash%29.jpg/960px-Business_Professional_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail", 10, Gender.MEN));
        map.put("men-suits", createOrUpdateCategory("Suits", "men-suits", "Precision two-piece tuxedos, bespoke Super 130s suits, and sartorial three-piece sets.", "https://images.unsplash.com/photo-1594938298603-c8148c4dae35?q=80&w=800&auto=format&fit=crop", 11, Gender.MEN));
        map.put("men-ethnic-wear", createOrUpdateCategory("Ethnic Wear", "men-ethnic-wear", "Silk blend kurtas, embroidered bandhgalas, Nehru jackets, and festive sherwanis.", "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a8/Sherwani_pattern_in_Hyderabad.jpg/960px-Sherwani_pattern_in_Hyderabad.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail", 12, Gender.MEN));
        map.put("men-sneakers", createOrUpdateCategory("Sneakers", "men-sneakers", "Minimalist calfskin low-tops, retro runners, chunk soles, and court sneakers.", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?q=80&w=800&auto=format&fit=crop", 13, Gender.MEN));
        map.put("men-formal-shoes", createOrUpdateCategory("Formal Shoes", "men-formal-shoes", "Handcrafted Goodyear-welted oxfords, monk straps, and patent leather derbies.", "https://live.staticflickr.com/6067/6098069354_ea78667d25.jpg", 14, Gender.MEN));
        map.put("men-casual-shoes", createOrUpdateCategory("Casual Shoes", "men-casual-shoes", "Suede penny loafers, driving moccasins, slip-ons, and espadrilles.", "https://live.staticflickr.com/638/23498624242_8f3a1efa80.jpg", 15, Gender.MEN));
        map.put("men-sandals", createOrUpdateCategory("Sandals", "men-sandals", "Criss-cross leather slides, contoured cork footbed mules, and buckle strap sandals.", "https://live.staticflickr.com/2450/3699056198_1b73a66910_b.jpg", 16, Gender.MEN));
        map.put("men-watches", createOrUpdateCategory("Watches", "men-watches", "Swiss automatic chronographs, sapphire crystal dress watches, and minimalist steel timepieces.", "https://images.unsplash.com/photo-1508057198894-247b23fe5ade?q=80&w=800&auto=format&fit=crop", 17, Gender.MEN));
        map.put("men-belts", createOrUpdateCategory("Belts", "men-belts", "Full-grain Italian bridle leather belts, reversible formal belts, and woven suede buckles.", "https://images.unsplash.com/photo-1624222247344-550fb60583dc?q=80&w=800&auto=format&fit=crop", 18, Gender.MEN));
        map.put("men-wallets", createOrUpdateCategory("Wallets", "men-wallets", "Slim bifold wallets, RFID leather cardholders, zip coin wallets, and passport folios.", "https://images.unsplash.com/photo-1627123424574-724758594e93?q=80&w=800&auto=format&fit=crop", 19, Gender.MEN));
        map.put("men-bags-accessories", createOrUpdateCategory("Bags & Accessories", "men-bags-accessories", "Structured leather duffels, canvas messengers, cashmere scarves, and polarised eyewear.", "https://thumb.wikimedia.org/wikipedia/commons/thumb/e/ed/Trendy_Backpack_%28Unsplash%29.jpg/960px-Trendy_Backpack_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail", 20, Gender.MEN));
        map.put("women-dresses", createOrUpdateCategory("Dresses", "women-dresses", "Fluid satin slip dresses, structured sheath midis, evening gowns, and tiered sundresses.", "https://images.unsplash.com/photo-1612336307429-8a898d10e223?q=80&w=800&auto=format&fit=crop", 1, Gender.WOMEN));
        map.put("women-tops", createOrUpdateCategory("Tops", "women-tops", "Draped halter tops, silk camisoles, ribbed knit singlets, and asymmetric corset tops.", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/75/Off_The_Shoulder_Blouse_%28Unsplash%29.jpg/960px-Off_The_Shoulder_Blouse_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail", 2, Gender.WOMEN));
        map.put("women-t-shirts", createOrUpdateCategory("T-Shirts", "women-t-shirts", "Boxy organic cotton tees, boyfriend cut crewnecks, and micro-modal baby tees.", "https://images.unsplash.com/photo-1554568218-0f1715e72254?q=80&w=800&auto=format&fit=crop", 3, Gender.WOMEN));
        map.put("women-shirts", createOrUpdateCategory("Shirts", "women-shirts", "Oversized poplin shirts, pure mulberry silk blouses, and tie-neck evening shirts.", "https://live.staticflickr.com/4100/4889644825_b5fd22dcac_b.jpg", 4, Gender.WOMEN));
        map.put("women-jeans", createOrUpdateCategory("Jeans", "women-jeans", "High-rise straight cut, wide-leg vintage denim, flared trousers, and raw edge crops.", "https://images.unsplash.com/photo-1584370848010-d7fe6bc767ec?q=80&w=800&auto=format&fit=crop", 5, Gender.WOMEN));
        map.put("women-trousers", createOrUpdateCategory("Trousers", "women-trousers", "Pleated wide-leg palazzos, cigarette trousers, fluid crepe culottes, and tailoring.", "https://live.staticflickr.com/7623/16774822122_e01a7a2c01_b.jpg", 6, Gender.WOMEN));
        map.put("women-skirts", createOrUpdateCategory("Skirts", "women-skirts", "Sunray pleated midi skirts, bias cut satin skirts, wrap miniskirts, and pencil skirts.", "https://images.unsplash.com/photo-1583496661160-fb5886a0aaaa?q=80&w=800&auto=format&fit=crop", 7, Gender.WOMEN));
        map.put("women-co-ord-sets", createOrUpdateCategory("Co-ord Sets", "women-co-ord-sets", "Monochrome blazer and short sets, knitted twinsets, and resort linen duos.", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4d/Grijs-beige_broek_en_blazer%2C_objectnr_68355-1-2.JPG/960px-Grijs-beige_broek_en_blazer%2C_objectnr_68355-1-2.JPG?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail", 8, Gender.WOMEN));
        map.put("women-jumpsuits", createOrUpdateCategory("Jumpsuits", "women-jumpsuits", "Architectural tailored jumpsuits, belted utility boilersuits, and draped backless rompers.", "https://live.staticflickr.com/4124/5052330054_0e7397a442_b.jpg", 9, Gender.WOMEN));
        map.put("women-kurtis", createOrUpdateCategory("Kurtis", "women-kurtis", "Chanderi silk embroidered kurtis, flared anarkalis, straight A-line cut kurtas.", "https://upload.wikimedia.org/wikipedia/commons/c/c6/Shivani_rajput_in_salwar.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled", 10, Gender.WOMEN));
        map.put("women-ethnic-wear", createOrUpdateCategory("Ethnic Wear", "women-ethnic-wear", "Bespoke zardozi lehengas, sharara suits, festive ghararas, and dupattas.", "https://upload.wikimedia.org/wikipedia/commons/f/f3/Woman_sitting_wearing_red_anarkali_dress.jpg", 11, Gender.WOMEN));
        map.put("women-sarees", createOrUpdateCategory("Sarees", "women-sarees", "Handwoven Banarasi katan silks, organza tissue sarees, and modern ready-to-wear drapes.", "https://images.unsplash.com/photo-1610030469983-98e550d6193c?q=80&w=800&auto=format&fit=crop", 12, Gender.WOMEN));
        map.put("women-jackets", createOrUpdateCategory("Jackets", "women-jackets", "Double-breasted trench coats, buttery leather bikers, cropped bombers, and blousons.", "https://images.unsplash.com/photo-1539533018447-63fcce2678e3?q=80&w=800&auto=format&fit=crop", 13, Gender.WOMEN));
        map.put("women-sweaters", createOrUpdateCategory("Sweaters", "women-sweaters", "Pure cashmere crewneck jumpers, ribbed alpaca cardigans, and oversized cable knits.", "https://images.unsplash.com/photo-1556905055-8f358a7a47b2?q=80&w=800&auto=format&fit=crop", 14, Gender.WOMEN));
        map.put("women-hoodies", createOrUpdateCategory("Hoodies", "women-hoodies", "Cropped fleece hoodies, oversized relaxed pullovers, and minimal loungewear.", "https://thumb.wikimedia.org/wikipedia/commons/thumb/b/bb/Valentines_day_%28Unsplash%29.jpg/960px-Valentines_day_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail", 15, Gender.WOMEN));
        map.put("women-heels", createOrUpdateCategory("Heels", "women-heels", "Sculptural stiletto pumps, square-toe ankle strap sandals, kitten heel mules, and platforms.", "https://images.unsplash.com/photo-1535043934128-cf0b28d52f95?q=80&w=800&auto=format&fit=crop", 16, Gender.WOMEN));
        map.put("women-sneakers", createOrUpdateCategory("Sneakers", "women-sneakers", "Clean leather court sneakers, retro runner silhouettes, and elevated platform trainers.", "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?q=80&w=800&auto=format&fit=crop", 17, Gender.WOMEN));
        map.put("women-flats", createOrUpdateCategory("Flats", "women-flats", "Almond toe leather ballerinas, woven pointed mules, penny loafers, and gladiator flats.", "https://live.staticflickr.com/1643/24546551996_74ddb71c45_b.jpg", 18, Gender.WOMEN));
        map.put("women-handbags", createOrUpdateCategory("Handbags", "women-handbags", "Structured calfskin top-handle bags, crescent shoulder bags, woven leather totes, and clutches.", "https://images.unsplash.com/photo-1584917865442-de89df76afd3?q=80&w=800&auto=format&fit=crop", 19, Gender.WOMEN));
        map.put("women-jewellery-accessories", createOrUpdateCategory("Jewellery & Accessories", "women-jewellery-accessories", "18k gold vermeil chain necklaces, freshwater pearl earrings, cuff bracelets, and sunglasses.", "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?q=80&w=800&auto=format&fit=crop", 20, Gender.WOMEN));
        return map;
    }

    private Category createOrUpdateCategory(String name, String slug, String desc, String img, int order, Gender gender) {
        return categoryRepository.findBySlug(slug).map(c -> {
            c.setGender(gender);
            c.setDisplayOrder(order);
            if (c.getImageUrl() == null || c.getImageUrl().isBlank()) c.setImageUrl(img);
            return categoryRepository.save(c);
        }).orElseGet(() -> {
            Category c = new Category(name, slug, desc, img, order, gender);
            return categoryRepository.save(c);
        });
    }

    private void seedProductBatch(List<ProductSeedItem> items, Map<String, Category> catMap) {
        for (ProductSeedItem item : items) {
            if (productRepository.findBySlug(item.slug()).isPresent()) {
                continue;
            }
            Category category = catMap.get(item.categorySlug());
            if (category == null) {
                logger.warn("Category slug not found: {}", item.categorySlug());
                continue;
            }

            Product p = new Product();
            p.setName(item.name());
            p.setSlug(item.slug());
            p.setDescription(item.description());
            p.setBrand(item.brand());
            p.setCategory(category);
            p.setOriginalPrice(item.originalPrice());
            p.setSellingPrice(item.sellingPrice());
            p.setCostPrice(item.sellingPrice().multiply(BigDecimal.valueOf(0.55)));
            p.setAvailableStock(item.availableStock());
            p.setGender(item.gender());
            p.setRating(item.rating());
            p.setReviewsCount(item.reviewsCount());
            p.setIsFeatured(item.isFeatured());
            p.setIsActive(true);
            p.setCreatedAt(Instant.now());
            p.setUpdatedAt(Instant.now());
            p.calculateDiscount();

            Product savedProduct = productRepository.save(p);

            // Save images
            int order = 0;
            for (String url : item.imageUrls()) {
                ProductImage img = new ProductImage(savedProduct, url, order == 0, order++);
                imageRepository.save(img);
            }

            // Save variants
            for (VariantSeedItem v : item.variants()) {
                ProductVariant variant = new ProductVariant(savedProduct, v.size(), v.color(), v.colorHex(), v.stockQuantity());
                String skuGender = (item.gender() == Gender.MEN) ? "VAS-M" : "VAS-W";
                String cleanCat = item.categorySlug().replace("men-", "").replace("women-", "").toUpperCase();
                if (cleanCat.length() > 4) cleanCat = cleanCat.substring(0, 4);
                String cleanSize = v.size().replace(" ", "").toUpperCase();
                String cleanColor = v.color().replace(" ", "").toUpperCase();
                if (cleanColor.length() > 3) cleanColor = cleanColor.substring(0, 3);
                String sku = String.format("%s-%s-%s-%s-%d", skuGender, cleanCat, cleanSize, cleanColor, savedProduct.getId());
                variant.setSku(sku);
                variantRepository.save(variant);
            }
        }
    }
}