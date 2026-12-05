package com.ecommerce.reglog.config;

import com.ecommerce.reglog.enums.Gender;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Curated Women's Fashion Catalog Data - 160 Products across 20 Categories.
 */
public class WomenCatalogData {

    public static List<FashionCatalogSeeder.ProductSeedItem> getWomenProducts() {
        List<FashionCatalogSeeder.ProductSeedItem> list = new ArrayList<>(160);

        // Category: women-dresses
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-dresses",
            "VASTRA Pure Mulberry Silk Slip Maxi Dress",
            "women-dresses-1-vastra-pure-mulberry-silk-slip",
            "Fluid bias-cut silk with cowl neckline, adjustable criss-cross back straps, and subtle leg slit.",
            "VASTRA Atelier",
            new BigDecimal("7999.00"),
            new BigDecimal("4999.00"),
            243,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1551803091-e20673f15770?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1551803091-e20673f15770?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Emerald Silk", "#064E3B", 21), new FashionCatalogSeeder.VariantSeedItem("XS", "Champagne Gold", "#FDE68A", 21), new FashionCatalogSeeder.VariantSeedItem("XS", "Obsidian Black", "#000000", 21), new FashionCatalogSeeder.VariantSeedItem("S", "Emerald Silk", "#064E3B", 20), new FashionCatalogSeeder.VariantSeedItem("S", "Champagne Gold", "#FDE68A", 20), new FashionCatalogSeeder.VariantSeedItem("S", "Obsidian Black", "#000000", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Emerald Silk", "#064E3B", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Champagne Gold", "#FDE68A", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Obsidian Black", "#000000", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Emerald Silk", "#064E3B", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Champagne Gold", "#FDE68A", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Obsidian Black", "#000000", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-dresses",
            "VASTRA Sculptural Structured Sheath Midi Dress",
            "women-dresses-2-vastra-sculptural-structured-s",
            "Architectural square neckline with contour seam boning and concealed back zip.",
            "VASTRA Black Label",
            new BigDecimal("6999.00"),
            new BigDecimal("4499.00"),
            194,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://images.unsplash.com/photo-1566174053879-31528523f8ae?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1566174053879-31528523f8ae?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Ruby Red", "#991B1B", 25), new FashionCatalogSeeder.VariantSeedItem("XS", "Classic Ivory", "#FEF3C7", 25), new FashionCatalogSeeder.VariantSeedItem("S", "Ruby Red", "#991B1B", 24), new FashionCatalogSeeder.VariantSeedItem("S", "Classic Ivory", "#FEF3C7", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Ruby Red", "#991B1B", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Classic Ivory", "#FEF3C7", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Ruby Red", "#991B1B", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Classic Ivory", "#FEF3C7", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-dresses",
            "VASTRA Tiered Floral Georgette Summer Dress",
            "women-dresses-3-vastra-tiered-floral-georgette",
            "Breezy chiffon georgette with delicate botanical print, flutter sleeves, and cinched waist.",
            "VASTRA Studio",
            new BigDecimal("4999.00"),
            new BigDecimal("2999.00"),
            226,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://images.unsplash.com/photo-1612336307429-8a898d10e223?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1612336307429-8a898d10e223?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Blush Meadow", "#FBCFE8", 28), new FashionCatalogSeeder.VariantSeedItem("S", "Sage Botanical", "#A7F3D0", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Blush Meadow", "#FBCFE8", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Sage Botanical", "#A7F3D0", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Blush Meadow", "#FBCFE8", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Sage Botanical", "#A7F3D0", 28), new FashionCatalogSeeder.VariantSeedItem("XL", "Blush Meadow", "#FBCFE8", 29), new FashionCatalogSeeder.VariantSeedItem("XL", "Sage Botanical", "#A7F3D0", 29))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-dresses",
            "VASTRA Off-Shoulder Velvet Evening Gown",
            "women-dresses-4-vastra-off-shoulder-velvet-eve",
            "Plush stretch velvet off-shoulder gown with dramatic mermaid sweep train for galas.",
            "VASTRA Black Label",
            new BigDecimal("9999.00"),
            new BigDecimal("6499.00"),
            192,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://images.unsplash.com/photo-1572804013309-59a88b7e92f1?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1572804013309-59a88b7e92f1?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Midnight Navy Velvet", "#0B132B", 32), new FashionCatalogSeeder.VariantSeedItem("S", "Wine Velvet", "#4A0E17", 32), new FashionCatalogSeeder.VariantSeedItem("M", "Midnight Navy Velvet", "#0B132B", 32), new FashionCatalogSeeder.VariantSeedItem("M", "Wine Velvet", "#4A0E17", 32), new FashionCatalogSeeder.VariantSeedItem("L", "Midnight Navy Velvet", "#0B132B", 32), new FashionCatalogSeeder.VariantSeedItem("L", "Wine Velvet", "#4A0E17", 32))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-dresses",
            "VASTRA Crisp Poplin Pleated Shirt Dress",
            "women-dresses-5-vastra-crisp-poplin-pleated-sh",
            "Tailored point collar, mother-of-pearl buttons, and removable fabric sash belt.",
            "VASTRA Modern",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            290,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://images.unsplash.com/photo-1515372039744-b8f02a3ae446?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1515372039744-b8f02a3ae446?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Optic White", "#FFFFFF", 36), new FashionCatalogSeeder.VariantSeedItem("S", "Sky Blue Stripe", "#BAE6FD", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Optic White", "#FFFFFF", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Sky Blue Stripe", "#BAE6FD", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Optic White", "#FFFFFF", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Sky Blue Stripe", "#BAE6FD", 36), new FashionCatalogSeeder.VariantSeedItem("XL", "Optic White", "#FFFFFF", 37), new FashionCatalogSeeder.VariantSeedItem("XL", "Sky Blue Stripe", "#BAE6FD", 37))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-dresses",
            "VASTRA Knitted Ribbed Bodycon Midi Dress",
            "women-dresses-6-vastra-knitted-ribbed-bodycon-",
            "Flattering vertical rib knit with scoop neck and side slit offering comfortable stretch contour.",
            "VASTRA Studio",
            new BigDecimal("4499.00"),
            new BigDecimal("2799.00"),
            122,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d1/Forest_bride_in_flowing_dress_%28Unsplash%29.jpg/960px-Forest_bride_in_flowing_dress_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Camel Tan", "#B45309", 16), new FashionCatalogSeeder.VariantSeedItem("XS", "Black Onyx", "#111827", 16), new FashionCatalogSeeder.VariantSeedItem("S", "Camel Tan", "#B45309", 15), new FashionCatalogSeeder.VariantSeedItem("S", "Black Onyx", "#111827", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Camel Tan", "#B45309", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Black Onyx", "#111827", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Camel Tan", "#B45309", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Black Onyx", "#111827", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-dresses",
            "VASTRA Halter-Neck Draped Cocktail Dress",
            "women-dresses-7-vastra-halter-neck-draped-cock",
            "Chic twist-neck drape detailing with back keyhole cutout and asymmetric wrap hem.",
            "VASTRA Atelier",
            new BigDecimal("5999.00"),
            new BigDecimal("3799.00"),
            57,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/e/ee/GoldenHair%2BPicnicDress.jpg/960px-GoldenHair%2BPicnicDress.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Cobalt Blue", "#1D4ED8", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Cobalt Blue", "#1D4ED8", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Cobalt Blue", "#1D4ED8", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-dresses",
            "VASTRA Linen Button-Down Summer Sundress",
            "women-dresses-8-vastra-linen-button-down-summe",
            "Pure European flax linen with tortoiseshell front buttons and smocked elastic back panel.",
            "VASTRA Studio",
            new BigDecimal("4799.00"),
            new BigDecimal("2999.00"),
            93,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/65/Laughing_woman_in_floral_dress_%28Unsplash%29.jpg/960px-Laughing_woman_in_floral_dress_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Terracotta Peach", "#FB923C", 23), new FashionCatalogSeeder.VariantSeedItem("M", "Terracotta Peach", "#FB923C", 23), new FashionCatalogSeeder.VariantSeedItem("L", "Terracotta Peach", "#FB923C", 23), new FashionCatalogSeeder.VariantSeedItem("XL", "Terracotta Peach", "#FB923C", 24))
        ));

        // Category: women-tops
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-tops",
            "VASTRA Asymmetric Draped Satin Halter Top",
            "women-tops-1-vastra-asymmetric-draped-satin",
            "Lustrous high cowl neckline with fluid back ties and flattering bias-cut hem.",
            "VASTRA Atelier",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            218,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1564257631407-4deb1f99d992?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1564257631407-4deb1f99d992?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Champagne", "#FEF08A", 28), new FashionCatalogSeeder.VariantSeedItem("XS", "Raven Black", "#0F172A", 28), new FashionCatalogSeeder.VariantSeedItem("S", "Champagne", "#FEF08A", 27), new FashionCatalogSeeder.VariantSeedItem("S", "Raven Black", "#0F172A", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Champagne", "#FEF08A", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Raven Black", "#0F172A", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Champagne", "#FEF08A", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Raven Black", "#0F172A", 27))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-tops",
            "VASTRA French Lace Trimmed Silk Camisole",
            "women-tops-2-vastra-french-lace-trimmed-sil",
            "Pure silk charmeuse with eyelash Chantilly lace framing the v-neck and hem.",
            "VASTRA Atelier",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            250,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://images.unsplash.com/photo-1469334031218-e382a71b716b?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1469334031218-e382a71b716b?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Ivory Cream", "#FFFBEB", 32), new FashionCatalogSeeder.VariantSeedItem("XS", "Blush Rose", "#FCE7F3", 32), new FashionCatalogSeeder.VariantSeedItem("S", "Ivory Cream", "#FFFBEB", 31), new FashionCatalogSeeder.VariantSeedItem("S", "Blush Rose", "#FCE7F3", 31), new FashionCatalogSeeder.VariantSeedItem("M", "Ivory Cream", "#FFFBEB", 31), new FashionCatalogSeeder.VariantSeedItem("M", "Blush Rose", "#FCE7F3", 31), new FashionCatalogSeeder.VariantSeedItem("L", "Ivory Cream", "#FFFBEB", 31), new FashionCatalogSeeder.VariantSeedItem("L", "Blush Rose", "#FCE7F3", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-tops",
            "VASTRA Sweetheart Neck Corset Structured Top",
            "women-tops-3-vastra-sweetheart-neck-corset-",
            "Flattering boned bodice with supportive underwire cups and exposed silver back zip.",
            "VASTRA Black Label",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            210,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/3d/Happy_daughter_%28Unsplash%29.jpg/960px-Happy_daughter_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Pitch Black", "#000000", 35), new FashionCatalogSeeder.VariantSeedItem("S", "Crimson Red", "#B91C1C", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Pitch Black", "#000000", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Crimson Red", "#B91C1C", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Pitch Black", "#000000", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Crimson Red", "#B91C1C", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-tops",
            "VASTRA Organic Ribbed Knit Cutout Top",
            "women-tops-4-vastra-organic-ribbed-knit-cut",
            "Architectural décolletage keyhole cutout in breathable stretchy compact knit.",
            "VASTRA Modern",
            new BigDecimal("2799.00"),
            new BigDecimal("1699.00"),
            264,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/7/75/Off_The_Shoulder_Blouse_%28Unsplash%29.jpg/960px-Off_The_Shoulder_Blouse_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Sage Green", "#84A98C", 15), new FashionCatalogSeeder.VariantSeedItem("XS", "Pure White", "#FFFFFF", 15), new FashionCatalogSeeder.VariantSeedItem("S", "Sage Green", "#84A98C", 39), new FashionCatalogSeeder.VariantSeedItem("S", "Pure White", "#FFFFFF", 39), new FashionCatalogSeeder.VariantSeedItem("M", "Sage Green", "#84A98C", 39), new FashionCatalogSeeder.VariantSeedItem("M", "Pure White", "#FFFFFF", 39), new FashionCatalogSeeder.VariantSeedItem("L", "Sage Green", "#84A98C", 39), new FashionCatalogSeeder.VariantSeedItem("L", "Pure White", "#FFFFFF", 39))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-tops",
            "VASTRA Peplum Wrap Top with Balloon Sleeves",
            "women-tops-5-vastra-peplum-wrap-top-with-ba",
            "V-neck wrap silhouette with dramatic ruched balloon sleeves and self-tie bow.",
            "VASTRA Studio",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            73,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a5/Smiling_woman_with_a_phone_%28Unsplash%29.jpg/960px-Smiling_woman_with_a_phone_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Terracotta Rust", "#EA580C", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Terracotta Rust", "#EA580C", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Terracotta Rust", "#EA580C", 18), new FashionCatalogSeeder.VariantSeedItem("XL", "Terracotta Rust", "#EA580C", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-tops",
            "VASTRA Off-The-Shoulder Ruched Mesh Top",
            "women-tops-6-vastra-off-the-shoulder-ruched",
            "Double-layered sheer mesh with all-over figure-flattering gathering and long sleeves.",
            "VASTRA Street",
            new BigDecimal("2999.00"),
            new BigDecimal("1799.00"),
            89,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/6a/Woman_Red_Top_Sunglasses_%28Unsplash%29.jpg/960px-Woman_Red_Top_Sunglasses_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Mocha Brown", "#78350F", 23), new FashionCatalogSeeder.VariantSeedItem("S", "Mocha Brown", "#78350F", 22), new FashionCatalogSeeder.VariantSeedItem("M", "Mocha Brown", "#78350F", 22), new FashionCatalogSeeder.VariantSeedItem("L", "Mocha Brown", "#78350F", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-tops",
            "VASTRA Sleeveless Turtleneck Knit Singlet",
            "women-tops-7-vastra-sleeveless-turtleneck-k",
            "Fine gauge seamless knit top perfect for layering underneath blazers and coats.",
            "VASTRA Studio",
            new BigDecimal("2499.00"),
            new BigDecimal("1499.00"),
            78,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/e/e5/Woman_among_palm_fronds_%28Unsplash%29.jpg/960px-Woman_among_palm_fronds_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Charcoal Melange", "#4B5563", 26), new FashionCatalogSeeder.VariantSeedItem("M", "Charcoal Melange", "#4B5563", 26), new FashionCatalogSeeder.VariantSeedItem("L", "Charcoal Melange", "#4B5563", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-tops",
            "VASTRA Broderie Anglaise Scalloped Blouse",
            "women-tops-8-vastra-broderie-anglaise-scall",
            "Embroidered eyelet cotton with romantic puff sleeves and scalloped sweetheart trim.",
            "VASTRA Heritage",
            new BigDecimal("3699.00"),
            new BigDecimal("2299.00"),
            121,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/68/Woman_in_black_top_posing_%28Unsplash%29.jpg/960px-Woman_in_black_top_posing_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Cotton White", "#FFFFFF", 30), new FashionCatalogSeeder.VariantSeedItem("M", "Cotton White", "#FFFFFF", 30), new FashionCatalogSeeder.VariantSeedItem("L", "Cotton White", "#FFFFFF", 30), new FashionCatalogSeeder.VariantSeedItem("XL", "Cotton White", "#FFFFFF", 31))
        ));

        // Category: women-t-shirts
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-t-shirts",
            "VASTRA Boxy Heavyweight Organic Cotton Tee",
            "women-t-shirts-1-vastra-boxy-heavyweight-organi",
            "220 GSM combed organic jersey with relaxed drop shoulders and wide ribbed collar.",
            "VASTRA Studio",
            new BigDecimal("1899.00"),
            new BigDecimal("1099.00"),
            516,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1554568218-0f1715e72254?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1554568218-0f1715e72254?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Chalk White", "#F9FAFB", 35), new FashionCatalogSeeder.VariantSeedItem("XS", "Obsidian Black", "#111827", 35), new FashionCatalogSeeder.VariantSeedItem("XS", "Pistachio", "#BEF264", 35), new FashionCatalogSeeder.VariantSeedItem("S", "Chalk White", "#F9FAFB", 34), new FashionCatalogSeeder.VariantSeedItem("S", "Obsidian Black", "#111827", 34), new FashionCatalogSeeder.VariantSeedItem("S", "Pistachio", "#BEF264", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Chalk White", "#F9FAFB", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Obsidian Black", "#111827", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Pistachio", "#BEF264", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Chalk White", "#F9FAFB", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Obsidian Black", "#111827", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Pistachio", "#BEF264", 34), new FashionCatalogSeeder.VariantSeedItem("XL", "Chalk White", "#F9FAFB", 35), new FashionCatalogSeeder.VariantSeedItem("XL", "Obsidian Black", "#111827", 35), new FashionCatalogSeeder.VariantSeedItem("XL", "Pistachio", "#BEF264", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-t-shirts",
            "VASTRA Micro-Modal Ribbed Fitted Baby Tee",
            "women-t-shirts-2-vastra-micro-modal-ribbed-fitt",
            "90s-inspired cropped fit crafted from ultra-soft modal blend with high stretch recovery.",
            "VASTRA Street",
            new BigDecimal("1599.00"),
            new BigDecimal("899.00"),
            306,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://images.unsplash.com/photo-1503342217505-b0a15ec3261c?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1503342217505-b0a15ec3261c?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Baby Pink", "#FBCFE8", 39), new FashionCatalogSeeder.VariantSeedItem("XS", "Heather Grey", "#9CA3AF", 39), new FashionCatalogSeeder.VariantSeedItem("S", "Baby Pink", "#FBCFE8", 38), new FashionCatalogSeeder.VariantSeedItem("S", "Heather Grey", "#9CA3AF", 38), new FashionCatalogSeeder.VariantSeedItem("M", "Baby Pink", "#FBCFE8", 38), new FashionCatalogSeeder.VariantSeedItem("M", "Heather Grey", "#9CA3AF", 38), new FashionCatalogSeeder.VariantSeedItem("L", "Baby Pink", "#FBCFE8", 38), new FashionCatalogSeeder.VariantSeedItem("L", "Heather Grey", "#9CA3AF", 38))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-t-shirts",
            "VASTRA Boyfriend Cut Oversized Graphic Tee",
            "women-t-shirts-3-vastra-boyfriend-cut-oversized",
            "Sun-bleached enzyme wash with archival modern art screenprint across back.",
            "VASTRA Street",
            new BigDecimal("2199.00"),
            new BigDecimal("1299.00"),
            138,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/1/1b/Among_fern_leaves_%28Unsplash%29.jpg/960px-Among_fern_leaves_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Washed Black", "#1F2937", 17), new FashionCatalogSeeder.VariantSeedItem("S", "Vintage Ecru", "#F5F5F4", 17), new FashionCatalogSeeder.VariantSeedItem("M", "Washed Black", "#1F2937", 17), new FashionCatalogSeeder.VariantSeedItem("M", "Vintage Ecru", "#F5F5F4", 17), new FashionCatalogSeeder.VariantSeedItem("L", "Washed Black", "#1F2937", 17), new FashionCatalogSeeder.VariantSeedItem("L", "Vintage Ecru", "#F5F5F4", 17), new FashionCatalogSeeder.VariantSeedItem("XL", "Washed Black", "#1F2937", 18), new FashionCatalogSeeder.VariantSeedItem("XL", "Vintage Ecru", "#F5F5F4", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-t-shirts",
            "VASTRA Minimalist V-Neck Pima Cotton Tee",
            "women-t-shirts-4-vastra-minimalist-v-neck-pima-",
            "Flattering gentle V-neckline crafted from silky long-staple Peruvian Pima cotton.",
            "VASTRA Studio",
            new BigDecimal("1999.00"),
            new BigDecimal("1199.00"),
            170,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a9/Fall_is_here_%28Unsplash%29.jpg/960px-Fall_is_here_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Snow White", "#FFFFFF", 21), new FashionCatalogSeeder.VariantSeedItem("S", "Navy Blue", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("M", "Snow White", "#FFFFFF", 21), new FashionCatalogSeeder.VariantSeedItem("M", "Navy Blue", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("L", "Snow White", "#FFFFFF", 21), new FashionCatalogSeeder.VariantSeedItem("L", "Navy Blue", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("XL", "Snow White", "#FFFFFF", 22), new FashionCatalogSeeder.VariantSeedItem("XL", "Navy Blue", "#1E3A8A", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-t-shirts",
            "VASTRA Breton Striped Long Sleeve Tee",
            "women-t-shirts-5-vastra-breton-striped-long-sle",
            "Classic French navy-and-white horizontal stripes with boat neckline in combed cotton.",
            "VASTRA Heritage",
            new BigDecimal("2499.00"),
            new BigDecimal("1499.00"),
            101,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/37/Laughing_in_Journey_t-shirt_%28Unsplash%29.jpg/960px-Laughing_in_Journey_t-shirt_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Navy / White", "#1E293B", 26), new FashionCatalogSeeder.VariantSeedItem("S", "Navy / White", "#1E293B", 25), new FashionCatalogSeeder.VariantSeedItem("M", "Navy / White", "#1E293B", 25), new FashionCatalogSeeder.VariantSeedItem("L", "Navy / White", "#1E293B", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-t-shirts",
            "VASTRA Distressed Raw Edge Slub Linen Tee",
            "women-t-shirts-6-vastra-distressed-raw-edge-slu",
            "Lightweight textured slub linen jersey with delicate rolled raw cuffs and relaxed hem.",
            "VASTRA Modern",
            new BigDecimal("2299.00"),
            new BigDecimal("1399.00"),
            117,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/d/dd/Woman_in_denim_shorts_%28Unsplash%29.jpg/960px-Woman_in_denim_shorts_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Natural Flax", "#E2D9CC", 29), new FashionCatalogSeeder.VariantSeedItem("M", "Natural Flax", "#E2D9CC", 29), new FashionCatalogSeeder.VariantSeedItem("L", "Natural Flax", "#E2D9CC", 29), new FashionCatalogSeeder.VariantSeedItem("XL", "Natural Flax", "#E2D9CC", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-t-shirts",
            "VASTRA Raised Tonal Embroidered Logo Tee",
            "women-t-shirts-7-vastra-raised-tonal-embroidere",
            "Sophisticated minimal tonal script embroidery across left chest on premium jersey.",
            "VASTRA Studio",
            new BigDecimal("1799.00"),
            new BigDecimal("999.00"),
            133,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/94/Woman_lying_face_down_%28Unsplash%29.jpg/960px-Woman_lying_face_down_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Warm Taupe", "#A8A29E", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Warm Taupe", "#A8A29E", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Warm Taupe", "#A8A29E", 33), new FashionCatalogSeeder.VariantSeedItem("XL", "Warm Taupe", "#A8A29E", 34))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-t-shirts",
            "VASTRA Scoop Neck Modal Layering Tee",
            "women-t-shirts-8-vastra-scoop-neck-modal-layeri",
            "Deep scoop neck in lightweight ultra-breathable modal designed for seamless tucking.",
            "VASTRA Studio",
            new BigDecimal("1699.00"),
            new BigDecimal("949.00"),
            149,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/65535/52362118765_ff73e8ce16_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Jet Black", "#000000", 38), new FashionCatalogSeeder.VariantSeedItem("S", "Jet Black", "#000000", 37), new FashionCatalogSeeder.VariantSeedItem("M", "Jet Black", "#000000", 37), new FashionCatalogSeeder.VariantSeedItem("L", "Jet Black", "#000000", 37))
        ));

        // Category: women-shirts
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-shirts",
            "VASTRA Oversized Poplin Crisp Cotton Shirt",
            "women-shirts-1-vastra-oversized-poplin-crisp-",
            "Crisp 100% long-staple cotton poplin with high-low curved hem and oversized cuffs.",
            "VASTRA Studio",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            195,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1490481651871-ab68de25d43d?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1490481651871-ab68de25d43d?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Bright White", "#FFFFFF", 17), new FashionCatalogSeeder.VariantSeedItem("XS", "Sky Blue Stripe", "#93C5FD", 17), new FashionCatalogSeeder.VariantSeedItem("XS", "Soft Lilac", "#E9D5FF", 17), new FashionCatalogSeeder.VariantSeedItem("S", "Bright White", "#FFFFFF", 16), new FashionCatalogSeeder.VariantSeedItem("S", "Sky Blue Stripe", "#93C5FD", 16), new FashionCatalogSeeder.VariantSeedItem("S", "Soft Lilac", "#E9D5FF", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Bright White", "#FFFFFF", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Sky Blue Stripe", "#93C5FD", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Soft Lilac", "#E9D5FF", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Bright White", "#FFFFFF", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Sky Blue Stripe", "#93C5FD", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Soft Lilac", "#E9D5FF", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-shirts",
            "VASTRA Mulberry Silk Button-Down Blouse",
            "women-shirts-2-vastra-mulberry-silk-button-do",
            "Sumptuous heavyweight silk crepe de chine with concealed button placket and point collar.",
            "VASTRA Atelier",
            new BigDecimal("6499.00"),
            new BigDecimal("3999.00"),
            120,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://live.staticflickr.com/4100/4889644825_b5fd22dcac_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Pearl Ivory", "#FEF3C7", 20), new FashionCatalogSeeder.VariantSeedItem("S", "Midnight Black", "#0F172A", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Pearl Ivory", "#FEF3C7", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Midnight Black", "#0F172A", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Pearl Ivory", "#FEF3C7", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Midnight Black", "#0F172A", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-shirts",
            "VASTRA Romantic Lavallière Tie-Neck Blouse",
            "women-shirts-3-vastra-romantic-lavallière-tie",
            "Dramatic pussy-bow necktie that can be styled into a bow or left loose for fluid motion.",
            "VASTRA Black Label",
            new BigDecimal("4499.00"),
            new BigDecimal("2799.00"),
            194,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://live.staticflickr.com/3423/4569530897_b1cd2f30a0.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Emerald Green", "#064E3B", 24), new FashionCatalogSeeder.VariantSeedItem("S", "Blush Rose", "#FCE7F3", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Emerald Green", "#064E3B", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Blush Rose", "#FCE7F3", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Emerald Green", "#064E3B", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Blush Rose", "#FCE7F3", 24), new FashionCatalogSeeder.VariantSeedItem("XL", "Emerald Green", "#064E3B", 25), new FashionCatalogSeeder.VariantSeedItem("XL", "Blush Rose", "#FCE7F3", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-shirts",
            "VASTRA Pure Linen Vacation Resort Shirt",
            "women-shirts-4-vastra-pure-linen-vacation-res",
            "Relaxed fit breathable linen shirt with camp collar and tortoiseshell buttons.",
            "VASTRA Studio",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            226,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/0/0d/Woman_leaning_by_the_car_in_Hamburg_%28Unsplash%29.jpg/960px-Woman_leaning_by_the_car_in_Hamburg_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Sand Tan", "#D4C5B9", 28), new FashionCatalogSeeder.VariantSeedItem("S", "Olive", "#4B5563", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Sand Tan", "#D4C5B9", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Olive", "#4B5563", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Sand Tan", "#D4C5B9", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Olive", "#4B5563", 28), new FashionCatalogSeeder.VariantSeedItem("XL", "Sand Tan", "#D4C5B9", 29), new FashionCatalogSeeder.VariantSeedItem("XL", "Olive", "#4B5563", 29))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-shirts",
            "VASTRA Semi-Sheer Organza Trench Shirt",
            "women-shirts-5-vastra-semi-sheer-organza-tren",
            "Statement sheer organza overshirt with oversized utility flap pockets and belt.",
            "VASTRA Modern",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            96,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/7/78/Haley_%28Unsplash%29.jpg/960px-Haley_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Smoky Black", "#18181B", 32), new FashionCatalogSeeder.VariantSeedItem("M", "Smoky Black", "#18181B", 32), new FashionCatalogSeeder.VariantSeedItem("L", "Smoky Black", "#18181B", 32))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-shirts",
            "VASTRA Denim Western Fitted Pearl Snap Shirt",
            "women-shirts-6-vastra-denim-western-fitted-pe",
            "Lightweight faded chambray with tailored darts and white snap buttons.",
            "VASTRA Denim Co.",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            145,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/ad/Long-haired_woman_laughing_%28Unsplash%29.jpg/960px-Long-haired_woman_laughing_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Vintage Stonewash", "#60A5FA", 37), new FashionCatalogSeeder.VariantSeedItem("S", "Vintage Stonewash", "#60A5FA", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Vintage Stonewash", "#60A5FA", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Vintage Stonewash", "#60A5FA", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-shirts",
            "VASTRA Mandarin Collar Pintuck Cotton Blouse",
            "women-shirts-7-vastra-mandarin-collar-pintuck",
            "Delicate vertical pintucks down the chest with bib panel and mother-of-pearl buttons.",
            "VASTRA Heritage",
            new BigDecimal("3199.00"),
            new BigDecimal("1899.00"),
            61,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://live.staticflickr.com/8643/16658704297_3e237b71d7.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Antique White", "#F8FAFC", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Antique White", "#F8FAFC", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Antique White", "#F8FAFC", 15), new FashionCatalogSeeder.VariantSeedItem("XL", "Antique White", "#F8FAFC", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-shirts",
            "VASTRA Satin Evening Wrap Shirt",
            "women-shirts-8-vastra-satin-evening-wrap-shir",
            "Fluid liquid satin with wrap-around silhouette and tie belt that emphasizes the waist.",
            "VASTRA Atelier",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            57,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/8709/16246029543_32e2535cb5_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Champagne Gold", "#FDE68A", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Champagne Gold", "#FDE68A", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Champagne Gold", "#FDE68A", 19))
        ));

        // Category: women-jeans
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jeans",
            "VASTRA High-Rise Vintage Straight Jeans",
            "women-jeans-1-vastra-high-rise-vintage-strai",
            "Classic 100% rigid cotton denim featuring flattering high rise and straight leg cut.",
            "VASTRA Denim Co.",
            new BigDecimal("4499.00"),
            new BigDecimal("2799.00"),
            360,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1541099649105-f69ad21f3246?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1541099649105-f69ad21f3246?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Vintage Indigo", "#2563EB", 24), new FashionCatalogSeeder.VariantSeedItem("26", "Mid Blue", "#3B82F6", 24), new FashionCatalogSeeder.VariantSeedItem("26", "Faded Black", "#374151", 24), new FashionCatalogSeeder.VariantSeedItem("28", "Vintage Indigo", "#2563EB", 24), new FashionCatalogSeeder.VariantSeedItem("28", "Mid Blue", "#3B82F6", 24), new FashionCatalogSeeder.VariantSeedItem("28", "Faded Black", "#374151", 24), new FashionCatalogSeeder.VariantSeedItem("30", "Vintage Indigo", "#2563EB", 24), new FashionCatalogSeeder.VariantSeedItem("30", "Mid Blue", "#3B82F6", 24), new FashionCatalogSeeder.VariantSeedItem("30", "Faded Black", "#374151", 24), new FashionCatalogSeeder.VariantSeedItem("32", "Vintage Indigo", "#2563EB", 24), new FashionCatalogSeeder.VariantSeedItem("32", "Mid Blue", "#3B82F6", 24), new FashionCatalogSeeder.VariantSeedItem("32", "Faded Black", "#374151", 24), new FashionCatalogSeeder.VariantSeedItem("34", "Vintage Indigo", "#2563EB", 24), new FashionCatalogSeeder.VariantSeedItem("34", "Mid Blue", "#3B82F6", 24), new FashionCatalogSeeder.VariantSeedItem("34", "Faded Black", "#374151", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jeans",
            "VASTRA Wide-Leg Palazzo Denim Trousers",
            "women-jeans-2-vastra-wide-leg-palazzo-denim-",
            "Dramatic ultra-wide leg sweeping down to pooled hems with tailored trouser waistband.",
            "VASTRA Studio",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            224,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://images.unsplash.com/photo-1584370848010-d7fe6bc767ec?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1584370848010-d7fe6bc767ec?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Light Stonewash", "#93C5FD", 28), new FashionCatalogSeeder.VariantSeedItem("26", "Raw Dark Indigo", "#1E3A8A", 28), new FashionCatalogSeeder.VariantSeedItem("28", "Light Stonewash", "#93C5FD", 28), new FashionCatalogSeeder.VariantSeedItem("28", "Raw Dark Indigo", "#1E3A8A", 28), new FashionCatalogSeeder.VariantSeedItem("30", "Light Stonewash", "#93C5FD", 28), new FashionCatalogSeeder.VariantSeedItem("30", "Raw Dark Indigo", "#1E3A8A", 28), new FashionCatalogSeeder.VariantSeedItem("32", "Light Stonewash", "#93C5FD", 28), new FashionCatalogSeeder.VariantSeedItem("32", "Raw Dark Indigo", "#1E3A8A", 28))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jeans",
            "VASTRA Flare 70s Heritage Bell-Bottom Jeans",
            "women-jeans-3-vastra-flare-70s-heritage-bell",
            "Fitted through thigh and opening into an exaggerated flare with contrast gold topstitching.",
            "VASTRA Denim Co.",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            128,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a9/Imani-bahati-woman-wearing-distressed-blue-denim-jeans-sitting-on-floor.jpg/960px-Imani-bahati-woman-wearing-distressed-blue-denim-jeans-sitting-on-floor.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Medium Blue", "#1D4ED8", 32), new FashionCatalogSeeder.VariantSeedItem("28", "Medium Blue", "#1D4ED8", 32), new FashionCatalogSeeder.VariantSeedItem("30", "Medium Blue", "#1D4ED8", 32), new FashionCatalogSeeder.VariantSeedItem("32", "Medium Blue", "#1D4ED8", 32))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jeans",
            "VASTRA Sculpting Skinny High-Waist Jeans",
            "women-jeans-4-vastra-sculpting-skinny-high-w",
            "Four-way high-recovery power stretch denim that lifts and contours without sagging.",
            "VASTRA Denim Co.",
            new BigDecimal("3799.00"),
            new BigDecimal("2299.00"),
            360,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a1/Laughing_woman_in_jean_jacket_%28Unsplash%29.jpg/960px-Laughing_woman_in_jean_jacket_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Jet Black", "#000000", 36), new FashionCatalogSeeder.VariantSeedItem("26", "Dark Rinse", "#172554", 36), new FashionCatalogSeeder.VariantSeedItem("28", "Jet Black", "#000000", 36), new FashionCatalogSeeder.VariantSeedItem("28", "Dark Rinse", "#172554", 36), new FashionCatalogSeeder.VariantSeedItem("30", "Jet Black", "#000000", 36), new FashionCatalogSeeder.VariantSeedItem("30", "Dark Rinse", "#172554", 36), new FashionCatalogSeeder.VariantSeedItem("32", "Jet Black", "#000000", 36), new FashionCatalogSeeder.VariantSeedItem("32", "Dark Rinse", "#172554", 36), new FashionCatalogSeeder.VariantSeedItem("34", "Jet Black", "#000000", 36), new FashionCatalogSeeder.VariantSeedItem("34", "Dark Rinse", "#172554", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jeans",
            "VASTRA Slouchy Mom Fit Tapered Jeans",
            "women-jeans-5-vastra-slouchy-mom-fit-tapered",
            "High-waisted fit with relaxed room around the hips and subtle taper down to ankle.",
            "VASTRA Street",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            60,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/7/76/Woman_in_ripped_jeans_%28Unsplash%29.jpg/960px-Woman_in_ripped_jeans_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Bleached Light Blue", "#BAE6FD", 15), new FashionCatalogSeeder.VariantSeedItem("28", "Bleached Light Blue", "#BAE6FD", 15), new FashionCatalogSeeder.VariantSeedItem("30", "Bleached Light Blue", "#BAE6FD", 15), new FashionCatalogSeeder.VariantSeedItem("32", "Bleached Light Blue", "#BAE6FD", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jeans",
            "VASTRA Raw Hem Cropped Flare Denim",
            "women-jeans-6-vastra-raw-hem-cropped-flare-d",
            "Ankle-skimming cropped silhouette with authentic feathered raw edge fringe.",
            "VASTRA Denim Co.",
            new BigDecimal("3899.00"),
            new BigDecimal("2399.00"),
            76,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c2/Deepness_%28Unsplash%29.jpg/960px-Deepness_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Washed Black", "#1F2937", 19), new FashionCatalogSeeder.VariantSeedItem("28", "Washed Black", "#1F2937", 19), new FashionCatalogSeeder.VariantSeedItem("30", "Washed Black", "#1F2937", 19), new FashionCatalogSeeder.VariantSeedItem("32", "Washed Black", "#1F2937", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jeans",
            "VASTRA Carpenter Wide Leg Utility Jeans",
            "women-jeans-7-vastra-carpenter-wide-leg-util",
            "Side tool loop and utility pockets crafted in heavy natural ecru drill denim.",
            "VASTRA Street",
            new BigDecimal("4599.00"),
            new BigDecimal("2899.00"),
            92,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://live.staticflickr.com/3499/3745782583_641534340d.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Ecru Natural", "#F5F5F4", 23), new FashionCatalogSeeder.VariantSeedItem("28", "Ecru Natural", "#F5F5F4", 23), new FashionCatalogSeeder.VariantSeedItem("30", "Ecru Natural", "#F5F5F4", 23), new FashionCatalogSeeder.VariantSeedItem("32", "Ecru Natural", "#F5F5F4", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jeans",
            "VASTRA Clean Press-Crease Dark Indigo Denim",
            "women-jeans-8-vastra-clean-press-crease-dark",
            "Front stitched press crease for an elevated business-casual trouser appearance.",
            "VASTRA Atelier",
            new BigDecimal("5299.00"),
            new BigDecimal("3399.00"),
            108,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/185/433509741_88f6d807fe.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Deep Indigo", "#0F172A", 27), new FashionCatalogSeeder.VariantSeedItem("28", "Deep Indigo", "#0F172A", 27), new FashionCatalogSeeder.VariantSeedItem("30", "Deep Indigo", "#0F172A", 27), new FashionCatalogSeeder.VariantSeedItem("32", "Deep Indigo", "#0F172A", 27))
        ));

        // Category: women-trousers
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-trousers",
            "VASTRA Fluid Crepe High-Waist Palazzo Trousers",
            "women-trousers-1-vastra-fluid-crepe-high-waist-",
            "Deep front pleats with flowing wide leg drape and concealed side zip closure.",
            "VASTRA Studio",
            new BigDecimal("4499.00"),
            new BigDecimal("2799.00"),
            465,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1594633312681-425c7b97ccd1?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1594633312681-425c7b97ccd1?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Oatmeal Beige", "#E7E5E4", 31), new FashionCatalogSeeder.VariantSeedItem("26", "Pitch Black", "#000000", 31), new FashionCatalogSeeder.VariantSeedItem("26", "Emerald", "#064E3B", 31), new FashionCatalogSeeder.VariantSeedItem("28", "Oatmeal Beige", "#E7E5E4", 31), new FashionCatalogSeeder.VariantSeedItem("28", "Pitch Black", "#000000", 31), new FashionCatalogSeeder.VariantSeedItem("28", "Emerald", "#064E3B", 31), new FashionCatalogSeeder.VariantSeedItem("30", "Oatmeal Beige", "#E7E5E4", 31), new FashionCatalogSeeder.VariantSeedItem("30", "Pitch Black", "#000000", 31), new FashionCatalogSeeder.VariantSeedItem("30", "Emerald", "#064E3B", 31), new FashionCatalogSeeder.VariantSeedItem("32", "Oatmeal Beige", "#E7E5E4", 31), new FashionCatalogSeeder.VariantSeedItem("32", "Pitch Black", "#000000", 31), new FashionCatalogSeeder.VariantSeedItem("32", "Emerald", "#064E3B", 31), new FashionCatalogSeeder.VariantSeedItem("34", "Oatmeal Beige", "#E7E5E4", 31), new FashionCatalogSeeder.VariantSeedItem("34", "Pitch Black", "#000000", 31), new FashionCatalogSeeder.VariantSeedItem("34", "Emerald", "#064E3B", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-trousers",
            "VASTRA Tailored Cigarette Ankle Pants",
            "women-trousers-2-vastra-tailored-cigarette-ankl",
            "Sleek cropped silhouette featuring pressed centre crease and subtle ankle slits.",
            "VASTRA Tailored",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            280,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://live.staticflickr.com/3838/15297988706_41a2fcbf78_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Navy Blue", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("26", "Charcoal Grey", "#374151", 35), new FashionCatalogSeeder.VariantSeedItem("28", "Navy Blue", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("28", "Charcoal Grey", "#374151", 35), new FashionCatalogSeeder.VariantSeedItem("30", "Navy Blue", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("30", "Charcoal Grey", "#374151", 35), new FashionCatalogSeeder.VariantSeedItem("32", "Navy Blue", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("32", "Charcoal Grey", "#374151", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-trousers",
            "VASTRA Linen-Blend Wide-Leg Resort Pants",
            "women-trousers-3-vastra-linen-blend-wide-leg-re",
            "Breezy elasticated high waistband with braided drawstring and airy relaxed fit.",
            "VASTRA Studio",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            306,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://live.staticflickr.com/7623/16774822122_e01a7a2c01_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Natural Flax", "#D4C5B9", 38), new FashionCatalogSeeder.VariantSeedItem("S", "White", "#FFFFFF", 38), new FashionCatalogSeeder.VariantSeedItem("M", "Natural Flax", "#D4C5B9", 38), new FashionCatalogSeeder.VariantSeedItem("M", "White", "#FFFFFF", 38), new FashionCatalogSeeder.VariantSeedItem("L", "Natural Flax", "#D4C5B9", 38), new FashionCatalogSeeder.VariantSeedItem("L", "White", "#FFFFFF", 38), new FashionCatalogSeeder.VariantSeedItem("XL", "Natural Flax", "#D4C5B9", 39), new FashionCatalogSeeder.VariantSeedItem("XL", "White", "#FFFFFF", 39))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-trousers",
            "VASTRA High-Rise Satin Fluid Evening Pants",
            "women-trousers-4-vastra-high-rise-satin-fluid-e",
            "Sumptuous heavy silk-satin with liquid drape, flat front, and elongated leg cut.",
            "VASTRA Black Label",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            144,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://live.staticflickr.com/363/18696337674_5a76aa8ae2_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Champagne", "#FDE68A", 18), new FashionCatalogSeeder.VariantSeedItem("26", "Black", "#0A0A0A", 18), new FashionCatalogSeeder.VariantSeedItem("28", "Champagne", "#FDE68A", 18), new FashionCatalogSeeder.VariantSeedItem("28", "Black", "#0A0A0A", 18), new FashionCatalogSeeder.VariantSeedItem("30", "Champagne", "#FDE68A", 18), new FashionCatalogSeeder.VariantSeedItem("30", "Black", "#0A0A0A", 18), new FashionCatalogSeeder.VariantSeedItem("32", "Champagne", "#FDE68A", 18), new FashionCatalogSeeder.VariantSeedItem("32", "Black", "#0A0A0A", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-trousers",
            "VASTRA Stretch Ponte Knit Skinny Trousers",
            "women-trousers-5-vastra-stretch-ponte-knit-skin",
            "Heavyweight double-knit ponte offering structure of trousers with ease of leggings.",
            "VASTRA Modern",
            new BigDecimal("2999.00"),
            new BigDecimal("1799.00"),
            85,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://live.staticflickr.com/7793/17201329160_6ccd7f5fc0_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Dark Black", "#111827", 21), new FashionCatalogSeeder.VariantSeedItem("M", "Dark Black", "#111827", 21), new FashionCatalogSeeder.VariantSeedItem("L", "Dark Black", "#111827", 21), new FashionCatalogSeeder.VariantSeedItem("XL", "Dark Black", "#111827", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-trousers",
            "VASTRA Houndstooth Tailored Wool Pants",
            "women-trousers-6-vastra-houndstooth-tailored-wo",
            "Micro-check pattern with extended waistband tab and back welt pockets.",
            "VASTRA Atelier",
            new BigDecimal("4799.00"),
            new BigDecimal("2999.00"),
            104,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://live.staticflickr.com/7639/17037836499_9be7369a0b_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Monochrome Houndstooth", "#4B5563", 26), new FashionCatalogSeeder.VariantSeedItem("28", "Monochrome Houndstooth", "#4B5563", 26), new FashionCatalogSeeder.VariantSeedItem("30", "Monochrome Houndstooth", "#4B5563", 26), new FashionCatalogSeeder.VariantSeedItem("32", "Monochrome Houndstooth", "#4B5563", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-trousers",
            "VASTRA Pleated Cargo Wide-Leg Pants",
            "women-trousers-7-vastra-pleated-cargo-wide-leg-",
            "Hybrid tailored trousers featuring flush utility side cargo pockets with snap flap.",
            "VASTRA Street",
            new BigDecimal("4199.00"),
            new BigDecimal("2599.00"),
            120,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://live.staticflickr.com/273/19318843205_9ed3653b91_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Sage Olive", "#4B5320", 30), new FashionCatalogSeeder.VariantSeedItem("28", "Sage Olive", "#4B5320", 30), new FashionCatalogSeeder.VariantSeedItem("30", "Sage Olive", "#4B5320", 30), new FashionCatalogSeeder.VariantSeedItem("32", "Sage Olive", "#4B5320", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-trousers",
            "VASTRA Belted Paperbag Waist Trousers",
            "women-trousers-8-vastra-belted-paperbag-waist-t",
            "Gathered high-rise paperbag waist with matching tie belt and tapered ankle cuffs.",
            "VASTRA Studio",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            99,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/3803/19318843135_781d2d9551_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Camel Tan", "#B45309", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Camel Tan", "#B45309", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Camel Tan", "#B45309", 33))
        ));

        // Category: women-skirts
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-skirts",
            "VASTRA Sunray Pleated Metallic Midi Skirt",
            "women-skirts-1-vastra-sunray-pleated-metallic",
            "Permanent knife pleats with shimmering liquid metallic sheen and elastic waistband.",
            "VASTRA Studio",
            new BigDecimal("4499.00"),
            new BigDecimal("2799.00"),
            333,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1583496661160-fb5886a0aaaa?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1583496661160-fb5886a0aaaa?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Liquid Gold", "#CA8A04", 37), new FashionCatalogSeeder.VariantSeedItem("S", "Silver Shimmer", "#E2E8F0", 37), new FashionCatalogSeeder.VariantSeedItem("S", "Emerald", "#047857", 37), new FashionCatalogSeeder.VariantSeedItem("M", "Liquid Gold", "#CA8A04", 37), new FashionCatalogSeeder.VariantSeedItem("M", "Silver Shimmer", "#E2E8F0", 37), new FashionCatalogSeeder.VariantSeedItem("M", "Emerald", "#047857", 37), new FashionCatalogSeeder.VariantSeedItem("L", "Liquid Gold", "#CA8A04", 37), new FashionCatalogSeeder.VariantSeedItem("L", "Silver Shimmer", "#E2E8F0", 37), new FashionCatalogSeeder.VariantSeedItem("L", "Emerald", "#047857", 37))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-skirts",
            "VASTRA Bias-Cut Silk Satin Midi Skirt",
            "women-skirts-2-vastra-bias-cut-silk-satin-mid",
            "Iconic 90s silhouette cut on the bias to drape gracefully over the hips down to calves.",
            "VASTRA Atelier",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            130,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/5/52/Blonde_woman_in_a_skirt_at_sunset_%28Unsplash%29.jpg/960px-Blonde_woman_in_a_skirt_at_sunset_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Champagne Cream", "#FEF3C7", 17), new FashionCatalogSeeder.VariantSeedItem("XS", "Midnight Black", "#000000", 17), new FashionCatalogSeeder.VariantSeedItem("S", "Champagne Cream", "#FEF3C7", 16), new FashionCatalogSeeder.VariantSeedItem("S", "Midnight Black", "#000000", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Champagne Cream", "#FEF3C7", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Midnight Black", "#000000", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Champagne Cream", "#FEF3C7", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Midnight Black", "#000000", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-skirts",
            "VASTRA Tailored Wool Blend Pencil Skirt",
            "women-skirts-3-vastra-tailored-wool-blend-pen",
            "Structured knee-length skirt with rear walking vent and concealed back zipper.",
            "VASTRA Tailored",
            new BigDecimal("3799.00"),
            new BigDecimal("2299.00"),
            168,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/61/Fashionable_woman_in_a_skirt_%28Unsplash%29.jpg/960px-Fashionable_woman_in_a_skirt_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Charcoal Pinstripe", "#374151", 21), new FashionCatalogSeeder.VariantSeedItem("26", "Classic Navy", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("28", "Charcoal Pinstripe", "#374151", 21), new FashionCatalogSeeder.VariantSeedItem("28", "Classic Navy", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("30", "Charcoal Pinstripe", "#374151", 21), new FashionCatalogSeeder.VariantSeedItem("30", "Classic Navy", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("32", "Charcoal Pinstripe", "#374151", 21), new FashionCatalogSeeder.VariantSeedItem("32", "Classic Navy", "#1E3A8A", 21))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-skirts",
            "VASTRA Tiered Ruffled Chiffon Floral Skirt",
            "women-skirts-4-vastra-tiered-ruffled-chiffon-",
            "Romantic cascading tiers of floral chiffon with asymmetric hem and delicate lining.",
            "VASTRA Studio",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            72,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d3/On_her_way_in_style_%28Unsplash%29.jpg/960px-On_her_way_in_style_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Blush Floral", "#FBCFE8", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Blush Floral", "#FBCFE8", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Blush Floral", "#FBCFE8", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-skirts",
            "VASTRA Asymmetric Wrap Mini Skirt in Crepe",
            "women-skirts-5-vastra-asymmetric-wrap-mini-sk",
            "Modern overlapping architectural wrap panel with silver D-ring buckle accent.",
            "VASTRA Modern",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            226,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/0/03/Woman_holding_out_her_skirt_%28Unsplash%29.jpg/960px-Woman_holding_out_her_skirt_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Onyx Black", "#111827", 29), new FashionCatalogSeeder.VariantSeedItem("XS", "Cobalt", "#1D4ED8", 29), new FashionCatalogSeeder.VariantSeedItem("S", "Onyx Black", "#111827", 28), new FashionCatalogSeeder.VariantSeedItem("S", "Cobalt", "#1D4ED8", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Onyx Black", "#111827", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Cobalt", "#1D4ED8", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Onyx Black", "#111827", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Cobalt", "#1D4ED8", 28))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-skirts",
            "VASTRA Rigid Denim Maxi Skirt with Front Slit",
            "women-skirts-6-vastra-rigid-denim-maxi-skirt-",
            "Trending floor-length denim maxi with high front slit and classic 5-pocket styling.",
            "VASTRA Denim Co.",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            132,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4b/Woman_in_a_field_%28Unsplash%29.jpg/960px-Woman_in_a_field_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Vintage Stonewash", "#3B82F6", 33), new FashionCatalogSeeder.VariantSeedItem("28", "Vintage Stonewash", "#3B82F6", 33), new FashionCatalogSeeder.VariantSeedItem("30", "Vintage Stonewash", "#3B82F6", 33), new FashionCatalogSeeder.VariantSeedItem("32", "Vintage Stonewash", "#3B82F6", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-skirts",
            "VASTRA A-Line Button-Front Suede Skirt",
            "women-skirts-7-vastra-a-line-button-front-sue",
            "Supple faux suede with brass snap buttons down the front and tailored pockets.",
            "VASTRA Heritage",
            new BigDecimal("3599.00"),
            new BigDecimal("2199.00"),
            108,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://live.staticflickr.com/5285/5302653715_3b608ab3e6.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Cognac Tan", "#92400E", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Cognac Tan", "#92400E", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Cognac Tan", "#92400E", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-skirts",
            "VASTRA Knitted Ribbed Column Maxi Skirt",
            "women-skirts-8-vastra-knitted-ribbed-column-m",
            "Vertical rib knit column skirt with elasticated waist and flattering ankle sweep.",
            "VASTRA Studio",
            new BigDecimal("3699.00"),
            new BigDecimal("2299.00"),
            45,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/5047/5302653829_dbee523dd5.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Oatmeal Melange", "#D6D3D1", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Oatmeal Melange", "#D6D3D1", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Oatmeal Melange", "#D6D3D1", 15))
        ));

        // Category: women-co-ord-sets
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-co-ord-sets",
            "VASTRA Linen Blazer & Tailored Shorts Set",
            "women-co-ord-sets-1-vastra-linen-blazer-and-tailor",
            "Two-piece resort set with single-breasted linen blazer and matching pleated shorts.",
            "VASTRA Studio",
            new BigDecimal("7999.00"),
            new BigDecimal("4999.00"),
            114,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Natural Flax", "#E2D9CC", 19), new FashionCatalogSeeder.VariantSeedItem("S", "Sky Blue", "#93C5FD", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Natural Flax", "#E2D9CC", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Sky Blue", "#93C5FD", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Natural Flax", "#E2D9CC", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Sky Blue", "#93C5FD", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-co-ord-sets",
            "VASTRA Ribbed Knit Cardigan & Midi Skirt Set",
            "women-co-ord-sets-2-vastra-ribbed-knit-cardigan-an",
            "Luxurious ribbed modal-wool twinset with button-down cardigan and column skirt.",
            "VASTRA Atelier",
            new BigDecimal("6999.00"),
            new BigDecimal("4499.00"),
            138,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4d/Grijs-beige_broek_en_blazer%2C_objectnr_68355-1-2.JPG/960px-Grijs-beige_broek_en_blazer%2C_objectnr_68355-1-2.JPG?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Camel Tan", "#B45309", 23), new FashionCatalogSeeder.VariantSeedItem("S", "Black Onyx", "#111827", 23), new FashionCatalogSeeder.VariantSeedItem("M", "Camel Tan", "#B45309", 23), new FashionCatalogSeeder.VariantSeedItem("M", "Black Onyx", "#111827", 23), new FashionCatalogSeeder.VariantSeedItem("L", "Camel Tan", "#B45309", 23), new FashionCatalogSeeder.VariantSeedItem("L", "Black Onyx", "#111827", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-co-ord-sets",
            "VASTRA Satin Camisole & Wide-Leg Pants Set",
            "women-co-ord-sets-3-vastra-satin-camisole-and-wide",
            "Effortless evening lounge co-ord crafted from lustrous silk-touch liquid satin.",
            "VASTRA Black Label",
            new BigDecimal("6499.00"),
            new BigDecimal("3999.00"),
            218,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://images.unsplash.com/photo-1517445312882-bc9910d016b7?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1517445312882-bc9910d016b7?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Emerald Green", "#064E3B", 28), new FashionCatalogSeeder.VariantSeedItem("XS", "Rose Champagne", "#FBCFE8", 28), new FashionCatalogSeeder.VariantSeedItem("S", "Emerald Green", "#064E3B", 27), new FashionCatalogSeeder.VariantSeedItem("S", "Rose Champagne", "#FBCFE8", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Emerald Green", "#064E3B", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Rose Champagne", "#FBCFE8", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Emerald Green", "#064E3B", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Rose Champagne", "#FBCFE8", 27))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-co-ord-sets",
            "VASTRA Tweed Cropped Jacket & Skort Set",
            "women-co-ord-sets-4-vastra-tweed-cropped-jacket-an",
            "Houndstooth textured bouclé tweed cropped jacket paired with matching wrap skort.",
            "VASTRA Atelier",
            new BigDecimal("8499.00"),
            new BigDecimal("5499.00"),
            93,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://images.unsplash.com/photo-1509631179647-0177331693ae?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1509631179647-0177331693ae?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Black/White Tweed", "#1F2937", 31), new FashionCatalogSeeder.VariantSeedItem("M", "Black/White Tweed", "#1F2937", 31), new FashionCatalogSeeder.VariantSeedItem("L", "Black/White Tweed", "#1F2937", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-co-ord-sets",
            "VASTRA Printed Resort Crop Top & Maxi Skirt",
            "women-co-ord-sets-5-vastra-printed-resort-crop-top",
            "Vibrant botanical print bandeau top with dramatic matching tiered maxi skirt.",
            "VASTRA Studio",
            new BigDecimal("5999.00"),
            new BigDecimal("3799.00"),
            105,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://live.staticflickr.com/4108/5052326468_71b904d593_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Citrus Sunset", "#FB923C", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Citrus Sunset", "#FB923C", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Citrus Sunset", "#FB923C", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-co-ord-sets",
            "VASTRA Oversized Shirt & Drawstring Shorts Set",
            "women-co-ord-sets-6-vastra-oversized-shirt-and-dra",
            "Breathable crinkled cotton gauze co-ord designed for beach days and staycations.",
            "VASTRA Modern",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            264,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/7/78/Woman-sherbrooke_%28Unsplash%29.jpg/960px-Woman-sherbrooke_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Optic White", "#FFFFFF", 39), new FashionCatalogSeeder.VariantSeedItem("S", "Sage Green", "#84A98C", 39), new FashionCatalogSeeder.VariantSeedItem("M", "Optic White", "#FFFFFF", 39), new FashionCatalogSeeder.VariantSeedItem("M", "Sage Green", "#84A98C", 39), new FashionCatalogSeeder.VariantSeedItem("L", "Optic White", "#FFFFFF", 39), new FashionCatalogSeeder.VariantSeedItem("L", "Sage Green", "#84A98C", 39), new FashionCatalogSeeder.VariantSeedItem("XL", "Optic White", "#FFFFFF", 15), new FashionCatalogSeeder.VariantSeedItem("XL", "Sage Green", "#84A98C", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-co-ord-sets",
            "VASTRA Corset Top & Flared Trousers Set",
            "women-co-ord-sets-7-vastra-corset-top-and-flared-t",
            "Structured sweetheart boned corset with matching high-waisted tailored flared pants.",
            "VASTRA Black Label",
            new BigDecimal("7499.00"),
            new BigDecimal("4799.00"),
            54,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a3/Stylish_lady_on_rusty_metal_%28Unsplash_jrcrJWDywI4%29.jpg/960px-Stylish_lady_on_rusty_metal_%28Unsplash_jrcrJWDywI4%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Pitch Black", "#000000", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Pitch Black", "#000000", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Pitch Black", "#000000", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-co-ord-sets",
            "VASTRA Terry Towelling Polo & Shorts Set",
            "women-co-ord-sets-8-vastra-terry-towelling-polo-an",
            "Plush retro cotton terry lounge set with open collar and elasticated waist.",
            "VASTRA Active",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            66,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/7018/6418554683_78dbba4517.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Baby Blue", "#BAE6FD", 22), new FashionCatalogSeeder.VariantSeedItem("M", "Baby Blue", "#BAE6FD", 22), new FashionCatalogSeeder.VariantSeedItem("L", "Baby Blue", "#BAE6FD", 22))
        ));

        // Category: women-jumpsuits
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jumpsuits",
            "VASTRA Architectural Tailored Tuxedo Jumpsuit",
            "women-jumpsuits-1-vastra-architectural-tailored-",
            "Satin peak lapels, deep V-neckline, and sharp tailored cigarette pant bottoms.",
            "VASTRA Black Label",
            new BigDecimal("8999.00"),
            new BigDecimal("5699.00"),
            156,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://live.staticflickr.com/7025/6784214855_2a19612752.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Midnight Black", "#0A0A0A", 26), new FashionCatalogSeeder.VariantSeedItem("S", "Ivory White", "#FEF3C7", 26), new FashionCatalogSeeder.VariantSeedItem("M", "Midnight Black", "#0A0A0A", 26), new FashionCatalogSeeder.VariantSeedItem("M", "Ivory White", "#FEF3C7", 26), new FashionCatalogSeeder.VariantSeedItem("L", "Midnight Black", "#0A0A0A", 26), new FashionCatalogSeeder.VariantSeedItem("L", "Ivory White", "#FEF3C7", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jumpsuits",
            "VASTRA Wide-Leg Fluid Crepe Halter Jumpsuit",
            "women-jumpsuits-2-vastra-wide-leg-fluid-crepe-ha",
            "Dramatic backless halter cut with self-tie neck sash and cascading palazzo legs.",
            "VASTRA Atelier",
            new BigDecimal("7499.00"),
            new BigDecimal("4699.00"),
            180,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://live.staticflickr.com/4083/5051709693_2a96165c02_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Royal Emerald", "#047857", 30), new FashionCatalogSeeder.VariantSeedItem("S", "Ruby Red", "#991B1B", 30), new FashionCatalogSeeder.VariantSeedItem("M", "Royal Emerald", "#047857", 30), new FashionCatalogSeeder.VariantSeedItem("M", "Ruby Red", "#991B1B", 30), new FashionCatalogSeeder.VariantSeedItem("L", "Royal Emerald", "#047857", 30), new FashionCatalogSeeder.VariantSeedItem("L", "Ruby Red", "#991B1B", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jumpsuits",
            "VASTRA Belted Cotton Utility Boilersuit",
            "women-jumpsuits-3-vastra-belted-cotton-utility-b",
            "Structured twill with metallic zip front, patch cargo pockets, and D-ring buckle belt.",
            "VASTRA Street",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            274,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://live.staticflickr.com/2913/13916034012_3f6c0e5f4a.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Military Olive", "#3F4E28", 34), new FashionCatalogSeeder.VariantSeedItem("S", "Sand Beige", "#D4C5B9", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Military Olive", "#3F4E28", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Sand Beige", "#D4C5B9", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Military Olive", "#3F4E28", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Sand Beige", "#D4C5B9", 34), new FashionCatalogSeeder.VariantSeedItem("XL", "Military Olive", "#3F4E28", 35), new FashionCatalogSeeder.VariantSeedItem("XL", "Sand Beige", "#D4C5B9", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jumpsuits",
            "VASTRA Linen Button-Down Summer Jumpsuit",
            "women-jumpsuits-4-vastra-linen-button-down-summe",
            "Breezy pure linen with square neckline, wide shoulder straps, and cropped wide leg.",
            "VASTRA Studio",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            153,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://live.staticflickr.com/4124/5052330054_0e7397a442_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Terracotta", "#EA580C", 38), new FashionCatalogSeeder.VariantSeedItem("M", "Terracotta", "#EA580C", 38), new FashionCatalogSeeder.VariantSeedItem("L", "Terracotta", "#EA580C", 38), new FashionCatalogSeeder.VariantSeedItem("XL", "Terracotta", "#EA580C", 39))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jumpsuits",
            "VASTRA Strapless Sweetheart Bustier Romper",
            "women-jumpsuits-5-vastra-strapless-sweetheart-bu",
            "Structured boned bodice with pleated flared shorts and concealed back zip.",
            "VASTRA Modern",
            new BigDecimal("4499.00"),
            new BigDecimal("2799.00"),
            69,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://live.staticflickr.com/65535/49061033132_b807440d32.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Jet Black", "#000000", 18), new FashionCatalogSeeder.VariantSeedItem("S", "Jet Black", "#000000", 17), new FashionCatalogSeeder.VariantSeedItem("M", "Jet Black", "#000000", 17), new FashionCatalogSeeder.VariantSeedItem("L", "Jet Black", "#000000", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jumpsuits",
            "VASTRA Draped Cowl Back Silk Satin Jumpsuit",
            "women-jumpsuits-6-vastra-draped-cowl-back-silk-s",
            "Liquid satin with elegant low cowl back cutout and fluid tapered trouser legs.",
            "VASTRA Atelier",
            new BigDecimal("8299.00"),
            new BigDecimal("5199.00"),
            63,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/0/08/Turquoise_Jumpsuit_%28Unsplash%29.jpg/960px-Turquoise_Jumpsuit_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Champagne Gold", "#FDE68A", 21), new FashionCatalogSeeder.VariantSeedItem("M", "Champagne Gold", "#FDE68A", 21), new FashionCatalogSeeder.VariantSeedItem("L", "Champagne Gold", "#FDE68A", 21))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jumpsuits",
            "VASTRA Denim Zip-Front Slim Flare Jumpsuit",
            "women-jumpsuits-7-vastra-denim-zip-front-slim-fl",
            "70s-inspired stretch denim with exposed front ring zipper and flared leg hems.",
            "VASTRA Denim Co.",
            new BigDecimal("5999.00"),
            new BigDecimal("3799.00"),
            104,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://live.staticflickr.com/7056/13898748506_beb5810832_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("26", "Medium Indigo", "#2563EB", 26), new FashionCatalogSeeder.VariantSeedItem("28", "Medium Indigo", "#2563EB", 26), new FashionCatalogSeeder.VariantSeedItem("30", "Medium Indigo", "#2563EB", 26), new FashionCatalogSeeder.VariantSeedItem("32", "Medium Indigo", "#2563EB", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jumpsuits",
            "VASTRA One-Shoulder Draped Grecian Jumpsuit",
            "women-jumpsuits-8-vastra-one-shoulder-draped-gre",
            "Sculptural single-shoulder gather with asymmetric cape sleeve and wide trousers.",
            "VASTRA Black Label",
            new BigDecimal("7999.00"),
            new BigDecimal("4999.00"),
            87,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/4091/5051707161_2054bbbdce_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Navy Blue", "#1E3A8A", 29), new FashionCatalogSeeder.VariantSeedItem("M", "Navy Blue", "#1E3A8A", 29), new FashionCatalogSeeder.VariantSeedItem("L", "Navy Blue", "#1E3A8A", 29))
        ));

        // Category: women-kurtis
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-kurtis",
            "VASTRA Handcrafted Chanderi Silk Embroidered Kurti",
            "women-kurtis-1-vastra-handcrafted-chanderi-si",
            "Lustrous Chanderi silk with intricate zari thread neckline and scalloped sheer sleeves.",
            "VASTRA Heritage",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            504,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1583391733956-3750e0ff4e8b?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1583391733956-3750e0ff4e8b?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Teal Blue", "#0D9488", 33), new FashionCatalogSeeder.VariantSeedItem("S", "Dusty Rose", "#FDA4AF", 33), new FashionCatalogSeeder.VariantSeedItem("S", "Mustard Gold", "#CA8A04", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Teal Blue", "#0D9488", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Dusty Rose", "#FDA4AF", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Mustard Gold", "#CA8A04", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Teal Blue", "#0D9488", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Dusty Rose", "#FDA4AF", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Mustard Gold", "#CA8A04", 33), new FashionCatalogSeeder.VariantSeedItem("XL", "Teal Blue", "#0D9488", 34), new FashionCatalogSeeder.VariantSeedItem("XL", "Dusty Rose", "#FDA4AF", 34), new FashionCatalogSeeder.VariantSeedItem("XL", "Mustard Gold", "#CA8A04", 34), new FashionCatalogSeeder.VariantSeedItem("XXL", "Teal Blue", "#0D9488", 35), new FashionCatalogSeeder.VariantSeedItem("XXL", "Dusty Rose", "#FDA4AF", 35), new FashionCatalogSeeder.VariantSeedItem("XXL", "Mustard Gold", "#CA8A04", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-kurtis",
            "VASTRA Pure Mulmul Lucknowi Chikankari Kurta",
            "women-kurtis-2-vastra-pure-mulmul-lucknowi-ch",
            "Authentic hand-embroidered floral Chikankari motifs on soft lightweight mulmul cotton.",
            "VASTRA Heritage",
            new BigDecimal("4499.00"),
            new BigDecimal("2899.00"),
            298,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/8/89/Jyothika_Sahoo%2C_at_the_old_village_house_The_background_consists_of_stone_buildings%2C_suggesting_a_rural_or_traditional_setting.jpg/960px-Jyothika_Sahoo%2C_at_the_old_village_house_The_background_consists_of_stone_buildings%2C_suggesting_a_rural_or_traditional_setting.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Pristine White", "#FFFFFF", 37), new FashionCatalogSeeder.VariantSeedItem("S", "Powder Blue", "#BAE6FD", 37), new FashionCatalogSeeder.VariantSeedItem("M", "Pristine White", "#FFFFFF", 37), new FashionCatalogSeeder.VariantSeedItem("M", "Powder Blue", "#BAE6FD", 37), new FashionCatalogSeeder.VariantSeedItem("L", "Pristine White", "#FFFFFF", 37), new FashionCatalogSeeder.VariantSeedItem("L", "Powder Blue", "#BAE6FD", 37), new FashionCatalogSeeder.VariantSeedItem("XL", "Pristine White", "#FFFFFF", 38), new FashionCatalogSeeder.VariantSeedItem("XL", "Powder Blue", "#BAE6FD", 38))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-kurtis",
            "VASTRA Flared Anarkali Floor-Length Kurta",
            "women-kurtis-3-vastra-flared-anarkali-floor-l",
            "Dramatic 32-kali flared silhouette with gold foil border and potli button detailing.",
            "VASTRA Heritage",
            new BigDecimal("6499.00"),
            new BigDecimal("4199.00"),
            130,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/c/c6/Shivani_rajput_in_salwar.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Wine Red", "#831843", 16), new FashionCatalogSeeder.VariantSeedItem("S", "Emerald Green", "#064E3B", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Wine Red", "#831843", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Emerald Green", "#064E3B", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Wine Red", "#831843", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Emerald Green", "#064E3B", 16), new FashionCatalogSeeder.VariantSeedItem("XL", "Wine Red", "#831843", 17), new FashionCatalogSeeder.VariantSeedItem("XL", "Emerald Green", "#064E3B", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-kurtis",
            "VASTRA Straight Cut Printed Cotton Daily Kurti",
            "women-kurtis-4-vastra-straight-cut-printed-co",
            "Breathable pure cotton with traditional hand-block Bagru floral prints and side slits.",
            "VASTRA Studio",
            new BigDecimal("2299.00"),
            new BigDecimal("1399.00"),
            206,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://upload.wikimedia.org/wikipedia/commons/d/de/Siddi_woman_in_salwar_kameez_%2816094755333%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Indigo Blue", "#1E3A8A", 20), new FashionCatalogSeeder.VariantSeedItem("S", "Rust Orange", "#C2410C", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Indigo Blue", "#1E3A8A", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Rust Orange", "#C2410C", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Indigo Blue", "#1E3A8A", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Rust Orange", "#C2410C", 20), new FashionCatalogSeeder.VariantSeedItem("XL", "Indigo Blue", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("XL", "Rust Orange", "#C2410C", 21), new FashionCatalogSeeder.VariantSeedItem("XXL", "Indigo Blue", "#1E3A8A", 22), new FashionCatalogSeeder.VariantSeedItem("XXL", "Rust Orange", "#C2410C", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-kurtis",
            "VASTRA Angrakha Style Overlap Festive Kurti",
            "women-kurtis-5-vastra-angrakha-style-overlap-",
            "Traditional overlapping Angrakha neckline tied with decorative handmade fabric tassels.",
            "VASTRA Heritage",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            97,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b9/Ladies_kurta_green.jpg/960px-Ladies_kurta_green.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Turquoise Green", "#14B8A6", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Turquoise Green", "#14B8A6", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Turquoise Green", "#14B8A6", 24), new FashionCatalogSeeder.VariantSeedItem("XL", "Turquoise Green", "#14B8A6", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-kurtis",
            "VASTRA A-Line Rayon Embroidered Tunic Kurti",
            "women-kurtis-6-vastra-a-line-rayon-embroidere",
            "Modern Mandarin collar with threadwork placket and three-quarter roll-up sleeves.",
            "VASTRA Modern",
            new BigDecimal("2699.00"),
            new BigDecimal("1699.00"),
            113,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/31/Ladies_kurta_white.jpg/960px-Ladies_kurta_white.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Olive Green", "#4B5563", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Olive Green", "#4B5563", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Olive Green", "#4B5563", 28), new FashionCatalogSeeder.VariantSeedItem("XL", "Olive Green", "#4B5563", 29))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-kurtis",
            "VASTRA Mirror-Work Georgette Tiered Kurti",
            "women-kurtis-7-vastra-mirror-work-georgette-t",
            "Glistening mirror-work embellishments on flowy pleated tiers with inner cotton lining.",
            "VASTRA Heritage",
            new BigDecimal("4799.00"),
            new BigDecimal("2999.00"),
            96,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/d/dd/Ladies_kurta_with_leggings.jpg/960px-Ladies_kurta_with_leggings.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Sunny Yellow", "#FACC15", 32), new FashionCatalogSeeder.VariantSeedItem("M", "Sunny Yellow", "#FACC15", 32), new FashionCatalogSeeder.VariantSeedItem("L", "Sunny Yellow", "#FACC15", 32))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-kurtis",
            "VASTRA High-Low Asymmetric Silk Tunic",
            "women-kurtis-8-vastra-high-low-asymmetric-sil",
            "Contemporary modern silhouette with angled hemline, tailored collar, and pocket accents.",
            "VASTRA Modern",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            145,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/0/04/Girl_in_salwar_kameez.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Charcoal Black", "#1F2937", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Charcoal Black", "#1F2937", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Charcoal Black", "#1F2937", 36), new FashionCatalogSeeder.VariantSeedItem("XL", "Charcoal Black", "#1F2937", 37))
        ));

        // Category: women-ethnic-wear
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-ethnic-wear",
            "VASTRA Bespoke Zardozi Embroidered Velvet Lehenga",
            "women-ethnic-wear-1-vastra-bespoke-zardozi-embroid",
            "Heavy bridal lehenga with ornate gold zardozi embroidery, cancan flare, and net dupatta.",
            "VASTRA Heritage",
            new BigDecimal("29999.00"),
            new BigDecimal("19999.00"),
            46,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://upload.wikimedia.org/wikipedia/commons/0/01/Aditi_Rao_Hydari_at_Lakme_Fashion_Week_2017.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Royal Maroon", "#831843", 23), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Emerald Bridal", "#064E3B", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-ethnic-wear",
            "VASTRA Georgette Sharara Suit Set",
            "women-ethnic-wear-2-vastra-georgette-sharara-suit-",
            "Short peplum kurta with gota patti borders, voluminous layered sharara pants, and dupatta.",
            "VASTRA Heritage",
            new BigDecimal("8999.00"),
            new BigDecimal("5799.00"),
            154,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4f/Shalwar_kameez_%281710604%29.jpg/960px-Shalwar_kameez_%281710604%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Plum Purple", "#581C87", 19), new FashionCatalogSeeder.VariantSeedItem("S", "Rani Pink", "#DB2777", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Plum Purple", "#581C87", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Rani Pink", "#DB2777", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Plum Purple", "#581C87", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Rani Pink", "#DB2777", 19), new FashionCatalogSeeder.VariantSeedItem("XL", "Plum Purple", "#581C87", 20), new FashionCatalogSeeder.VariantSeedItem("XL", "Rani Pink", "#DB2777", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-ethnic-wear",
            "VASTRA Festive Silk Gharara Three-Piece Set",
            "women-ethnic-wear-3-vastra-festive-silk-gharara-th",
            "Lustrous Banarasi brocade short kurti paired with pleated knee-gathered gharara.",
            "VASTRA Heritage",
            new BigDecimal("9999.00"),
            new BigDecimal("6499.00"),
            69,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/6/68/Sonakshi_Lakme-Fashion-Week-2017-Day_2.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Tussar Gold", "#B45309", 23), new FashionCatalogSeeder.VariantSeedItem("M", "Tussar Gold", "#B45309", 23), new FashionCatalogSeeder.VariantSeedItem("L", "Tussar Gold", "#B45309", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-ethnic-wear",
            "VASTRA Floral Printed Organza Lehenga Set",
            "women-ethnic-wear-4-vastra-floral-printed-organza-",
            "Lightweight voluminous digital floral print skirt with sweetheart blouse and sheer dupatta.",
            "VASTRA Heritage",
            new BigDecimal("12999.00"),
            new BigDecimal("8499.00"),
            81,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://upload.wikimedia.org/wikipedia/commons/d/d9/Tamannaah_Bhatia_at_Lakme_Fashion_Week%2C2015.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Pastel Peach", "#FFEDD5", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Pastel Peach", "#FFEDD5", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Pastel Peach", "#FFEDD5", 27))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-ethnic-wear",
            "VASTRA Mirror-Work Peplum Kurti & Dhoti Set",
            "women-ethnic-wear-5-vastra-mirror-work-peplum-kurt",
            "Contemporary ethnic fusion with mirror-embellished peplum and pleated cowl dhoti pants.",
            "VASTRA Modern",
            new BigDecimal("7499.00"),
            new BigDecimal("4799.00"),
            93,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/5/57/Urvashi_Rautela_at_the_red_carpet_of_Lakme_Fashion_Week_2017_%2801%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Teal Blue", "#0F766E", 31), new FashionCatalogSeeder.VariantSeedItem("M", "Teal Blue", "#0F766E", 31), new FashionCatalogSeeder.VariantSeedItem("L", "Teal Blue", "#0F766E", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-ethnic-wear",
            "VASTRA Threadwork Embroidered Anarkali Gown",
            "women-ethnic-wear-6-vastra-threadwork-embroidered-",
            "Stately full-length formal anarkali gown with embellished bodice and sheer churidar sleeves.",
            "VASTRA Heritage",
            new BigDecimal("11999.00"),
            new BigDecimal("7699.00"),
            141,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/2/21/Shalwar_kameez_%281710606%29.jpg/960px-Shalwar_kameez_%281710606%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Midnight Navy", "#0F172A", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Midnight Navy", "#0F172A", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Midnight Navy", "#0F172A", 35), new FashionCatalogSeeder.VariantSeedItem("XL", "Midnight Navy", "#0F172A", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-ethnic-wear",
            "VASTRA Silk Brocade Crop Top & Skirt Set",
            "women-ethnic-wear-7-vastra-silk-brocade-crop-top-a",
            "Modern festive crop top with halter strap paired with high-waisted Banarasi flared skirt.",
            "VASTRA Modern",
            new BigDecimal("8499.00"),
            new BigDecimal("5299.00"),
            117,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/1/13/Shalwar_kameez_%281710609%29.jpg/960px-Shalwar_kameez_%281710609%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Royal Gold", "#D97706", 39), new FashionCatalogSeeder.VariantSeedItem("M", "Royal Gold", "#D97706", 39), new FashionCatalogSeeder.VariantSeedItem("L", "Royal Gold", "#D97706", 39))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-ethnic-wear",
            "VASTRA Bandhani Printed Festive Kurta Set",
            "women-ethnic-wear-8-vastra-bandhani-printed-festiv",
            "Authentic Rajasthani bandhani tie-dye pattern on soft silk blend with palazzo pants.",
            "VASTRA Heritage",
            new BigDecimal("6499.00"),
            new BigDecimal("3999.00"),
            73,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/f/f3/Woman_sitting_wearing_red_anarkali_dress.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Red Bandhani", "#DC2626", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Red Bandhani", "#DC2626", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Red Bandhani", "#DC2626", 18), new FashionCatalogSeeder.VariantSeedItem("XL", "Red Bandhani", "#DC2626", 19))
        ));

        // Category: women-sarees
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sarees",
            "VASTRA Handwoven Banarasi Katan Silk Saree",
            "women-sarees-1-vastra-handwoven-banarasi-kata",
            "Pure mulberry silk with real gold zari floral jaal weaving and rich pallu design.",
            "VASTRA Heritage",
            new BigDecimal("16999.00"),
            new BigDecimal("10999.00"),
            90,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1617627143750-d86bc21e42bb?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1617627143750-d86bc21e42bb?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Crimson Red", "#991B1B", 30), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Royal Blue", "#1E3A8A", 30), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Emerald Green", "#065F46", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sarees",
            "VASTRA Organza Tissue Embroidered Saree",
            "women-sarees-2-vastra-organza-tissue-embroide",
            "Translucent lightweight organza with delicate scalloped threadwork borders and unstitched blouse.",
            "VASTRA Atelier",
            new BigDecimal("7999.00"),
            new BigDecimal("4999.00"),
            68,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://images.unsplash.com/photo-1610030469983-98e550d6193c?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1610030469983-98e550d6193c?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Powder Pink", "#FBCFE8", 34), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Mint Sage", "#A7F3D0", 34))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sarees",
            "VASTRA Pure Kanjivaram Silk Saree with Temple Border",
            "women-sarees-3-vastra-pure-kanjivaram-silk-sa",
            "Traditional South Indian handloom silk with contrast korvai temple border and rich zari pallu.",
            "VASTRA Heritage",
            new BigDecimal("18999.00"),
            new BigDecimal("11999.00"),
            38,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/0/01/Full-body_photograph_of_Vaishnavi_Chouhan_in_saree%2C_Jaipur_%282025%29.jpg/960px-Full-body_photograph_of_Vaishnavi_Chouhan_in_saree%2C_Jaipur_%282025%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Mustard / Maroon", "#B45309", 38))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sarees",
            "VASTRA Modern Pre-Draped Ready-To-Wear Saree",
            "women-sarees-4-vastra-modern-pre-draped-ready",
            "Pre-stitched pleats with zip closure and metallic buckle belt for effortless 1-minute draping.",
            "VASTRA Modern",
            new BigDecimal("6999.00"),
            new BigDecimal("4499.00"),
            204,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/b/bc/Vaishnavi_Chouhan_during_a_portrait_shoot_in_saree%2C_Jaipur_%282025%29.jpg/960px-Vaishnavi_Chouhan_during_a_portrait_shoot_in_saree%2C_Jaipur_%282025%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Liquid Black", "#09090B", 34), new FashionCatalogSeeder.VariantSeedItem("S", "Wine Shimmer", "#831843", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Liquid Black", "#09090B", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Wine Shimmer", "#831843", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Liquid Black", "#09090B", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Wine Shimmer", "#831843", 34))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sarees",
            "VASTRA Hand-Block Chanderi Cotton Silk Saree",
            "women-sarees-5-vastra-hand-block-chanderi-cot",
            "Airy sheer cotton-silk weave featuring traditional geometric hand-block prints and zari patti.",
            "VASTRA Heritage",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            21,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://live.staticflickr.com/7114/6874556842_dcb60b76fa_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Indigo Block", "#1E40AF", 21))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sarees",
            "VASTRA Sequin Embellished Cocktail Georgette Saree",
            "women-sarees-6-vastra-sequin-embellished-cock",
            "Dazzling micro-sequin embroidery throughout fluid georgette fabric for evening receptions.",
            "VASTRA Black Label",
            new BigDecimal("8499.00"),
            new BigDecimal("5499.00"),
            25,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://live.staticflickr.com/119/311783229_c067c5ea4f.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Champagne Sequin", "#FDE68A", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sarees",
            "VASTRA Hand-Dyed Pure Silk Bandhani Saree",
            "women-sarees-7-vastra-hand-dyed-pure-silk-ban",
            "Intricate traditional tie-dye knotting with fine zari border crafted by master artisans.",
            "VASTRA Heritage",
            new BigDecimal("9499.00"),
            new BigDecimal("5999.00"),
            29,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://live.staticflickr.com/2492/4205030817_31a44dd5fb.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Scarlet Red", "#B91C1C", 29))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sarees",
            "VASTRA Minimalist Pleated Satin Crepe Saree",
            "women-sarees-8-vastra-minimalist-pleated-sati",
            "High-fashion plain monochrome fluid satin drape that catches the light with understated luxury.",
            "VASTRA Studio",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            33,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/3182/3060227422_109911fc04.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Pearl Ivory", "#FEF3C7", 33))
        ));

        // Category: women-jackets
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jackets",
            "VASTRA Double-Breasted Wool Trench Coat",
            "women-jackets-1-vastra-double-breasted-wool-tr",
            "Heavyweight virgin wool blend trench coat with storm flaps, belted waist, and horn buttons.",
            "VASTRA Atelier",
            new BigDecimal("11999.00"),
            new BigDecimal("7699.00"),
            234,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1485968579580-b6d095142e6e?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1485968579580-b6d095142e6e?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Camel Tan", "#B45309", 29), new FashionCatalogSeeder.VariantSeedItem("S", "Charcoal Wool", "#374151", 29), new FashionCatalogSeeder.VariantSeedItem("M", "Camel Tan", "#B45309", 29), new FashionCatalogSeeder.VariantSeedItem("M", "Charcoal Wool", "#374151", 29), new FashionCatalogSeeder.VariantSeedItem("L", "Camel Tan", "#B45309", 29), new FashionCatalogSeeder.VariantSeedItem("L", "Charcoal Wool", "#374151", 29), new FashionCatalogSeeder.VariantSeedItem("XL", "Camel Tan", "#B45309", 30), new FashionCatalogSeeder.VariantSeedItem("XL", "Charcoal Wool", "#374151", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jackets",
            "VASTRA Butter-Soft Lambskin Leather Biker",
            "women-jackets-2-vastra-butter-soft-lambskin-le",
            "Supple 100% lambskin with asymmetric silver zip, snap lapels, and tailored feminine fit.",
            "VASTRA Black Label",
            new BigDecimal("13999.00"),
            new BigDecimal("8999.00"),
            133,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://images.unsplash.com/photo-1539109136881-3be0616acf4b?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1539109136881-3be0616acf4b?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Obsidian Black", "#0A0A0A", 34), new FashionCatalogSeeder.VariantSeedItem("S", "Obsidian Black", "#0A0A0A", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Obsidian Black", "#0A0A0A", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Obsidian Black", "#0A0A0A", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jackets",
            "VASTRA Cropped Bouclé Tweed Jacket",
            "women-jackets-3-vastra-cropped-bouclé-tweed-ja",
            "Chanel-inspired collarless bouclé jacket with braided metallic trim and vintage pearl buttons.",
            "VASTRA Atelier",
            new BigDecimal("7999.00"),
            new BigDecimal("4999.00"),
            222,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://images.unsplash.com/photo-1483985988355-763728e1935b?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1483985988355-763728e1935b?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Cream White", "#FEF9C3", 37), new FashionCatalogSeeder.VariantSeedItem("S", "Black/Gold", "#18181B", 37), new FashionCatalogSeeder.VariantSeedItem("M", "Cream White", "#FEF9C3", 37), new FashionCatalogSeeder.VariantSeedItem("M", "Black/Gold", "#18181B", 37), new FashionCatalogSeeder.VariantSeedItem("L", "Cream White", "#FEF9C3", 37), new FashionCatalogSeeder.VariantSeedItem("L", "Black/Gold", "#18181B", 37))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jackets",
            "VASTRA Oversized Vintage Denim Jacket",
            "women-jackets-4-vastra-oversized-vintage-denim",
            "Drop-shoulder relaxed boyfriend fit in heavyweight stone-washed cotton denim.",
            "VASTRA Denim Co.",
            new BigDecimal("4499.00"),
            new BigDecimal("2899.00"),
            48,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://images.unsplash.com/photo-1539533018447-63fcce2678e3?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1539533018447-63fcce2678e3?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Light Vintage Wash", "#93C5FD", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Light Vintage Wash", "#93C5FD", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Light Vintage Wash", "#93C5FD", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jackets",
            "VASTRA Quilted Down Puffer Jacket",
            "women-jackets-5-vastra-quilted-down-puffer-jac",
            "Lightweight insulated puffer jacket with funnel stand collar and water-repellent shell.",
            "VASTRA Active",
            new BigDecimal("6499.00"),
            new BigDecimal("3999.00"),
            162,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/98/Fire_%28Unsplash%29.jpg/960px-Fire_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Glossy Black", "#111827", 21), new FashionCatalogSeeder.VariantSeedItem("XS", "Oatmeal", "#E7E5E4", 21), new FashionCatalogSeeder.VariantSeedItem("S", "Glossy Black", "#111827", 20), new FashionCatalogSeeder.VariantSeedItem("S", "Oatmeal", "#E7E5E4", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Glossy Black", "#111827", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Oatmeal", "#E7E5E4", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Glossy Black", "#111827", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Oatmeal", "#E7E5E4", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jackets",
            "VASTRA Cropped Satin Bomber Jacket",
            "women-jackets-6-vastra-cropped-satin-bomber-ja",
            "Lustrous flight satin with ribbed knit baseball collar and ruched sleeve seam details.",
            "VASTRA Street",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            72,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/6f/Girl_in_a_jacket_near_a_forest_%28Unsplash%29.jpg/960px-Girl_in_a_jacket_near_a_forest_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Sage Khaki", "#4B5320", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Sage Khaki", "#4B5320", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Sage Khaki", "#4B5320", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jackets",
            "VASTRA Structured Double-Breasted Blazer Jacket",
            "women-jackets-7-vastra-structured-double-breas",
            "Oversized tailored silhouette with sharp peak lapels and structured shoulder pads.",
            "VASTRA Tailored",
            new BigDecimal("7499.00"),
            new BigDecimal("4699.00"),
            84,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/1/1e/Hooded_woman_in_snow_%28Unsplash%29.jpg/960px-Hooded_woman_in_snow_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Raven Black", "#000000", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Raven Black", "#000000", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Raven Black", "#000000", 28))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jackets",
            "VASTRA Faux Shearling Aviator Jacket",
            "women-jackets-8-vastra-faux-shearling-aviator-",
            "Textured crinkled leatherette exterior with warm plush faux shearling lapels and lining.",
            "VASTRA Modern",
            new BigDecimal("8499.00"),
            new BigDecimal("5299.00"),
            96,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/d/dc/Woman_facing_a_field_%28Unsplash%29.jpg/960px-Woman_facing_a_field_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Chocolate Shearling", "#451A03", 32), new FashionCatalogSeeder.VariantSeedItem("M", "Chocolate Shearling", "#451A03", 32), new FashionCatalogSeeder.VariantSeedItem("L", "Chocolate Shearling", "#451A03", 32))
        ));

        // Category: women-sweaters
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sweaters",
            "VASTRA 100% Pure Cashmere Crewneck Jumper",
            "women-sweaters-1-vastra-100%-pure-cashmere-crew",
            "Luxurious 2-ply Mongolian cashmere with ribbed trims and relaxed featherweight drape.",
            "VASTRA Atelier",
            new BigDecimal("8999.00"),
            new BigDecimal("5799.00"),
            435,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1556905055-8f358a7a47b2?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1556905055-8f358a7a47b2?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Oatmeal Melange", "#E7E5E4", 37), new FashionCatalogSeeder.VariantSeedItem("XS", "Charcoal Grey", "#4B5563", 37), new FashionCatalogSeeder.VariantSeedItem("XS", "Baby Blue", "#BAE6FD", 37), new FashionCatalogSeeder.VariantSeedItem("S", "Oatmeal Melange", "#E7E5E4", 36), new FashionCatalogSeeder.VariantSeedItem("S", "Charcoal Grey", "#4B5563", 36), new FashionCatalogSeeder.VariantSeedItem("S", "Baby Blue", "#BAE6FD", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Oatmeal Melange", "#E7E5E4", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Charcoal Grey", "#4B5563", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Baby Blue", "#BAE6FD", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Oatmeal Melange", "#E7E5E4", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Charcoal Grey", "#4B5563", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Baby Blue", "#BAE6FD", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sweaters",
            "VASTRA Chunky Cable Knit Turtleneck Sweater",
            "women-sweaters-2-vastra-chunky-cable-knit-turtl",
            "Thick organic wool blend with oversized cable pattern, dropped shoulders, and cozy roll neck.",
            "VASTRA Studio",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            90,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d5/Pulling_sweater_over_her_head_%28Unsplash%29.jpg/960px-Pulling_sweater_over_her_head_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Cream Wool", "#FEF3C7", 15), new FashionCatalogSeeder.VariantSeedItem("S", "Forest Green", "#14532D", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Cream Wool", "#FEF3C7", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Forest Green", "#14532D", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Cream Wool", "#FEF3C7", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Forest Green", "#14532D", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sweaters",
            "VASTRA Ribbed Alpaca Blend Cardigan",
            "women-sweaters-3-vastra-ribbed-alpaca-blend-car",
            "Soft brushed alpaca knit with V-neckline and large tortoiseshell buttons.",
            "VASTRA Modern",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            114,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b9/Winter_Fashion_%28Unsplash%29.jpg/960px-Winter_Fashion_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Warm Taupe", "#A8A29E", 19), new FashionCatalogSeeder.VariantSeedItem("S", "Sage", "#84A98C", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Warm Taupe", "#A8A29E", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Sage", "#84A98C", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Warm Taupe", "#A8A29E", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Sage", "#84A98C", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sweaters",
            "VASTRA Off-The-Shoulder Slouchy Knit Sweater",
            "women-sweaters-4-vastra-off-the-shoulder-slouch",
            "Dramatic folded bardot neckline in lightweight mohair-blend yarn.",
            "VASTRA Studio",
            new BigDecimal("4499.00"),
            new BigDecimal("2799.00"),
            93,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a6/Woman_In_Nature_%28Unsplash%29.jpg/960px-Woman_In_Nature_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Blush Pink", "#FBCFE8", 24), new FashionCatalogSeeder.VariantSeedItem("S", "Blush Pink", "#FBCFE8", 23), new FashionCatalogSeeder.VariantSeedItem("M", "Blush Pink", "#FBCFE8", 23), new FashionCatalogSeeder.VariantSeedItem("L", "Blush Pink", "#FBCFE8", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sweaters",
            "VASTRA Cropped Fine-Knit Cardigan Top",
            "women-sweaters-5-vastra-cropped-fine-knit-cardi",
            "Fitted baby cardigan with delicate mother-of-pearl micro buttons to wear as a standalone top.",
            "VASTRA Street",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            109,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b5/Woman_and_stone-front_building_%28Unsplash%29.jpg/960px-Woman_and_stone-front_building_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Optic White", "#FFFFFF", 28), new FashionCatalogSeeder.VariantSeedItem("S", "Optic White", "#FFFFFF", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Optic White", "#FFFFFF", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Optic White", "#FFFFFF", 27))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sweaters",
            "VASTRA Half-Zip Polo Collar Wool Pullover",
            "women-sweaters-6-vastra-half-zip-polo-collar-wo",
            "Contemporary relaxed collar with chunky silver ring puller and ribbed cuffs.",
            "VASTRA Modern",
            new BigDecimal("4799.00"),
            new BigDecimal("2999.00"),
            93,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/36/Woman_aside_wooden_stairs_%28Unsplash%29.jpg/960px-Woman_aside_wooden_stairs_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Midnight Navy", "#1E3A8A", 31), new FashionCatalogSeeder.VariantSeedItem("M", "Midnight Navy", "#1E3A8A", 31), new FashionCatalogSeeder.VariantSeedItem("L", "Midnight Navy", "#1E3A8A", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sweaters",
            "VASTRA Striped Sailor Knit Wool Jumper",
            "women-sweaters-7-vastra-striped-sailor-knit-woo",
            "Nautical horizontal stripe pullover with button detailing across the left shoulder.",
            "VASTRA Heritage",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            105,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/95/Woman_holding_up_arms_%28Unsplash%29.jpg/960px-Woman_holding_up_arms_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Ecru / Navy", "#1E293B", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Ecru / Navy", "#1E293B", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Ecru / Navy", "#1E293B", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sweaters",
            "VASTRA Metallic Shimmer Open-Knit Sweater",
            "women-sweaters-8-vastra-metallic-shimmer-open-k",
            "Subtle gold lurex thread woven through an airy open-stitch knit for evening layering.",
            "VASTRA Atelier",
            new BigDecimal("4699.00"),
            new BigDecimal("2899.00"),
            117,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/2417/2213665637_3d23c1fc36.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Champagne Shimmer", "#FDE68A", 39), new FashionCatalogSeeder.VariantSeedItem("M", "Champagne Shimmer", "#FDE68A", 39), new FashionCatalogSeeder.VariantSeedItem("L", "Champagne Shimmer", "#FDE68A", 39))
        ));

        // Category: women-hoodies
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-hoodies",
            "VASTRA Cropped Heavyweight Fleece Hoodie",
            "women-hoodies-1-vastra-cropped-heavyweight-fle",
            "420 GSM organic cotton loopback with raw-edge cropped hem and double-lined hood.",
            "VASTRA Studio",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            219,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/b/bb/Valentines_day_%28Unsplash%29.jpg/960px-Valentines_day_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Washed Black", "#18181B", 19), new FashionCatalogSeeder.VariantSeedItem("XS", "Bone White", "#FAF5FF", 19), new FashionCatalogSeeder.VariantSeedItem("XS", "Dusty Rose", "#FDA4AF", 19), new FashionCatalogSeeder.VariantSeedItem("S", "Washed Black", "#18181B", 18), new FashionCatalogSeeder.VariantSeedItem("S", "Bone White", "#FAF5FF", 18), new FashionCatalogSeeder.VariantSeedItem("S", "Dusty Rose", "#FDA4AF", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Washed Black", "#18181B", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Bone White", "#FAF5FF", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Dusty Rose", "#FDA4AF", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Washed Black", "#18181B", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Bone White", "#FAF5FF", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Dusty Rose", "#FDA4AF", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-hoodies",
            "VASTRA Oversized Slouchy Relaxed Pullover",
            "women-hoodies-2-vastra-oversized-slouchy-relax",
            "Roomy cocoon silhouette with drop shoulders, ribbed trims, and kangaroo pouch.",
            "VASTRA Street",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            178,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://live.staticflickr.com/8176/8046044230_f8c8b97dde_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Heather Grey", "#9CA3AF", 22), new FashionCatalogSeeder.VariantSeedItem("S", "Sage Green", "#84A98C", 22), new FashionCatalogSeeder.VariantSeedItem("M", "Heather Grey", "#9CA3AF", 22), new FashionCatalogSeeder.VariantSeedItem("M", "Sage Green", "#84A98C", 22), new FashionCatalogSeeder.VariantSeedItem("L", "Heather Grey", "#9CA3AF", 22), new FashionCatalogSeeder.VariantSeedItem("L", "Sage Green", "#84A98C", 22), new FashionCatalogSeeder.VariantSeedItem("XL", "Heather Grey", "#9CA3AF", 23), new FashionCatalogSeeder.VariantSeedItem("XL", "Sage Green", "#84A98C", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-hoodies",
            "VASTRA Full-Zip Soft Modal Loungewear Hoodie",
            "women-hoodies-3-vastra-full-zip-soft-modal-lou",
            "Peach-soft modal French terry with sleek metal two-way zipper and clean drawstring.",
            "VASTRA Studio",
            new BigDecimal("3699.00"),
            new BigDecimal("2299.00"),
            105,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/d/db/M_%28Unsplash%29.jpg/960px-M_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Mocha Taupe", "#78350F", 27), new FashionCatalogSeeder.VariantSeedItem("S", "Mocha Taupe", "#78350F", 26), new FashionCatalogSeeder.VariantSeedItem("M", "Mocha Taupe", "#78350F", 26), new FashionCatalogSeeder.VariantSeedItem("L", "Mocha Taupe", "#78350F", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-hoodies",
            "VASTRA High-Neck Funnel Half-Zip Hoodie",
            "women-hoodies-4-vastra-high-neck-funnel-half-z",
            "High stand collar with quarter zipper, thumbhole cuffs, and hidden zipper pockets.",
            "VASTRA Active",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            90,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/e/e4/Swag_girl_%28Unsplash%29.jpg/960px-Swag_girl_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Stealth Slate", "#334155", 30), new FashionCatalogSeeder.VariantSeedItem("M", "Stealth Slate", "#334155", 30), new FashionCatalogSeeder.VariantSeedItem("L", "Stealth Slate", "#334155", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-hoodies",
            "VASTRA Embroidered Signature Script Hoodie",
            "women-hoodies-5-vastra-embroidered-signature-s",
            "Minimalist cursive tonal chest embroidery on ultra-soft combed fleece.",
            "VASTRA Street",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            137,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://live.staticflickr.com/7457/16596899555_ea9a9f7efd_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("XS", "Vanilla Cream", "#FEF08A", 35), new FashionCatalogSeeder.VariantSeedItem("S", "Vanilla Cream", "#FEF08A", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Vanilla Cream", "#FEF08A", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Vanilla Cream", "#FEF08A", 34))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-hoodies",
            "VASTRA Acid Wash Vintage Drop-Shoulder Hoodie",
            "women-hoodies-6-vastra-acid-wash-vintage-drop-",
            "Enzyme washed for high-low contrast distressing with distressed ribbed edges.",
            "VASTRA Street",
            new BigDecimal("3599.00"),
            new BigDecimal("2299.00"),
            114,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/4/44/Waterfall_View_%28Unsplash%29.jpg/960px-Waterfall_View_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Faded Charcoal", "#374151", 38), new FashionCatalogSeeder.VariantSeedItem("M", "Faded Charcoal", "#374151", 38), new FashionCatalogSeeder.VariantSeedItem("L", "Faded Charcoal", "#374151", 38))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-hoodies",
            "VASTRA Cashmere-Touch Knit Relaxed Hoodie",
            "women-hoodies-7-vastra-cashmere-touch-knit-rel",
            "Fine gauge seamless knit pullover hood combining luxury softness with casual comfort.",
            "VASTRA Atelier",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            51,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/38/Woman_holding_sparkler_%28Unsplash%29.jpg/960px-Woman_holding_sparkler_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Oatmeal", "#E7E5E4", 17), new FashionCatalogSeeder.VariantSeedItem("M", "Oatmeal", "#E7E5E4", 17), new FashionCatalogSeeder.VariantSeedItem("L", "Oatmeal", "#E7E5E4", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-hoodies",
            "VASTRA Oversized Graphic Back-Print Hoodie",
            "women-hoodies-8-vastra-oversized-graphic-back-",
            "Contemporary typographic editorial layout screenprinted across the back.",
            "VASTRA Street",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            63,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/65535/48232413832_02544c767f_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Jet Black", "#000000", 21), new FashionCatalogSeeder.VariantSeedItem("M", "Jet Black", "#000000", 21), new FashionCatalogSeeder.VariantSeedItem("L", "Jet Black", "#000000", 21))
        ));

        // Category: women-heels
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-heels",
            "VASTRA Sculptural 90mm Leather Stiletto Pumps",
            "women-heels-1-vastra-sculptural-90mm-leather",
            "Pointed toe in butter-soft Italian Nappa leather with cushioned memory foam ball-of-foot bed.",
            "VASTRA Footwear",
            new BigDecimal("6999.00"),
            new BigDecimal("4499.00"),
            420,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1535043934128-cf0b28d52f95?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1535043934128-cf0b28d52f95?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Obsidian Black", "#000000", 28), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Nude Blush", "#FCE7F3", 28), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Ruby Red", "#991B1B", 28), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Obsidian Black", "#000000", 28), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Nude Blush", "#FCE7F3", 28), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Ruby Red", "#991B1B", 28), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Obsidian Black", "#000000", 28), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Nude Blush", "#FCE7F3", 28), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Ruby Red", "#991B1B", 28), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Obsidian Black", "#000000", 28), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Nude Blush", "#FCE7F3", 28), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Ruby Red", "#991B1B", 28), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Obsidian Black", "#000000", 28), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Nude Blush", "#FCE7F3", 28), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Ruby Red", "#991B1B", 28))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-heels",
            "VASTRA Minimalist Ankle-Strap Block Heel Sandals",
            "women-heels-2-vastra-minimalist-ankle-strap-",
            "Barely-there tubular straps with square toe and sturdy 60mm block heel for day-to-night ease.",
            "VASTRA Footwear",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            256,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://images.unsplash.com/photo-1543163521-1bf539c55dd2?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Champagne Metallic", "#FDE68A", 32), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Jet Black", "#111827", 32), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Champagne Metallic", "#FDE68A", 32), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Jet Black", "#111827", 32), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Champagne Metallic", "#FDE68A", 32), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Jet Black", "#111827", 32), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Champagne Metallic", "#FDE68A", 32), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Jet Black", "#111827", 32))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-heels",
            "VASTRA Pointed Kitten Heel Slingback Mules",
            "women-heels-3-vastra-pointed-kitten-heel-sli",
            "Chic 45mm architectural kitten heel with adjustable elastic slingback and patent sheen.",
            "VASTRA Footwear",
            new BigDecimal("5999.00"),
            new BigDecimal("3799.00"),
            288,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/3f/Allyson_Johnson_2016_%28Unsplash%29.jpg/960px-Allyson_Johnson_2016_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Glossy Black", "#0A0A0A", 36), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Cherry Patent", "#7F1D1D", 36), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Glossy Black", "#0A0A0A", 36), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Cherry Patent", "#7F1D1D", 36), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Glossy Black", "#0A0A0A", 36), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Cherry Patent", "#7F1D1D", 36), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Glossy Black", "#0A0A0A", 36), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Cherry Patent", "#7F1D1D", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-heels",
            "VASTRA Platform Strappy Evening Stiletto Heels",
            "women-heels-4-vastra-platform-strappy-evenin",
            "110mm heel balanced with a 25mm front platform and criss-cross buckle ankle fastening.",
            "VASTRA Black Label",
            new BigDecimal("7499.00"),
            new BigDecimal("4799.00"),
            60,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/5/52/Caitlyn_Wilson_2016_%28Unsplash%29.jpg/960px-Caitlyn_Wilson_2016_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Liquid Gold", "#D97706", 15), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Liquid Gold", "#D97706", 15), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Liquid Gold", "#D97706", 15), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Liquid Gold", "#D97706", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-heels",
            "VASTRA Crystal Embellished Satin Bridal Heels",
            "women-heels-5-vastra-crystal-embellished-sat",
            "Glistening Swarovski-style crystal cluster brooch on pointed satin pumps.",
            "VASTRA Footwear",
            new BigDecimal("8499.00"),
            new BigDecimal("5499.00"),
            76,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f0/Work_from_Home_II_%28Unsplash%29.jpg/960px-Work_from_Home_II_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Bridal Ivory", "#FEF3C7", 19), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Bridal Ivory", "#FEF3C7", 19), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Bridal Ivory", "#FEF3C7", 19), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Bridal Ivory", "#FEF3C7", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-heels",
            "VASTRA Sculpted Geometric Heel Leather Mules",
            "women-heels-6-vastra-sculpted-geometric-heel",
            "Slip-on open square toe with architectural sphere-shaped tortoiseshell acrylic heel.",
            "VASTRA Modern",
            new BigDecimal("6299.00"),
            new BigDecimal("3999.00"),
            92,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://live.staticflickr.com/4048/4705462821_3d641f37d1_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Cognac Tan", "#92400E", 23), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Cognac Tan", "#92400E", 23), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Cognac Tan", "#92400E", 23), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Cognac Tan", "#92400E", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-heels",
            "VASTRA Strappy Lace-Up Gladiator Heels",
            "women-heels-7-vastra-strappy-lace-up-gladiat",
            "Delicate wraparound tie-up straps with slim metallic stilettos.",
            "VASTRA Footwear",
            new BigDecimal("5799.00"),
            new BigDecimal("3699.00"),
            108,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9b/Bridal_Chair_%28Unsplash%29.jpg/960px-Bridal_Chair_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Black Suede", "#1F2937", 27), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Black Suede", "#1F2937", 27), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Black Suede", "#1F2937", 27), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Black Suede", "#1F2937", 27))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-heels",
            "VASTRA Velvet Platform Ankle Boots with Chunky Heel",
            "women-heels-8-vastra-velvet-platform-ankle-b",
            "Plush stretch velvet sock booties on high platform and chunky block heel.",
            "VASTRA Footwear",
            new BigDecimal("7999.00"),
            new BigDecimal("4999.00"),
            124,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/3727/9610827736_bd4891c1d0_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Midnight Velvet", "#0B132B", 31), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Midnight Velvet", "#0B132B", 31), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Midnight Velvet", "#0B132B", 31), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Midnight Velvet", "#0B132B", 31))
        ));

        // Category: women-sneakers
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sneakers",
            "VASTRA Clean Court Italian Calf Leather Sneakers",
            "women-sneakers-1-vastra-clean-court-italian-cal",
            "Sleek low-top white leather sneakers with padded heel collar and durable rubber cupsole.",
            "VASTRA Footwear",
            new BigDecimal("5999.00"),
            new BigDecimal("3799.00"),
            350,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Triple White", "#FFFFFF", 35), new FashionCatalogSeeder.VariantSeedItem("UK 4", "White/Gold Foil", "#F8FAFC", 35), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Triple White", "#FFFFFF", 35), new FashionCatalogSeeder.VariantSeedItem("UK 5", "White/Gold Foil", "#F8FAFC", 35), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Triple White", "#FFFFFF", 35), new FashionCatalogSeeder.VariantSeedItem("UK 6", "White/Gold Foil", "#F8FAFC", 35), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Triple White", "#FFFFFF", 35), new FashionCatalogSeeder.VariantSeedItem("UK 7", "White/Gold Foil", "#F8FAFC", 35), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Triple White", "#FFFFFF", 35), new FashionCatalogSeeder.VariantSeedItem("UK 8", "White/Gold Foil", "#F8FAFC", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sneakers",
            "VASTRA Elevated Platform Sole Leather Trainers",
            "women-sneakers-2-vastra-elevated-platform-sole-",
            "40mm chunky platform rubber sole providing height with lightweight cushioning.",
            "VASTRA Footwear",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            312,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a1/Womens_pink_running_shoes_%28Unsplash%29.jpg/960px-Womens_pink_running_shoes_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Chalk White", "#F9FAFB", 39), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Black Platform", "#111827", 39), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Chalk White", "#F9FAFB", 39), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Black Platform", "#111827", 39), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Chalk White", "#F9FAFB", 39), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Black Platform", "#111827", 39), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Chalk White", "#F9FAFB", 39), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Black Platform", "#111827", 39))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sneakers",
            "VASTRA Retro Suede Panel Runner Sneakers",
            "women-sneakers-3-vastra-retro-suede-panel-runne",
            "Multi-texture mesh and velvet suede overlays with retro gum tread.",
            "VASTRA Footwear",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            144,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://live.staticflickr.com/8111/8514878817_23914f8cea_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Taupe / Blush", "#E7E5E4", 18), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Sage / Off-White", "#84A98C", 18), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Taupe / Blush", "#E7E5E4", 18), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Sage / Off-White", "#84A98C", 18), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Taupe / Blush", "#E7E5E4", 18), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Sage / Off-White", "#84A98C", 18), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Taupe / Blush", "#E7E5E4", 18), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Sage / Off-White", "#84A98C", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sneakers",
            "VASTRA High-Top Street Canvas Sneakers",
            "women-sneakers-4-vastra-high-top-street-canvas-",
            "Heavy 14oz canvas with reinforced rubber toe cap and side ventilation eyelets.",
            "VASTRA Street",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            176,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://images.rawpixel.com/editor_1024/czNmcy1wcml2YXRlL3Jhd3BpeGVsX2ltYWdlcy93ZWJzaXRlX2NvbnRlbnQvbHIvZmw1MTAyNjE2Nzg0Ny1pbWFnZS1reWJlZWJtbC5qcGc.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Classic Black", "#000000", 22), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Pristine White", "#FFFFFF", 22), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Classic Black", "#000000", 22), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Pristine White", "#FFFFFF", 22), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Classic Black", "#000000", 22), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Pristine White", "#FFFFFF", 22), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Classic Black", "#000000", 22), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Pristine White", "#FFFFFF", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sneakers",
            "VASTRA Knit Slip-On Sock Trainer Sneakers",
            "women-sneakers-5-vastra-knit-slip-on-sock-train",
            "Stretchy breathable sock-fit knit upper that hugs the foot with ultra-light sole.",
            "VASTRA Active",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            104,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://live.staticflickr.com/7028/6644708283_6de1286c93_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Heather Grey", "#9CA3AF", 26), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Heather Grey", "#9CA3AF", 26), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Heather Grey", "#9CA3AF", 26), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Heather Grey", "#9CA3AF", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sneakers",
            "VASTRA Metallic Accent Low-Profile Court Shoes",
            "women-sneakers-6-vastra-metallic-accent-low-pro",
            "Silver mirrored heel tab on crisp white leather with perforated side details.",
            "VASTRA Footwear",
            new BigDecimal("5299.00"),
            new BigDecimal("3299.00"),
            120,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://live.staticflickr.com/3039/3066576271_f723837aec_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "White / Silver Tab", "#E2E8F0", 30), new FashionCatalogSeeder.VariantSeedItem("UK 5", "White / Silver Tab", "#E2E8F0", 30), new FashionCatalogSeeder.VariantSeedItem("UK 6", "White / Silver Tab", "#E2E8F0", 30), new FashionCatalogSeeder.VariantSeedItem("UK 7", "White / Silver Tab", "#E2E8F0", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sneakers",
            "VASTRA Chunky Dad Aesthetic Runner Shoes",
            "women-sneakers-7-vastra-chunky-dad-aesthetic-ru",
            "Sculptural layered sole with dynamic colorblocking and athletic traction.",
            "VASTRA Street",
            new BigDecimal("5799.00"),
            new BigDecimal("3699.00"),
            136,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://live.staticflickr.com/8181/28662190995_3e9d4830e9_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "White / Pastel Lilac", "#E9D5FF", 34), new FashionCatalogSeeder.VariantSeedItem("UK 5", "White / Pastel Lilac", "#E9D5FF", 34), new FashionCatalogSeeder.VariantSeedItem("UK 6", "White / Pastel Lilac", "#E9D5FF", 34), new FashionCatalogSeeder.VariantSeedItem("UK 7", "White / Pastel Lilac", "#E9D5FF", 34))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-sneakers",
            "VASTRA Monochrome Black Leather Low Sneakers",
            "women-sneakers-8-vastra-monochrome-black-leathe",
            "All-black matte calfskin low-top sneaker designed for pairing with trousers or dresses.",
            "VASTRA Footwear",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            152,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/6184/6058056788_09ef01c562_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "All Black", "#000000", 38), new FashionCatalogSeeder.VariantSeedItem("UK 5", "All Black", "#000000", 38), new FashionCatalogSeeder.VariantSeedItem("UK 6", "All Black", "#000000", 38), new FashionCatalogSeeder.VariantSeedItem("UK 7", "All Black", "#000000", 38))
        ));

        // Category: women-flats
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-flats",
            "VASTRA Glove Almond-Toe Ballet Flats",
            "women-flats-1-vastra-glove-almond-toe-ballet",
            "Ultra-flexible unlined Nappa leather that moulds to the foot like a glove with bow detail.",
            "VASTRA Footwear",
            new BigDecimal("4499.00"),
            new BigDecimal("2899.00"),
            204,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/61/Ballet_Slippers_%28Unsplash%29.jpg/960px-Ballet_Slippers_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Classic Black", "#0A0A0A", 17), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Nude Beige", "#FCE7F3", 17), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Metallic Gold", "#CA8A04", 17), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Classic Black", "#0A0A0A", 17), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Nude Beige", "#FCE7F3", 17), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Metallic Gold", "#CA8A04", 17), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Classic Black", "#0A0A0A", 17), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Nude Beige", "#FCE7F3", 17), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Metallic Gold", "#CA8A04", 17), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Classic Black", "#0A0A0A", 17), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Nude Beige", "#FCE7F3", 17), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Metallic Gold", "#CA8A04", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-flats",
            "VASTRA Pointed Toe Woven Leather Mules",
            "women-flats-2-vastra-pointed-toe-woven-leath",
            "Hand-woven artisanal leather slip-on mule with sharp pointed toe and cushioned insole.",
            "VASTRA Footwear",
            new BigDecimal("4799.00"),
            new BigDecimal("2999.00"),
            168,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://live.staticflickr.com/1643/24546551996_74ddb71c45_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Cognac Tan", "#92400E", 21), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Ivory White", "#FFFFFF", 21), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Cognac Tan", "#92400E", 21), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Ivory White", "#FFFFFF", 21), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Cognac Tan", "#92400E", 21), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Ivory White", "#FFFFFF", 21), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Cognac Tan", "#92400E", 21), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Ivory White", "#FFFFFF", 21))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-flats",
            "VASTRA Horsebit Penny Loafers in Box Calf",
            "women-flats-3-vastra-horsebit-penny-loafers-",
            "Polished gold metal horsebit hardware across the vamp with low stacked heel.",
            "VASTRA Footwear",
            new BigDecimal("5999.00"),
            new BigDecimal("3799.00"),
            200,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://live.staticflickr.com/65535/54510616386_224b3294f8_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Espresso Brown", "#451A03", 25), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Black Calf", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Espresso Brown", "#451A03", 25), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Black Calf", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Espresso Brown", "#451A03", 25), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Black Calf", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Espresso Brown", "#451A03", 25), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Black Calf", "#000000", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-flats",
            "VASTRA Mary Jane Double-Strap Ballerina Flats",
            "women-flats-4-vastra-mary-jane-double-strap-",
            "Two slim adjustable buckle instep straps with rounded toe and gloss patent finish.",
            "VASTRA Footwear",
            new BigDecimal("4699.00"),
            new BigDecimal("2999.00"),
            232,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://images.rawpixel.com/editor_1024/czNmcy1wcml2YXRlL3Jhd3BpeGVsX2ltYWdlcy93ZWJzaXRlX2NvbnRlbnQvbHIvZnJzaG9lc19zaG9lX2NhYmluZXRfd29tZW4taW1hZ2Uta3liY3NsamcuanBn.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Black Patent", "#18181B", 29), new FashionCatalogSeeder.VariantSeedItem("UK 4", "Cherry Red", "#991B1B", 29), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Black Patent", "#18181B", 29), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Cherry Red", "#991B1B", 29), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Black Patent", "#18181B", 29), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Cherry Red", "#991B1B", 29), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Black Patent", "#18181B", 29), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Cherry Red", "#991B1B", 29))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-flats",
            "VASTRA Suede Espadrille Flats with Ankle Ribbon",
            "women-flats-5-vastra-suede-espadrille-flats-",
            "Spanish jute rope sole with soft suede toe cap and wraparound grosgrain ribbon ties.",
            "VASTRA Footwear",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            132,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/f/fa/Chunky_mary_jane_shoes.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Sand Suede", "#D4C5B9", 33), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Sand Suede", "#D4C5B9", 33), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Sand Suede", "#D4C5B9", 33), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Sand Suede", "#D4C5B9", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-flats",
            "VASTRA Square-Toe Leather Loafer Mules",
            "women-flats-6-vastra-square-toe-leather-loaf",
            "Backless architectural mule with clean square toe and tailored penny strap.",
            "VASTRA Modern",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            148,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/6/6b/Picture_hight_hills_espadrille_shoes.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Oatmeal Cream", "#E7E5E4", 37), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Oatmeal Cream", "#E7E5E4", 37), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Oatmeal Cream", "#E7E5E4", 37), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Oatmeal Cream", "#E7E5E4", 37))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-flats",
            "VASTRA T-Strap Pointed Slingback Flats",
            "women-flats-7-vastra-t-strap-pointed-slingba",
            "Slim T-strap connecting down to pointed toe with delicate side buckle fastening.",
            "VASTRA Footwear",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            64,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/94/232_Ballerina_pink.jpg/960px-232_Ballerina_pink.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Metallic Silver", "#E2E8F0", 16), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Metallic Silver", "#E2E8F0", 16), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Metallic Silver", "#E2E8F0", 16), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Metallic Silver", "#E2E8F0", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-flats",
            "VASTRA Quilted Lambskin Cap-Toe Ballerinas",
            "women-flats-8-vastra-quilted-lambskin-cap-to",
            "Diamond quilted leather with contrast black patent cap toe and grosgrain piping.",
            "VASTRA Atelier",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            80,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c0/Espadrilles_%285195245338%29.jpg/960px-Espadrilles_%285195245338%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 4", "Beige / Black Toe", "#FEF3C7", 20), new FashionCatalogSeeder.VariantSeedItem("UK 5", "Beige / Black Toe", "#FEF3C7", 20), new FashionCatalogSeeder.VariantSeedItem("UK 6", "Beige / Black Toe", "#FEF3C7", 20), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Beige / Black Toe", "#FEF3C7", 20))
        ));

        // Category: women-handbags
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-handbags",
            "VASTRA Structured Calfskin Top-Handle Satchel",
            "women-handbags-1-vastra-structured-calfskin-top",
            "Trapezoid silhouette in smooth Italian box calf with gold turn-lock closure and shoulder strap.",
            "VASTRA Accessories",
            new BigDecimal("9999.00"),
            new BigDecimal("6499.00"),
            87,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1584917865442-de89df76afd3?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1584917865442-de89df76afd3?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Classic Noir", "#0A0A0A", 29), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Caramel Tan", "#92400E", 29), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Burgundy Red", "#831843", 29))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-handbags",
            "VASTRA Crescent Moon Leather Shoulder Bag",
            "women-handbags-2-vastra-crescent-moon-leather-s",
            "Minimalist curved crescent silhouette that fits effortlessly under the arm.",
            "VASTRA Accessories",
            new BigDecimal("6999.00"),
            new BigDecimal("4499.00"),
            66,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://images.unsplash.com/photo-1591561954557-26941169b49e?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1591561954557-26941169b49e?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Onyx Black", "#111827", 33), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Chalk White", "#F9FAFB", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-handbags",
            "VASTRA Hand-Woven Leather Tote Bag",
            "women-handbags-3-vastra-hand-woven-leather-tote",
            "Intricate woven leather strips with spacious interior, magnetic snap, and removable pouch.",
            "VASTRA Atelier",
            new BigDecimal("11999.00"),
            new BigDecimal("7999.00"),
            37,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://images.unsplash.com/photo-1548036328-c9fa89d128fa?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1548036328-c9fa89d128fa?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Cognac Woven", "#78350F", 37))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-handbags",
            "VASTRA Quilted Leather Crossbody Chain Bag",
            "women-handbags-4-vastra-quilted-leather-crossbo",
            "Diamond quilted Nappa leather with sliding gold chain strap that can be worn short or long.",
            "VASTRA Black Label",
            new BigDecimal("7999.00"),
            new BigDecimal("4999.00"),
            32,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7f/Checking_Her_Purse_%28Unsplash%29.jpg/960px-Checking_Her_Purse_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Black / Gold Chain", "#000000", 16), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Ivory / Gold", "#FEF3C7", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-handbags",
            "VASTRA Slouchy Oversized Suede Hobo Bag",
            "women-handbags-5-vastra-slouchy-oversized-suede",
            "Generous drape in rich velvety split suede with magnetic closure and interior zip pocket.",
            "VASTRA Studio",
            new BigDecimal("8499.00"),
            new BigDecimal("5299.00"),
            20,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/8/81/STIL_2017-04-20_%28Unsplash%29.jpg/960px-STIL_2017-04-20_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Mocha Brown Suede", "#451A03", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-handbags",
            "VASTRA Architectural Cylinder Bucket Bag",
            "women-handbags-6-vastra-architectural-cylinder-",
            "Rigid cylindrical leather body with drawstring canvas interior lining and top handle.",
            "VASTRA Modern",
            new BigDecimal("6299.00"),
            new BigDecimal("3999.00"),
            24,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/0/0c/White_and_blue_handbag_%28Unsplash%29.jpg/960px-White_and_blue_handbag_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Sand Tan", "#D4C5B9", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-handbags",
            "VASTRA Metallic Minaudière Evening Clutch",
            "women-handbags-7-vastra-metallic-minaudière-eve",
            "Hard-shell polished brass evening clutch with crystal clasp and concealed chain strap.",
            "VASTRA Black Label",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            28,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://live.staticflickr.com/3293/2826378368_e54e535606.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Mirror Gold", "#CA8A04", 28))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-handbags",
            "VASTRA Nylon Everyday Multi-Pocket City Tote",
            "women-handbags-8-vastra-nylon-everyday-multi-po",
            "Lightweight water-resistant nylon with leather trim and dedicated 14-inch laptop sleeve.",
            "VASTRA Accessories",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            32,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/3091/2826377880_ef5dd246a4.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Stealth Black", "#18181B", 32))
        ));

        // Category: women-jewellery-accessories
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jewellery-accessories",
            "VASTRA 18k Gold Vermeil Layered Herringbone Necklace",
            "women-jewellery-accessories-1-vastra-18k-gold-vermeil-layere",
            "Thick 5mm flat herringbone chain paired with delicate paperclip link chain in 18k gold over silver.",
            "VASTRA Jewellery",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            72,
            Gender.WOMEN,
            4.4,
            60,
            true,
            List.of("https://images.unsplash.com/photo-1515562141207-7a88fb7ce338?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1515562141207-7a88fb7ce338?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "18k Gold", "#D97706", 36), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Sterling Silver", "#E2E8F0", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jewellery-accessories",
            "VASTRA Organic Baroque Freshwater Pearl Drop Earrings",
            "women-jewellery-accessories-2-vastra-organic-baroque-freshwa",
            "Naturally irregular freshwater baroque pearls suspended from 14k solid gold huggie hoops.",
            "VASTRA Jewellery",
            new BigDecimal("3999.00"),
            new BigDecimal("2599.00"),
            15,
            Gender.WOMEN,
            4.5,
            101,
            false,
            List.of("https://images.unsplash.com/photo-1535632066927-ab7c9ab60908?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1535632066927-ab7c9ab60908?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Lustrous White Pearl", "#FEF3C7", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jewellery-accessories",
            "VASTRA Chunky Dome Sculptural Gold Ring",
            "women-jewellery-accessories-3-vastra-chunky-dome-sculptural-",
            "High-polish croissant dome statement ring with ergonomic comfort-fit interior band.",
            "VASTRA Jewellery",
            new BigDecimal("2799.00"),
            new BigDecimal("1799.00"),
            19,
            Gender.WOMEN,
            4.5,
            142,
            false,
            List.of("https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Polished Gold", "#CA8A04", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jewellery-accessories",
            "VASTRA Cat-Eye Acetate UV400 Sunglasses",
            "women-jewellery-accessories-4-vastra-cat-eye-acetate-uv400-s",
            "Dramatic flared cat-eye frames hand-carved from premium black Mazzucchelli acetate.",
            "VASTRA Accessories",
            new BigDecimal("4299.00"),
            new BigDecimal("2799.00"),
            46,
            Gender.WOMEN,
            4.6,
            183,
            true,
            List.of("https://live.staticflickr.com/3639/3426186782_b414de63e0_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Glossy Black", "#000000", 23), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Tortoiseshell", "#78350F", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jewellery-accessories",
            "VASTRA 100% Pure Mulberry Silk Square Scarf",
            "women-jewellery-accessories-5-vastra-100%-pure-mulberry-silk",
            "70cm x 70cm hand-rolled silk twill featuring exclusive geometric abstract print.",
            "VASTRA Accessories",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            54,
            Gender.WOMEN,
            4.7,
            224,
            false,
            List.of("https://live.staticflickr.com/2008/2476368900_fbfdbf58f3_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Monochrome Silk", "#1F2937", 27), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Emerald Print", "#064E3B", 27))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jewellery-accessories",
            "VASTRA Bezel-Set Tennis Bracelet in Cubic Zirconia",
            "women-jewellery-accessories-6-vastra-bezel-set-tennis-bracel",
            "Seamless line of sparkling 3mm round-cut AAA cubic zirconia stones in 925 silver setting.",
            "VASTRA Jewellery",
            new BigDecimal("4499.00"),
            new BigDecimal("2899.00"),
            31,
            Gender.WOMEN,
            4.8,
            265,
            false,
            List.of("https://live.staticflickr.com/6012/5968813279_27956cbc05_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Platinum Finish", "#E2E8F0", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jewellery-accessories",
            "VASTRA Wide Leather Waist Cincher Belt",
            "women-jewellery-accessories-7-vastra-wide-leather-waist-cinc",
            "Sculpting 60mm wide waist belt with sculptural organic gold buckle to define dresses.",
            "VASTRA Accessories",
            new BigDecimal("3299.00"),
            new BigDecimal("2099.00"),
            35,
            Gender.WOMEN,
            4.8,
            306,
            true,
            List.of("https://live.staticflickr.com/7007/6679548811_fe14d49103_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Black Leather", "#111827", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "women-jewellery-accessories",
            "VASTRA Mother-of-Pearl Dial Minimalist Watch",
            "women-jewellery-accessories-8-vastra-mother-of-pearl-dial-mi",
            "28mm rose gold case with iridescent natural mother-of-pearl dial and mesh band.",
            "VASTRA Jewellery",
            new BigDecimal("8999.00"),
            new BigDecimal("5799.00"),
            39,
            Gender.WOMEN,
            4.9,
            347,
            false,
            List.of("https://live.staticflickr.com/3198/2392557430_3054f10ee6.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Rose Gold / Pearl", "#FB7185", 39))
        ));

        return list;
    }
}