package com.ecommerce.reglog.config;

import com.ecommerce.reglog.enums.Gender;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Curated Men's Fashion Catalog Data - 160 Products across 20 Categories.
 */
public class MenCatalogData {

    public static List<FashionCatalogSeeder.ProductSeedItem> getMenProducts() {
        List<FashionCatalogSeeder.ProductSeedItem> list = new ArrayList<>(160);

        // Category: men-t-shirts
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-t-shirts",
            "VASTRA Heavyweight Oversized Cotton Tee",
            "men-t-shirts-1-vastra-heavyweight-oversized-c",
            "240 GSM combed organic cotton with relaxed drop-shoulder cut and ribbed crewneck.",
            "VASTRA Studio",
            new BigDecimal("1999.00"),
            new BigDecimal("1199.00"),
            195,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1576566588028-4147f3842f27?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1576566588028-4147f3842f27?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Obsidian Black", "#111827", 16), new FashionCatalogSeeder.VariantSeedItem("S", "Chalk White", "#F9FAFB", 16), new FashionCatalogSeeder.VariantSeedItem("S", "Sage Green", "#84A98C", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Obsidian Black", "#111827", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Chalk White", "#F9FAFB", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Sage Green", "#84A98C", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Obsidian Black", "#111827", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Chalk White", "#F9FAFB", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Sage Green", "#84A98C", 16), new FashionCatalogSeeder.VariantSeedItem("XL", "Obsidian Black", "#111827", 17), new FashionCatalogSeeder.VariantSeedItem("XL", "Chalk White", "#F9FAFB", 17), new FashionCatalogSeeder.VariantSeedItem("XL", "Sage Green", "#84A98C", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-t-shirts",
            "VASTRA Supima Luxury Crewneck T-Shirt",
            "men-t-shirts-2-vastra-supima-luxury-crewneck-",
            "Silky soft American Supima cotton with tailored standard fit and anti-pilling wash.",
            "VASTRA Atelier",
            new BigDecimal("2499.00"),
            new BigDecimal("1499.00"),
            231,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://images.unsplash.com/photo-1618354691373-d851c5c3a990?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1618354691373-d851c5c3a990?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Midnight Navy", "#1E3A8A", 19), new FashionCatalogSeeder.VariantSeedItem("S", "Heather Grey", "#9CA3AF", 19), new FashionCatalogSeeder.VariantSeedItem("S", "Snow White", "#FFFFFF", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Midnight Navy", "#1E3A8A", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Heather Grey", "#9CA3AF", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Snow White", "#FFFFFF", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Midnight Navy", "#1E3A8A", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Heather Grey", "#9CA3AF", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Snow White", "#FFFFFF", 19), new FashionCatalogSeeder.VariantSeedItem("XL", "Midnight Navy", "#1E3A8A", 20), new FashionCatalogSeeder.VariantSeedItem("XL", "Heather Grey", "#9CA3AF", 20), new FashionCatalogSeeder.VariantSeedItem("XL", "Snow White", "#FFFFFF", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-t-shirts",
            "VASTRA Acid Wash Vintage Graphic Tee",
            "men-t-shirts-3-vastra-acid-wash-vintage-graph",
            "Sun-faded enzyme washed tee featuring contemporary typographic archival back print.",
            "VASTRA Street",
            new BigDecimal("2199.00"),
            new BigDecimal("1299.00"),
            182,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://images.unsplash.com/photo-1562157873-818bc0726f68?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1562157873-818bc0726f68?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("M", "Washed Charcoal", "#374151", 22), new FashionCatalogSeeder.VariantSeedItem("M", "Faded Clay", "#A05A46", 22), new FashionCatalogSeeder.VariantSeedItem("L", "Washed Charcoal", "#374151", 22), new FashionCatalogSeeder.VariantSeedItem("L", "Faded Clay", "#A05A46", 22), new FashionCatalogSeeder.VariantSeedItem("XL", "Washed Charcoal", "#374151", 23), new FashionCatalogSeeder.VariantSeedItem("XL", "Faded Clay", "#A05A46", 23), new FashionCatalogSeeder.VariantSeedItem("XXL", "Washed Charcoal", "#374151", 24), new FashionCatalogSeeder.VariantSeedItem("XXL", "Faded Clay", "#A05A46", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-t-shirts",
            "VASTRA Waffle Knit Relaxed Short Sleeve",
            "men-t-shirts-4-vastra-waffle-knit-relaxed-sho",
            "Breathable waffle thermal cotton texture designed for layered everyday aesthetics.",
            "VASTRA Modern",
            new BigDecimal("2299.00"),
            new BigDecimal("1399.00"),
            202,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://images.unsplash.com/photo-1581655353564-df123a1eb820?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1581655353564-df123a1eb820?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Sand Dune", "#D4C5B9", 25), new FashionCatalogSeeder.VariantSeedItem("S", "Jet Black", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("M", "Sand Dune", "#D4C5B9", 25), new FashionCatalogSeeder.VariantSeedItem("M", "Jet Black", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("L", "Sand Dune", "#D4C5B9", 25), new FashionCatalogSeeder.VariantSeedItem("L", "Jet Black", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("XL", "Sand Dune", "#D4C5B9", 26), new FashionCatalogSeeder.VariantSeedItem("XL", "Jet Black", "#000000", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-t-shirts",
            "VASTRA Striped Sailor Cotton T-Shirt",
            "men-t-shirts-5-vastra-striped-sailor-cotton-t",
            "Timeless horizontal breton nautical stripe pattern crafted in dense cotton jersey.",
            "VASTRA Heritage",
            new BigDecimal("1899.00"),
            new BigDecimal("1099.00"),
            226,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://images.unsplash.com/photo-1489987707025-afc232f7ea0f?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1489987707025-afc232f7ea0f?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Navy/Ecru", "#1E293B", 28), new FashionCatalogSeeder.VariantSeedItem("S", "Black/White", "#111827", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Navy/Ecru", "#1E293B", 28), new FashionCatalogSeeder.VariantSeedItem("M", "Black/White", "#111827", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Navy/Ecru", "#1E293B", 28), new FashionCatalogSeeder.VariantSeedItem("L", "Black/White", "#111827", 28), new FashionCatalogSeeder.VariantSeedItem("XL", "Navy/Ecru", "#1E293B", 29), new FashionCatalogSeeder.VariantSeedItem("XL", "Black/White", "#111827", 29))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-t-shirts",
            "VASTRA Raw Hem Distressed Boxy Tee",
            "men-t-shirts-6-vastra-raw-hem-distressed-boxy",
            "Streetwear boxy cut with subtle distressed neck ribbing and rolled raw-edge sleeves.",
            "VASTRA Street",
            new BigDecimal("1999.00"),
            new BigDecimal("1199.00"),
            188,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/0/09/Believe_in_Yours_%28Unsplash%29.jpg/960px-Believe_in_Yours_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("M", "Vintage Grey", "#6B7280", 31), new FashionCatalogSeeder.VariantSeedItem("M", "Dust Olive", "#556B2F", 31), new FashionCatalogSeeder.VariantSeedItem("L", "Vintage Grey", "#6B7280", 31), new FashionCatalogSeeder.VariantSeedItem("L", "Dust Olive", "#556B2F", 31), new FashionCatalogSeeder.VariantSeedItem("XL", "Vintage Grey", "#6B7280", 32), new FashionCatalogSeeder.VariantSeedItem("XL", "Dust Olive", "#556B2F", 32))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-t-shirts",
            "VASTRA Minimalist Pocket Supima Tee",
            "men-t-shirts-7-vastra-minimalist-pocket-supim",
            "Clean chest patch pocket with reinforced bartacks and seamless tubular side construction.",
            "VASTRA Studio",
            new BigDecimal("1799.00"),
            new BigDecimal("999.00"),
            274,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/4/42/City_strollers_%28Unsplash%29.jpg/960px-City_strollers_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Optic White", "#FFFFFF", 34), new FashionCatalogSeeder.VariantSeedItem("S", "Deep Slate", "#334155", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Optic White", "#FFFFFF", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Deep Slate", "#334155", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Optic White", "#FFFFFF", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Deep Slate", "#334155", 34), new FashionCatalogSeeder.VariantSeedItem("XL", "Optic White", "#FFFFFF", 35), new FashionCatalogSeeder.VariantSeedItem("XL", "Deep Slate", "#334155", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-t-shirts",
            "VASTRA Mercerised Modal Blend T-Shirt",
            "men-t-shirts-8-vastra-mercerised-modal-blend-",
            "Lustrous drape combining mercerised modal and cotton for high-end dinner or blazer layering.",
            "VASTRA Atelier",
            new BigDecimal("2799.00"),
            new BigDecimal("1699.00"),
            98,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/68/Grossed_Out_%28Unsplash%29.jpg/960px-Grossed_Out_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Raven Black", "#18181B", 12), new FashionCatalogSeeder.VariantSeedItem("S", "Burgundy Red", "#7F1D1D", 12), new FashionCatalogSeeder.VariantSeedItem("M", "Raven Black", "#18181B", 12), new FashionCatalogSeeder.VariantSeedItem("M", "Burgundy Red", "#7F1D1D", 12), new FashionCatalogSeeder.VariantSeedItem("L", "Raven Black", "#18181B", 12), new FashionCatalogSeeder.VariantSeedItem("L", "Burgundy Red", "#7F1D1D", 12), new FashionCatalogSeeder.VariantSeedItem("XL", "Raven Black", "#18181B", 13), new FashionCatalogSeeder.VariantSeedItem("XL", "Burgundy Red", "#7F1D1D", 13))
        ));

        // Category: men-shirts
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shirts",
            "VASTRA Italian Pure Linen Resort Shirt",
            "men-shirts-1-vastra-italian-pure-linen-reso",
            "Pure European flax linen with camp cuban collar and mother-of-pearl buttons.",
            "VASTRA Studio",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            183,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1621072156002-e2fccdc0b176?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1621072156002-e2fccdc0b176?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Natural Flax", "#E5D9C5", 15), new FashionCatalogSeeder.VariantSeedItem("S", "Aegean Blue", "#3B82F6", 15), new FashionCatalogSeeder.VariantSeedItem("S", "Olive Green", "#4B5563", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Natural Flax", "#E5D9C5", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Aegean Blue", "#3B82F6", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Olive Green", "#4B5563", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Natural Flax", "#E5D9C5", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Aegean Blue", "#3B82F6", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Olive Green", "#4B5563", 15), new FashionCatalogSeeder.VariantSeedItem("XL", "Natural Flax", "#E5D9C5", 16), new FashionCatalogSeeder.VariantSeedItem("XL", "Aegean Blue", "#3B82F6", 16), new FashionCatalogSeeder.VariantSeedItem("XL", "Olive Green", "#4B5563", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shirts",
            "VASTRA Oxford Cloth Button-Down Shirt",
            "men-shirts-2-vastra-oxford-cloth-button-dow",
            "Classic 2-ply pinpoint oxford cotton featuring tailored chest darts and button-down collar.",
            "VASTRA Heritage",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            186,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://images.unsplash.com/photo-1602810318383-e386cc2a3ccf?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1602810318383-e386cc2a3ccf?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Sky Blue", "#93C5FD", 18), new FashionCatalogSeeder.VariantSeedItem("S", "Chalk White", "#FFFFFF", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Sky Blue", "#93C5FD", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Chalk White", "#FFFFFF", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Sky Blue", "#93C5FD", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Chalk White", "#FFFFFF", 18), new FashionCatalogSeeder.VariantSeedItem("XL", "Sky Blue", "#93C5FD", 19), new FashionCatalogSeeder.VariantSeedItem("XL", "Chalk White", "#FFFFFF", 19), new FashionCatalogSeeder.VariantSeedItem("XXL", "Sky Blue", "#93C5FD", 20), new FashionCatalogSeeder.VariantSeedItem("XXL", "Chalk White", "#FFFFFF", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shirts",
            "VASTRA Poplin Cutaway Formal Evening Shirt",
            "men-shirts-3-vastra-poplin-cutaway-formal-e",
            "High-thread count crisp poplin with modern cutaway collar and double French cuffs.",
            "VASTRA Tailored",
            new BigDecimal("4299.00"),
            new BigDecimal("2799.00"),
            176,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://images.unsplash.com/photo-1626497764746-6dc36546b388?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1626497764746-6dc36546b388?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Crisp White", "#FFFFFF", 22), new FashionCatalogSeeder.VariantSeedItem("38", "Soft Lavender", "#E9D5FF", 22), new FashionCatalogSeeder.VariantSeedItem("40", "Crisp White", "#FFFFFF", 22), new FashionCatalogSeeder.VariantSeedItem("40", "Soft Lavender", "#E9D5FF", 22), new FashionCatalogSeeder.VariantSeedItem("42", "Crisp White", "#FFFFFF", 22), new FashionCatalogSeeder.VariantSeedItem("42", "Soft Lavender", "#E9D5FF", 22), new FashionCatalogSeeder.VariantSeedItem("44", "Crisp White", "#FFFFFF", 22), new FashionCatalogSeeder.VariantSeedItem("44", "Soft Lavender", "#E9D5FF", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shirts",
            "VASTRA Chambray Western Denim Shirt",
            "men-shirts-4-vastra-chambray-western-denim-",
            "Lightweight washed indigo cotton chambray with pearl snap buttons and pointed western yoke.",
            "VASTRA Denim Co.",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            194,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://images.unsplash.com/photo-1596755094514-f87e34085b2c?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Light Indigo", "#60A5FA", 24), new FashionCatalogSeeder.VariantSeedItem("S", "Dark Wash", "#1E3A8A", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Light Indigo", "#60A5FA", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Dark Wash", "#1E3A8A", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Light Indigo", "#60A5FA", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Dark Wash", "#1E3A8A", 24), new FashionCatalogSeeder.VariantSeedItem("XL", "Light Indigo", "#60A5FA", 25), new FashionCatalogSeeder.VariantSeedItem("XL", "Dark Wash", "#1E3A8A", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shirts",
            "VASTRA Mandarin Collar Linen Blend Shirt",
            "men-shirts-5-vastra-mandarin-collar-linen-b",
            "Modern band collar minimalist silhouette crafted from breezy linen-cotton blend.",
            "VASTRA Modern",
            new BigDecimal("2999.00"),
            new BigDecimal("1899.00"),
            218,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://images.unsplash.com/photo-1598033129183-c4f50c736f10?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1598033129183-c4f50c736f10?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Ivory Cream", "#FEF3C7", 27), new FashionCatalogSeeder.VariantSeedItem("S", "Charcoal Grey", "#4B5563", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Ivory Cream", "#FEF3C7", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Charcoal Grey", "#4B5563", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Ivory Cream", "#FEF3C7", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Charcoal Grey", "#4B5563", 27), new FashionCatalogSeeder.VariantSeedItem("XL", "Ivory Cream", "#FEF3C7", 28), new FashionCatalogSeeder.VariantSeedItem("XL", "Charcoal Grey", "#4B5563", 28))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shirts",
            "VASTRA Satin Touch Silk Blend Party Shirt",
            "men-shirts-6-vastra-satin-touch-silk-blend-",
            "Subtle sheen fluid silk-viscose shirt with relaxed revere collar for evening occasions.",
            "VASTRA Black Label",
            new BigDecimal("4499.00"),
            new BigDecimal("2999.00"),
            242,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://images.unsplash.com/photo-1607345366928-199ea26cfe3e?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1607345366928-199ea26cfe3e?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Pitch Black", "#000000", 30), new FashionCatalogSeeder.VariantSeedItem("S", "Champagne Gold", "#FDE68A", 30), new FashionCatalogSeeder.VariantSeedItem("M", "Pitch Black", "#000000", 30), new FashionCatalogSeeder.VariantSeedItem("M", "Champagne Gold", "#FDE68A", 30), new FashionCatalogSeeder.VariantSeedItem("L", "Pitch Black", "#000000", 30), new FashionCatalogSeeder.VariantSeedItem("L", "Champagne Gold", "#FDE68A", 30), new FashionCatalogSeeder.VariantSeedItem("XL", "Pitch Black", "#000000", 31), new FashionCatalogSeeder.VariantSeedItem("XL", "Champagne Gold", "#FDE68A", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shirts",
            "VASTRA Brushed Flannel Buffalo Check Shirt",
            "men-shirts-7-vastra-brushed-flannel-buffalo",
            "Heavyweight brushed winter flannel for warmth and comfortable casual overshirt layering.",
            "VASTRA Heritage",
            new BigDecimal("3599.00"),
            new BigDecimal("2299.00"),
            270,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/36/Confident_elegant_man_%28Unsplash%29.jpg/960px-Confident_elegant_man_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("M", "Red/Black Check", "#991B1B", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Navy/Green Tartan", "#14532D", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Red/Black Check", "#991B1B", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Navy/Green Tartan", "#14532D", 33), new FashionCatalogSeeder.VariantSeedItem("XL", "Red/Black Check", "#991B1B", 34), new FashionCatalogSeeder.VariantSeedItem("XL", "Navy/Green Tartan", "#14532D", 34), new FashionCatalogSeeder.VariantSeedItem("XXL", "Red/Black Check", "#991B1B", 35), new FashionCatalogSeeder.VariantSeedItem("XXL", "Navy/Green Tartan", "#14532D", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shirts",
            "VASTRA Corduroy Minimalist Overshirt",
            "men-shirts-8-vastra-corduroy-minimalist-ove",
            "Fine-wale tactile cotton corduroy jacket-shirt with dual flap chest pockets.",
            "VASTRA Studio",
            new BigDecimal("3899.00"),
            new BigDecimal("2499.00"),
            240,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/2/2f/Man_in_shirt_posing_%28Unsplash%29.jpg/960px-Man_in_shirt_posing_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Camel Tan", "#B45309", 36), new FashionCatalogSeeder.VariantSeedItem("S", "Forest Olive", "#365314", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Camel Tan", "#B45309", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Forest Olive", "#365314", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Camel Tan", "#B45309", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Forest Olive", "#365314", 36), new FashionCatalogSeeder.VariantSeedItem("XL", "Camel Tan", "#B45309", 12), new FashionCatalogSeeder.VariantSeedItem("XL", "Forest Olive", "#365314", 12))
        ));

        // Category: men-polo-t-shirts
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-polo-t-shirts",
            "VASTRA Knitted Pique Mercerised Polo",
            "men-polo-t-shirts-1-vastra-knitted-pique-mercerise",
            "Fine-gauge knitted mercerised cotton polo with tailored self-collar and 3-button placket.",
            "VASTRA Atelier",
            new BigDecimal("2999.00"),
            new BigDecimal("1799.00"),
            171,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1586363104862-3a5e2ab60d99?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1586363104862-3a5e2ab60d99?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Navy Blue", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("S", "Burgundy", "#831843", 14), new FashionCatalogSeeder.VariantSeedItem("S", "Ivory", "#F8FAFC", 14), new FashionCatalogSeeder.VariantSeedItem("M", "Navy Blue", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("M", "Burgundy", "#831843", 14), new FashionCatalogSeeder.VariantSeedItem("M", "Ivory", "#F8FAFC", 14), new FashionCatalogSeeder.VariantSeedItem("L", "Navy Blue", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("L", "Burgundy", "#831843", 14), new FashionCatalogSeeder.VariantSeedItem("L", "Ivory", "#F8FAFC", 14), new FashionCatalogSeeder.VariantSeedItem("XL", "Navy Blue", "#1E3A8A", 15), new FashionCatalogSeeder.VariantSeedItem("XL", "Burgundy", "#831843", 15), new FashionCatalogSeeder.VariantSeedItem("XL", "Ivory", "#F8FAFC", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-polo-t-shirts",
            "VASTRA Minimalist Zip-Neck Textured Polo",
            "men-polo-t-shirts-2-vastra-minimalist-zip-neck-tex",
            "Clean silver-toned zipper closure with geometric waffle knit texture across front chest.",
            "VASTRA Studio",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            138,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://live.staticflickr.com/4024/4715159614_f8df761369_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Obsidian Black", "#111827", 17), new FashionCatalogSeeder.VariantSeedItem("S", "Steel Grey", "#64748B", 17), new FashionCatalogSeeder.VariantSeedItem("M", "Obsidian Black", "#111827", 17), new FashionCatalogSeeder.VariantSeedItem("M", "Steel Grey", "#64748B", 17), new FashionCatalogSeeder.VariantSeedItem("L", "Obsidian Black", "#111827", 17), new FashionCatalogSeeder.VariantSeedItem("L", "Steel Grey", "#64748B", 17), new FashionCatalogSeeder.VariantSeedItem("XL", "Obsidian Black", "#111827", 18), new FashionCatalogSeeder.VariantSeedItem("XL", "Steel Grey", "#64748B", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-polo-t-shirts",
            "VASTRA Classic Honeycomb Cotton Polo",
            "men-polo-t-shirts-3-vastra-classic-honeycomb-cotto",
            "Heavyweight breathable honeycomb pique with contrast tipping on collar and ribbed cuffs.",
            "VASTRA Heritage",
            new BigDecimal("2499.00"),
            new BigDecimal("1499.00"),
            166,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/32/Belarusian_Vyshyvanka_2026-10-24_114334.jpg/960px-Belarusian_Vyshyvanka_2026-10-24_114334.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("M", "Racing Green", "#14532D", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Bright White", "#FFFFFF", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Racing Green", "#14532D", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Bright White", "#FFFFFF", 20), new FashionCatalogSeeder.VariantSeedItem("XL", "Racing Green", "#14532D", 21), new FashionCatalogSeeder.VariantSeedItem("XL", "Bright White", "#FFFFFF", 21), new FashionCatalogSeeder.VariantSeedItem("XXL", "Racing Green", "#14532D", 22), new FashionCatalogSeeder.VariantSeedItem("XXL", "Bright White", "#FFFFFF", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-polo-t-shirts",
            "VASTRA Silk-Cotton Knit Resort Polo",
            "men-polo-t-shirts-4-vastra-silk-cotton-knit-resort",
            "Sumptuous silk-cotton knit featuring open Johnny collar for effortless summer elegance.",
            "VASTRA Black Label",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            186,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://live.staticflickr.com/3912/14999352792_a1db88342f_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Espresso Brown", "#451A03", 23), new FashionCatalogSeeder.VariantSeedItem("S", "Sand Beige", "#D4C5B9", 23), new FashionCatalogSeeder.VariantSeedItem("M", "Espresso Brown", "#451A03", 23), new FashionCatalogSeeder.VariantSeedItem("M", "Sand Beige", "#D4C5B9", 23), new FashionCatalogSeeder.VariantSeedItem("L", "Espresso Brown", "#451A03", 23), new FashionCatalogSeeder.VariantSeedItem("L", "Sand Beige", "#D4C5B9", 23), new FashionCatalogSeeder.VariantSeedItem("XL", "Espresso Brown", "#451A03", 24), new FashionCatalogSeeder.VariantSeedItem("XL", "Sand Beige", "#D4C5B9", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-polo-t-shirts",
            "VASTRA Terry Towelling Vacation Polo",
            "men-polo-t-shirts-5-vastra-terry-towelling-vacatio",
            "Soft and plush organic cotton terry cloth polo engineered for resort poolside luxury.",
            "VASTRA Modern",
            new BigDecimal("2799.00"),
            new BigDecimal("1699.00"),
            210,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://live.staticflickr.com/8265/8695292264_17bbe3a00d_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Ocean Teal", "#0D9488", 26), new FashionCatalogSeeder.VariantSeedItem("S", "Vintage Cream", "#FEF08A", 26), new FashionCatalogSeeder.VariantSeedItem("M", "Ocean Teal", "#0D9488", 26), new FashionCatalogSeeder.VariantSeedItem("M", "Vintage Cream", "#FEF08A", 26), new FashionCatalogSeeder.VariantSeedItem("L", "Ocean Teal", "#0D9488", 26), new FashionCatalogSeeder.VariantSeedItem("L", "Vintage Cream", "#FEF08A", 26), new FashionCatalogSeeder.VariantSeedItem("XL", "Ocean Teal", "#0D9488", 27), new FashionCatalogSeeder.VariantSeedItem("XL", "Vintage Cream", "#FEF08A", 27))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-polo-t-shirts",
            "VASTRA Colorblock Athletic Performance Polo",
            "men-polo-t-shirts-6-vastra-colorblock-athletic-per",
            "Quick-drying stretch pique with ergonomic raglan shoulders and moisture-wicking technology.",
            "VASTRA Active",
            new BigDecimal("2199.00"),
            new BigDecimal("1299.00"),
            234,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/6/6c/Erie_Raptors_Jersey.jpeg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Cobalt/Navy", "#2563EB", 29), new FashionCatalogSeeder.VariantSeedItem("S", "Charcoal/Red", "#374151", 29), new FashionCatalogSeeder.VariantSeedItem("M", "Cobalt/Navy", "#2563EB", 29), new FashionCatalogSeeder.VariantSeedItem("M", "Charcoal/Red", "#374151", 29), new FashionCatalogSeeder.VariantSeedItem("L", "Cobalt/Navy", "#2563EB", 29), new FashionCatalogSeeder.VariantSeedItem("L", "Charcoal/Red", "#374151", 29), new FashionCatalogSeeder.VariantSeedItem("XL", "Cobalt/Navy", "#2563EB", 30), new FashionCatalogSeeder.VariantSeedItem("XL", "Charcoal/Red", "#374151", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-polo-t-shirts",
            "VASTRA Long Sleeve Waffle Knit Polo",
            "men-polo-t-shirts-7-vastra-long-sleeve-waffle-knit",
            "Winter weight long-sleeve polo shirt with ribbed cuffs and horn button detailing.",
            "VASTRA Studio",
            new BigDecimal("3199.00"),
            new BigDecimal("1899.00"),
            258,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/5595/14742223584_c327f3147c.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Dark Forest", "#1E392A", 32), new FashionCatalogSeeder.VariantSeedItem("S", "Heather Ash", "#94A3B8", 32), new FashionCatalogSeeder.VariantSeedItem("M", "Dark Forest", "#1E392A", 32), new FashionCatalogSeeder.VariantSeedItem("M", "Heather Ash", "#94A3B8", 32), new FashionCatalogSeeder.VariantSeedItem("L", "Dark Forest", "#1E392A", 32), new FashionCatalogSeeder.VariantSeedItem("L", "Heather Ash", "#94A3B8", 32), new FashionCatalogSeeder.VariantSeedItem("XL", "Dark Forest", "#1E392A", 33), new FashionCatalogSeeder.VariantSeedItem("XL", "Heather Ash", "#94A3B8", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-polo-t-shirts",
            "VASTRA Houndstooth Jacquard Knit Polo",
            "men-polo-t-shirts-8-vastra-houndstooth-jacquard-kn",
            "Micro-houndstooth jacquard pattern knitted with ultra-soft combed cotton yarns.",
            "VASTRA Atelier",
            new BigDecimal("3499.00"),
            new BigDecimal("2099.00"),
            282,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f9/Assortimento_di_polo_in_vari_colori.jpg/960px-Assortimento_di_polo_in_vari_colori.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Monochrome Black", "#000000", 35), new FashionCatalogSeeder.VariantSeedItem("S", "Tan Houndstooth", "#92400E", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Monochrome Black", "#000000", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Tan Houndstooth", "#92400E", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Monochrome Black", "#000000", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Tan Houndstooth", "#92400E", 35), new FashionCatalogSeeder.VariantSeedItem("XL", "Monochrome Black", "#000000", 36), new FashionCatalogSeeder.VariantSeedItem("XL", "Tan Houndstooth", "#92400E", 36))
        ));

        // Category: men-jeans
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jeans",
            "VASTRA Japanese Selvedge Slim Tapered Jeans",
            "men-jeans-1-vastra-japanese-selvedge-slim-",
            "14oz authentic red-line selvedge raw denim woven on vintage Toyoda shuttle looms.",
            "VASTRA Denim Co.",
            new BigDecimal("5999.00"),
            new BigDecimal("3999.00"),
            112,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Raw Deep Indigo", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("30", "Raw Black", "#0F172A", 14), new FashionCatalogSeeder.VariantSeedItem("32", "Raw Deep Indigo", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("32", "Raw Black", "#0F172A", 14), new FashionCatalogSeeder.VariantSeedItem("34", "Raw Deep Indigo", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("34", "Raw Black", "#0F172A", 14), new FashionCatalogSeeder.VariantSeedItem("36", "Raw Deep Indigo", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("36", "Raw Black", "#0F172A", 14))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jeans",
            "VASTRA Relaxed Straight Leg Vintage Jeans",
            "men-jeans-2-vastra-relaxed-straight-leg-vi",
            "Classic 90s vintage wash 100% rigid cotton denim with subtle whisker fading.",
            "VASTRA Denim Co.",
            new BigDecimal("4499.00"),
            new BigDecimal("2899.00"),
            136,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://live.staticflickr.com/65535/49088453048_a12207f166.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Vintage Stonewash", "#60A5FA", 17), new FashionCatalogSeeder.VariantSeedItem("30", "Mid Blue", "#3B82F6", 17), new FashionCatalogSeeder.VariantSeedItem("32", "Vintage Stonewash", "#60A5FA", 17), new FashionCatalogSeeder.VariantSeedItem("32", "Mid Blue", "#3B82F6", 17), new FashionCatalogSeeder.VariantSeedItem("34", "Vintage Stonewash", "#60A5FA", 17), new FashionCatalogSeeder.VariantSeedItem("34", "Mid Blue", "#3B82F6", 17), new FashionCatalogSeeder.VariantSeedItem("36", "Vintage Stonewash", "#60A5FA", 17), new FashionCatalogSeeder.VariantSeedItem("36", "Mid Blue", "#3B82F6", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jeans",
            "VASTRA Stay-Black Slim Clean Denim",
            "men-jeans-3-vastra-stay-black-slim-clean-d",
            "Engineered with reactive black dye guaranteed not to fade for over 40 washes.",
            "VASTRA Denim Co.",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            100,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://images.unsplash.com/photo-1604176354204-9268737828e4?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1604176354204-9268737828e4?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Jet Black", "#000000", 20), new FashionCatalogSeeder.VariantSeedItem("32", "Jet Black", "#000000", 20), new FashionCatalogSeeder.VariantSeedItem("34", "Jet Black", "#000000", 20), new FashionCatalogSeeder.VariantSeedItem("36", "Jet Black", "#000000", 20), new FashionCatalogSeeder.VariantSeedItem("38", "Jet Black", "#000000", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jeans",
            "VASTRA Athletic Fit Stretch Comfort Jeans",
            "men-jeans-4-vastra-athletic-fit-stretch-co",
            "Extra room in thigh and seat with 2% elastane flex denim for all-day active mobility.",
            "VASTRA Denim Co.",
            new BigDecimal("3799.00"),
            new BigDecimal("2299.00"),
            184,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://images.unsplash.com/photo-1582552938357-32b906df40cb?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1582552938357-32b906df40cb?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("32", "Dark Vintage Wash", "#1D4ED8", 23), new FashionCatalogSeeder.VariantSeedItem("32", "Washed Grey", "#4B5563", 23), new FashionCatalogSeeder.VariantSeedItem("34", "Dark Vintage Wash", "#1D4ED8", 23), new FashionCatalogSeeder.VariantSeedItem("34", "Washed Grey", "#4B5563", 23), new FashionCatalogSeeder.VariantSeedItem("36", "Dark Vintage Wash", "#1D4ED8", 23), new FashionCatalogSeeder.VariantSeedItem("36", "Washed Grey", "#4B5563", 23), new FashionCatalogSeeder.VariantSeedItem("38", "Dark Vintage Wash", "#1D4ED8", 23), new FashionCatalogSeeder.VariantSeedItem("38", "Washed Grey", "#4B5563", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jeans",
            "VASTRA Wide-Leg Skater Silhouette Jeans",
            "men-jeans-5-vastra-wide-leg-skater-silhoue",
            "On-trend baggy cut denim with pooled hems and signature metallic tack buttons.",
            "VASTRA Street",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            208,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://images.unsplash.com/photo-1605518216938-7c31b7b14ad0?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1605518216938-7c31b7b14ad0?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Bleach Light Wash", "#BAE6FD", 26), new FashionCatalogSeeder.VariantSeedItem("30", "Charcoal Fade", "#374151", 26), new FashionCatalogSeeder.VariantSeedItem("32", "Bleach Light Wash", "#BAE6FD", 26), new FashionCatalogSeeder.VariantSeedItem("32", "Charcoal Fade", "#374151", 26), new FashionCatalogSeeder.VariantSeedItem("34", "Bleach Light Wash", "#BAE6FD", 26), new FashionCatalogSeeder.VariantSeedItem("34", "Charcoal Fade", "#374151", 26), new FashionCatalogSeeder.VariantSeedItem("36", "Bleach Light Wash", "#BAE6FD", 26), new FashionCatalogSeeder.VariantSeedItem("36", "Charcoal Fade", "#374151", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jeans",
            "VASTRA Ripped Knee Distressed Slim Jeans",
            "men-jeans-6-vastra-ripped-knee-distressed-",
            "Hand-finished knee lacerations and pocket abrasions over premium stretch indigo denim.",
            "VASTRA Denim Co.",
            new BigDecimal("4199.00"),
            new BigDecimal("2599.00"),
            87,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://images.unsplash.com/photo-1576995853123-5a10305d93c0?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1576995853123-5a10305d93c0?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Worn Indigo", "#2563EB", 29), new FashionCatalogSeeder.VariantSeedItem("32", "Worn Indigo", "#2563EB", 29), new FashionCatalogSeeder.VariantSeedItem("34", "Worn Indigo", "#2563EB", 29))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jeans",
            "VASTRA Painter Carpenter Workwear Jeans",
            "men-jeans-7-vastra-painter-carpenter-workw",
            "Utility carpenter loop, angled front pockets, and triple-needle chain-stitched seams.",
            "VASTRA Denim Co.",
            new BigDecimal("4799.00"),
            new BigDecimal("2999.00"),
            256,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://images.unsplash.com/photo-1565084888279-aca607ecce0c?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1565084888279-aca607ecce0c?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Ecru Natural Denim", "#F5F5F4", 32), new FashionCatalogSeeder.VariantSeedItem("30", "Hickory Stripe", "#1E293B", 32), new FashionCatalogSeeder.VariantSeedItem("32", "Ecru Natural Denim", "#F5F5F4", 32), new FashionCatalogSeeder.VariantSeedItem("32", "Hickory Stripe", "#1E293B", 32), new FashionCatalogSeeder.VariantSeedItem("34", "Ecru Natural Denim", "#F5F5F4", 32), new FashionCatalogSeeder.VariantSeedItem("34", "Hickory Stripe", "#1E293B", 32), new FashionCatalogSeeder.VariantSeedItem("36", "Ecru Natural Denim", "#F5F5F4", 32), new FashionCatalogSeeder.VariantSeedItem("36", "Hickory Stripe", "#1E293B", 32))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jeans",
            "VASTRA Tailored Sartorial Clean Indigo Jeans",
            "men-jeans-8-vastra-tailored-sartorial-clea",
            "No exterior branding, clean dark indigo press crease finish suitable for blazer wear.",
            "VASTRA Atelier",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            140,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://live.staticflickr.com/3671/9164966607_94e48caf17_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Rinse Indigo", "#172554", 35), new FashionCatalogSeeder.VariantSeedItem("32", "Rinse Indigo", "#172554", 35), new FashionCatalogSeeder.VariantSeedItem("34", "Rinse Indigo", "#172554", 35), new FashionCatalogSeeder.VariantSeedItem("36", "Rinse Indigo", "#172554", 35))
        ));

        // Category: men-trousers
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-trousers",
            "VASTRA Single-Pleat Italian Wool Trousers",
            "men-trousers-1-vastra-single-pleat-italian-wo",
            "Tailored from Italian tropical virgin wool with side tab adjusters and cuffed hems.",
            "VASTRA Tailored",
            new BigDecimal("4999.00"),
            new BigDecimal("3299.00"),
            156,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1506629082955-511b1aa562c8?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1506629082955-511b1aa562c8?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Charcoal Melange", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("30", "Midnight Navy", "#1E3A8A", 13), new FashionCatalogSeeder.VariantSeedItem("30", "Camel Wool", "#B45309", 13), new FashionCatalogSeeder.VariantSeedItem("32", "Charcoal Melange", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("32", "Midnight Navy", "#1E3A8A", 13), new FashionCatalogSeeder.VariantSeedItem("32", "Camel Wool", "#B45309", 13), new FashionCatalogSeeder.VariantSeedItem("34", "Charcoal Melange", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("34", "Midnight Navy", "#1E3A8A", 13), new FashionCatalogSeeder.VariantSeedItem("34", "Camel Wool", "#B45309", 13), new FashionCatalogSeeder.VariantSeedItem("36", "Charcoal Melange", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("36", "Midnight Navy", "#1E3A8A", 13), new FashionCatalogSeeder.VariantSeedItem("36", "Camel Wool", "#B45309", 13))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-trousers",
            "VASTRA Slim Stretch Cotton Chino Trousers",
            "men-trousers-2-vastra-slim-stretch-cotton-chi",
            "Garment-dyed compact cotton twill with 3% stretch for comfortable tailored office wear.",
            "VASTRA Heritage",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            240,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://images.unsplash.com/photo-1544441893-675973e31985?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1544441893-675973e31985?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Khaki Beige", "#D4C5B9", 16), new FashionCatalogSeeder.VariantSeedItem("30", "Olive Drab", "#4B5563", 16), new FashionCatalogSeeder.VariantSeedItem("30", "Navy", "#1E3A8A", 16), new FashionCatalogSeeder.VariantSeedItem("32", "Khaki Beige", "#D4C5B9", 16), new FashionCatalogSeeder.VariantSeedItem("32", "Olive Drab", "#4B5563", 16), new FashionCatalogSeeder.VariantSeedItem("32", "Navy", "#1E3A8A", 16), new FashionCatalogSeeder.VariantSeedItem("34", "Khaki Beige", "#D4C5B9", 16), new FashionCatalogSeeder.VariantSeedItem("34", "Olive Drab", "#4B5563", 16), new FashionCatalogSeeder.VariantSeedItem("34", "Navy", "#1E3A8A", 16), new FashionCatalogSeeder.VariantSeedItem("36", "Khaki Beige", "#D4C5B9", 16), new FashionCatalogSeeder.VariantSeedItem("36", "Olive Drab", "#4B5563", 16), new FashionCatalogSeeder.VariantSeedItem("36", "Navy", "#1E3A8A", 16), new FashionCatalogSeeder.VariantSeedItem("38", "Khaki Beige", "#D4C5B9", 16), new FashionCatalogSeeder.VariantSeedItem("38", "Olive Drab", "#4B5563", 16), new FashionCatalogSeeder.VariantSeedItem("38", "Navy", "#1E3A8A", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-trousers",
            "VASTRA Wide-Leg Fluid Crepe Trousers",
            "men-trousers-3-vastra-wide-leg-fluid-crepe-tr",
            "Contemporary loose flowing drape with extended tab closure and deep double pleats.",
            "VASTRA Studio",
            new BigDecimal("4499.00"),
            new BigDecimal("2899.00"),
            152,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://images.unsplash.com/photo-1552374196-1ab2a1c593e8?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1552374196-1ab2a1c593e8?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Pitch Black", "#000000", 19), new FashionCatalogSeeder.VariantSeedItem("30", "Alabaster White", "#F1F5F9", 19), new FashionCatalogSeeder.VariantSeedItem("32", "Pitch Black", "#000000", 19), new FashionCatalogSeeder.VariantSeedItem("32", "Alabaster White", "#F1F5F9", 19), new FashionCatalogSeeder.VariantSeedItem("34", "Pitch Black", "#000000", 19), new FashionCatalogSeeder.VariantSeedItem("34", "Alabaster White", "#F1F5F9", 19), new FashionCatalogSeeder.VariantSeedItem("36", "Pitch Black", "#000000", 19), new FashionCatalogSeeder.VariantSeedItem("36", "Alabaster White", "#F1F5F9", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-trousers",
            "VASTRA Linen-Cotton Blend Summer Chinos",
            "men-trousers-4-vastra-linen-cotton-blend-summ",
            "Lightweight breathable blend with interior drawstring waistband for effortless resort styling.",
            "VASTRA Studio",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            176,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://images.unsplash.com/photo-1473966968600-fa801b869a1a?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1473966968600-fa801b869a1a?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Natural Flax", "#E2D9CC", 22), new FashionCatalogSeeder.VariantSeedItem("30", "Sky Slate", "#94A3B8", 22), new FashionCatalogSeeder.VariantSeedItem("32", "Natural Flax", "#E2D9CC", 22), new FashionCatalogSeeder.VariantSeedItem("32", "Sky Slate", "#94A3B8", 22), new FashionCatalogSeeder.VariantSeedItem("34", "Natural Flax", "#E2D9CC", 22), new FashionCatalogSeeder.VariantSeedItem("34", "Sky Slate", "#94A3B8", 22), new FashionCatalogSeeder.VariantSeedItem("36", "Natural Flax", "#E2D9CC", 22), new FashionCatalogSeeder.VariantSeedItem("36", "Sky Slate", "#94A3B8", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-trousers",
            "VASTRA Houndstooth Check Tailored Pants",
            "men-trousers-5-vastra-houndstooth-check-tailo",
            "Micro houndstooth woven pattern featuring concealed hook closure and welted back pockets.",
            "VASTRA Atelier",
            new BigDecimal("4799.00"),
            new BigDecimal("3099.00"),
            75,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/5/58/Man_leaning_on_concrete_wall.jpg/960px-Man_leaning_on_concrete_wall.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("32", "Grey Houndstooth", "#6B7280", 25), new FashionCatalogSeeder.VariantSeedItem("34", "Grey Houndstooth", "#6B7280", 25), new FashionCatalogSeeder.VariantSeedItem("36", "Grey Houndstooth", "#6B7280", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-trousers",
            "VASTRA Tech-Stretch Commuter Trousers",
            "men-trousers-6-vastra-tech-stretch-commuter-t",
            "Water-repellent, wrinkle-resistant 4-way stretch fabric engineered for urban commute.",
            "VASTRA Active",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            224,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/69/Man_looks_at_graffiti_%28Unsplash%29.jpg/960px-Man_looks_at_graffiti_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Dark Olive", "#3F4E4F", 28), new FashionCatalogSeeder.VariantSeedItem("30", "Deep Black", "#111827", 28), new FashionCatalogSeeder.VariantSeedItem("32", "Dark Olive", "#3F4E4F", 28), new FashionCatalogSeeder.VariantSeedItem("32", "Deep Black", "#111827", 28), new FashionCatalogSeeder.VariantSeedItem("34", "Dark Olive", "#3F4E4F", 28), new FashionCatalogSeeder.VariantSeedItem("34", "Deep Black", "#111827", 28), new FashionCatalogSeeder.VariantSeedItem("36", "Dark Olive", "#3F4E4F", 28), new FashionCatalogSeeder.VariantSeedItem("36", "Deep Black", "#111827", 28))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-trousers",
            "VASTRA Drawstring Sartorial Wool Blend Pants",
            "men-trousers-7-vastra-drawstring-sartorial-wo",
            "Hybrid trousers featuring tailored crease front with comfortable elasticated back waist.",
            "VASTRA Modern",
            new BigDecimal("4199.00"),
            new BigDecimal("2699.00"),
            242,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/99/Man_walks_in_front_of_graffiti_wall_%28Unsplash%29.jpg/960px-Man_walks_in_front_of_graffiti_wall_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Dark Slate Grey", "#1E293B", 30), new FashionCatalogSeeder.VariantSeedItem("S", "Coffee Brown", "#451A03", 30), new FashionCatalogSeeder.VariantSeedItem("M", "Dark Slate Grey", "#1E293B", 30), new FashionCatalogSeeder.VariantSeedItem("M", "Coffee Brown", "#451A03", 30), new FashionCatalogSeeder.VariantSeedItem("L", "Dark Slate Grey", "#1E293B", 30), new FashionCatalogSeeder.VariantSeedItem("L", "Coffee Brown", "#451A03", 30), new FashionCatalogSeeder.VariantSeedItem("XL", "Dark Slate Grey", "#1E293B", 31), new FashionCatalogSeeder.VariantSeedItem("XL", "Coffee Brown", "#451A03", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-trousers",
            "VASTRA Flannel Pleated Winter Trousers",
            "men-trousers-8-vastra-flannel-pleated-winter-",
            "Soft brushed wool flannel offering superior warmth with classic sartorial silhouette.",
            "VASTRA Tailored",
            new BigDecimal("5299.00"),
            new BigDecimal("3499.00"),
            272,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://live.staticflickr.com/1696/26222122412_66ebc0f181_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Oatmeal Melange", "#D6D3D1", 34), new FashionCatalogSeeder.VariantSeedItem("30", "Navy Herringbone", "#0F172A", 34), new FashionCatalogSeeder.VariantSeedItem("32", "Oatmeal Melange", "#D6D3D1", 34), new FashionCatalogSeeder.VariantSeedItem("32", "Navy Herringbone", "#0F172A", 34), new FashionCatalogSeeder.VariantSeedItem("34", "Oatmeal Melange", "#D6D3D1", 34), new FashionCatalogSeeder.VariantSeedItem("34", "Navy Herringbone", "#0F172A", 34), new FashionCatalogSeeder.VariantSeedItem("36", "Oatmeal Melange", "#D6D3D1", 34), new FashionCatalogSeeder.VariantSeedItem("36", "Navy Herringbone", "#0F172A", 34))
        ));

        // Category: men-cargo-pants
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-cargo-pants",
            "VASTRA Modern Tech Utility Cargo Pants",
            "men-cargo-pants-1-vastra-modern-tech-utility-car",
            "Constructed from matte ripstop nylon with waterproof zipped cargo bellows pockets.",
            "VASTRA Street",
            new BigDecimal("4499.00"),
            new BigDecimal("2799.00"),
            96,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1548883354-7622d03aca27?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1548883354-7622d03aca27?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Stealth Black", "#111827", 12), new FashionCatalogSeeder.VariantSeedItem("30", "Battleship Grey", "#64748B", 12), new FashionCatalogSeeder.VariantSeedItem("32", "Stealth Black", "#111827", 12), new FashionCatalogSeeder.VariantSeedItem("32", "Battleship Grey", "#64748B", 12), new FashionCatalogSeeder.VariantSeedItem("34", "Stealth Black", "#111827", 12), new FashionCatalogSeeder.VariantSeedItem("34", "Battleship Grey", "#64748B", 12), new FashionCatalogSeeder.VariantSeedItem("36", "Stealth Black", "#111827", 12), new FashionCatalogSeeder.VariantSeedItem("36", "Battleship Grey", "#64748B", 12))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-cargo-pants",
            "VASTRA Tapered Cotton Twill Utility Cargos",
            "men-cargo-pants-2-vastra-tapered-cotton-twill-ut",
            "Heavyweight washed cotton twill with ergonomic knee darts and velcro flap side pockets.",
            "VASTRA Denim Co.",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            120,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://live.staticflickr.com/7225/7260347994_cf07964c6a_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Military Olive", "#3F4E28", 15), new FashionCatalogSeeder.VariantSeedItem("30", "Desert Khaki", "#C2B280", 15), new FashionCatalogSeeder.VariantSeedItem("32", "Military Olive", "#3F4E28", 15), new FashionCatalogSeeder.VariantSeedItem("32", "Desert Khaki", "#C2B280", 15), new FashionCatalogSeeder.VariantSeedItem("34", "Military Olive", "#3F4E28", 15), new FashionCatalogSeeder.VariantSeedItem("34", "Desert Khaki", "#C2B280", 15), new FashionCatalogSeeder.VariantSeedItem("36", "Military Olive", "#3F4E28", 15), new FashionCatalogSeeder.VariantSeedItem("36", "Desert Khaki", "#C2B280", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-cargo-pants",
            "VASTRA Relaxed Parachute Cargo Pants",
            "men-cargo-pants-3-vastra-relaxed-parachute-cargo",
            "Ultra-wide parachute fit with bungee cord ankle toggles and deep accordion volume pockets.",
            "VASTRA Street",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            138,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://live.staticflickr.com/8161/7260347166_3eb9a4e4bf_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Washed Black", "#1F2937", 17), new FashionCatalogSeeder.VariantSeedItem("S", "Off-White", "#F3F4F6", 17), new FashionCatalogSeeder.VariantSeedItem("M", "Washed Black", "#1F2937", 17), new FashionCatalogSeeder.VariantSeedItem("M", "Off-White", "#F3F4F6", 17), new FashionCatalogSeeder.VariantSeedItem("L", "Washed Black", "#1F2937", 17), new FashionCatalogSeeder.VariantSeedItem("L", "Off-White", "#F3F4F6", 17), new FashionCatalogSeeder.VariantSeedItem("XL", "Washed Black", "#1F2937", 18), new FashionCatalogSeeder.VariantSeedItem("XL", "Off-White", "#F3F4F6", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-cargo-pants",
            "VASTRA Minimalist Tailored Smart Cargos",
            "men-cargo-pants-4-vastra-minimalist-tailored-sma",
            "Sleek low-profile flush seam pockets with flat front for an elevated luxury aesthetic.",
            "VASTRA Studio",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            168,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://live.staticflickr.com/7077/7266729370_7a86760887_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Deep Navy", "#1E293B", 21), new FashionCatalogSeeder.VariantSeedItem("30", "Espresso", "#3E2723", 21), new FashionCatalogSeeder.VariantSeedItem("32", "Deep Navy", "#1E293B", 21), new FashionCatalogSeeder.VariantSeedItem("32", "Espresso", "#3E2723", 21), new FashionCatalogSeeder.VariantSeedItem("34", "Deep Navy", "#1E293B", 21), new FashionCatalogSeeder.VariantSeedItem("34", "Espresso", "#3E2723", 21), new FashionCatalogSeeder.VariantSeedItem("36", "Deep Navy", "#1E293B", 21), new FashionCatalogSeeder.VariantSeedItem("36", "Espresso", "#3E2723", 21))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-cargo-pants",
            "VASTRA Multi-Pocket Tactical Heavy Cargos",
            "men-cargo-pants-5-vastra-multi-pocket-tactical-h",
            "8-pocket tactical configuration with reinforced seat and adjustable belt buckles.",
            "VASTRA Street",
            new BigDecimal("4799.00"),
            new BigDecimal("2999.00"),
            192,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://live.staticflickr.com/7216/7260300522_2d6bb95ac1.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Camo Green", "#2E3B28", 24), new FashionCatalogSeeder.VariantSeedItem("30", "Shadow Black", "#000000", 24), new FashionCatalogSeeder.VariantSeedItem("32", "Camo Green", "#2E3B28", 24), new FashionCatalogSeeder.VariantSeedItem("32", "Shadow Black", "#000000", 24), new FashionCatalogSeeder.VariantSeedItem("34", "Camo Green", "#2E3B28", 24), new FashionCatalogSeeder.VariantSeedItem("34", "Shadow Black", "#000000", 24), new FashionCatalogSeeder.VariantSeedItem("36", "Camo Green", "#2E3B28", 24), new FashionCatalogSeeder.VariantSeedItem("36", "Shadow Black", "#000000", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-cargo-pants",
            "VASTRA Corduroy Loose Fit Cargo Pants",
            "men-cargo-pants-6-vastra-corduroy-loose-fit-carg",
            "Thick wale corduroy giving a warm retro winter update to classic cargo utility.",
            "VASTRA Heritage",
            new BigDecimal("4199.00"),
            new BigDecimal("2599.00"),
            216,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://live.staticflickr.com/8025/7260338988_802c40dd30_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Amber Brown", "#92400E", 27), new FashionCatalogSeeder.VariantSeedItem("30", "Dark Pine", "#14532D", 27), new FashionCatalogSeeder.VariantSeedItem("32", "Amber Brown", "#92400E", 27), new FashionCatalogSeeder.VariantSeedItem("32", "Dark Pine", "#14532D", 27), new FashionCatalogSeeder.VariantSeedItem("34", "Amber Brown", "#92400E", 27), new FashionCatalogSeeder.VariantSeedItem("34", "Dark Pine", "#14532D", 27), new FashionCatalogSeeder.VariantSeedItem("36", "Amber Brown", "#92400E", 27), new FashionCatalogSeeder.VariantSeedItem("36", "Dark Pine", "#14532D", 27))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-cargo-pants",
            "VASTRA Lightweight Linen Resort Cargos",
            "men-cargo-pants-7-vastra-lightweight-linen-resor",
            "Breezy summer weight linen with subtle side utility pockets and drawstring waist.",
            "VASTRA Modern",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            117,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/8152/7260297706_8e0c29f9d0_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Stone Beige", "#E7E5E4", 29), new FashionCatalogSeeder.VariantSeedItem("M", "Stone Beige", "#E7E5E4", 29), new FashionCatalogSeeder.VariantSeedItem("L", "Stone Beige", "#E7E5E4", 29), new FashionCatalogSeeder.VariantSeedItem("XL", "Stone Beige", "#E7E5E4", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-cargo-pants",
            "VASTRA Denim Pocket Hybrid Cargo Jeans",
            "men-cargo-pants-8-vastra-denim-pocket-hybrid-car",
            "Indigo wash denim featuring stitched workwear cargo side pockets and rivet enforcements.",
            "VASTRA Denim Co.",
            new BigDecimal("4599.00"),
            new BigDecimal("2899.00"),
            132,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://live.staticflickr.com/7219/7260301648_7ca00128fd_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Dark Stonewash", "#1E40AF", 33), new FashionCatalogSeeder.VariantSeedItem("32", "Dark Stonewash", "#1E40AF", 33), new FashionCatalogSeeder.VariantSeedItem("34", "Dark Stonewash", "#1E40AF", 33), new FashionCatalogSeeder.VariantSeedItem("36", "Dark Stonewash", "#1E40AF", 33))
        ));

        // Category: men-shorts
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shorts",
            "VASTRA Tailored Linen-Blend Resort Shorts",
            "men-shorts-1-vastra-tailored-linen-blend-re",
            "Smart pleated front shorts with interior drawstring and tailored 7-inch inseam.",
            "VASTRA Studio",
            new BigDecimal("2799.00"),
            new BigDecimal("1699.00"),
            423,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://upload.wikimedia.org/wikipedia/commons/2/26/HK_TKO_%E5%B0%87%E8%BB%8D%E6%BE%B3_Tseung_Kwan_O_PopCorn_mall_shop_Uniqlo_Clothing_color_code_17_Red_%E7%9F%AD%E8%A4%B2_Chino_shorts_%E5%AD%9F%E5%8A%A0%E6%8B%89_Bangladesh_July_2022_Px3.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Sand Dune", "#D4C5B9", 35), new FashionCatalogSeeder.VariantSeedItem("S", "Navy Blue", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("S", "Sage Green", "#84A98C", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Sand Dune", "#D4C5B9", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Navy Blue", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("M", "Sage Green", "#84A98C", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Sand Dune", "#D4C5B9", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Navy Blue", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("L", "Sage Green", "#84A98C", 35), new FashionCatalogSeeder.VariantSeedItem("XL", "Sand Dune", "#D4C5B9", 36), new FashionCatalogSeeder.VariantSeedItem("XL", "Navy Blue", "#1E3A8A", 36), new FashionCatalogSeeder.VariantSeedItem("XL", "Sage Green", "#84A98C", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shorts",
            "VASTRA Stretch Chino Everyday Shorts",
            "men-shorts-2-vastra-stretch-chino-everyday-",
            "Crisp cotton-stretch twill shorts tailored just above the knee for versatile weekend wear.",
            "VASTRA Heritage",
            new BigDecimal("2499.00"),
            new BigDecimal("1499.00"),
            112,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/9/9a/HK_TKO_%E5%B0%87%E8%BB%8D%E6%BE%B3_Tseung_Kwan_O_PopCorn_mall_shop_Uniqlo_Clothing_color_code_57_Olive_%E7%9F%AD%E8%A4%B2_Chino_shorts_%E5%AD%9F%E5%8A%A0%E6%8B%89_Bangladesh_July_2022_Px3.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Khaki", "#C2B280", 14), new FashionCatalogSeeder.VariantSeedItem("30", "Slate Blue", "#64748B", 14), new FashionCatalogSeeder.VariantSeedItem("32", "Khaki", "#C2B280", 14), new FashionCatalogSeeder.VariantSeedItem("32", "Slate Blue", "#64748B", 14), new FashionCatalogSeeder.VariantSeedItem("34", "Khaki", "#C2B280", 14), new FashionCatalogSeeder.VariantSeedItem("34", "Slate Blue", "#64748B", 14), new FashionCatalogSeeder.VariantSeedItem("36", "Khaki", "#C2B280", 14), new FashionCatalogSeeder.VariantSeedItem("36", "Slate Blue", "#64748B", 14))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shorts",
            "VASTRA Heavy French Terry Sweat Shorts",
            "men-shorts-3-vastra-heavy-french-terry-swea",
            "400 GSM loopback organic cotton shorts with deep slash pockets and thick drawstrings.",
            "VASTRA Street",
            new BigDecimal("2299.00"),
            new BigDecimal("1399.00"),
            130,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c4/Cyprus_father_and_son_%28Unsplash%29.jpg/960px-Cyprus_father_and_son_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Heather Grey", "#9CA3AF", 16), new FashionCatalogSeeder.VariantSeedItem("S", "Onyx Black", "#111827", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Heather Grey", "#9CA3AF", 16), new FashionCatalogSeeder.VariantSeedItem("M", "Onyx Black", "#111827", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Heather Grey", "#9CA3AF", 16), new FashionCatalogSeeder.VariantSeedItem("L", "Onyx Black", "#111827", 16), new FashionCatalogSeeder.VariantSeedItem("XL", "Heather Grey", "#9CA3AF", 17), new FashionCatalogSeeder.VariantSeedItem("XL", "Onyx Black", "#111827", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shorts",
            "VASTRA Nylon Quick-Dry Swim & Street Shorts",
            "men-shorts-4-vastra-nylon-quick-dry-swim-an",
            "Mesh-lined water-repellent nylon shorts with zipped key pocket and key ring loop.",
            "VASTRA Active",
            new BigDecimal("2199.00"),
            new BigDecimal("1299.00"),
            154,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/35/Man_in_swimshorts_entering_sea_%28Unsplash%29.jpg/960px-Man_in_swimshorts_entering_sea_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Coral Red", "#F87171", 19), new FashionCatalogSeeder.VariantSeedItem("S", "Teal Green", "#14B8A6", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Coral Red", "#F87171", 19), new FashionCatalogSeeder.VariantSeedItem("M", "Teal Green", "#14B8A6", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Coral Red", "#F87171", 19), new FashionCatalogSeeder.VariantSeedItem("L", "Teal Green", "#14B8A6", 19), new FashionCatalogSeeder.VariantSeedItem("XL", "Coral Red", "#F87171", 20), new FashionCatalogSeeder.VariantSeedItem("XL", "Teal Green", "#14B8A6", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shorts",
            "VASTRA Denim Distressed Cut-Off Shorts",
            "men-shorts-5-vastra-denim-distressed-cut-of",
            "Vintage wash denim shorts with authentic frayed raw hems and 5-pocket styling.",
            "VASTRA Denim Co.",
            new BigDecimal("2999.00"),
            new BigDecimal("1799.00"),
            92,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/38/Surfer%27s_legs_%28Unsplash%29.jpg/960px-Surfer%27s_legs_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Light Wash Blue", "#93C5FD", 23), new FashionCatalogSeeder.VariantSeedItem("32", "Light Wash Blue", "#93C5FD", 23), new FashionCatalogSeeder.VariantSeedItem("34", "Light Wash Blue", "#93C5FD", 23), new FashionCatalogSeeder.VariantSeedItem("36", "Light Wash Blue", "#93C5FD", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shorts",
            "VASTRA Waffle Textured Lounge Shorts",
            "men-shorts-6-vastra-waffle-textured-lounge-",
            "Breathable thermal waffle knit shorts designed for relaxed warm afternoons.",
            "VASTRA Modern",
            new BigDecimal("1999.00"),
            new BigDecimal("1199.00"),
            202,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/8/86/Walking_Alone_%28Unsplash%29.jpg/960px-Walking_Alone_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Bone White", "#F8FAFC", 25), new FashionCatalogSeeder.VariantSeedItem("S", "Mocha", "#78350F", 25), new FashionCatalogSeeder.VariantSeedItem("M", "Bone White", "#F8FAFC", 25), new FashionCatalogSeeder.VariantSeedItem("M", "Mocha", "#78350F", 25), new FashionCatalogSeeder.VariantSeedItem("L", "Bone White", "#F8FAFC", 25), new FashionCatalogSeeder.VariantSeedItem("L", "Mocha", "#78350F", 25), new FashionCatalogSeeder.VariantSeedItem("XL", "Bone White", "#F8FAFC", 26), new FashionCatalogSeeder.VariantSeedItem("XL", "Mocha", "#78350F", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shorts",
            "VASTRA Tactical Multi-Pocket Cargo Shorts",
            "men-shorts-7-vastra-tactical-multi-pocket-c",
            "Utility pocket layout with bellowed side compartments and durable ripstop fabric.",
            "VASTRA Street",
            new BigDecimal("3199.00"),
            new BigDecimal("1899.00"),
            116,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/5298/5546912391_1f39f5cd7e_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Olive Drab", "#3F4E28", 29), new FashionCatalogSeeder.VariantSeedItem("32", "Olive Drab", "#3F4E28", 29), new FashionCatalogSeeder.VariantSeedItem("34", "Olive Drab", "#3F4E28", 29), new FashionCatalogSeeder.VariantSeedItem("36", "Olive Drab", "#3F4E28", 29))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-shorts",
            "VASTRA Pleated Sartorial Gurkha Shorts",
            "men-shorts-8-vastra-pleated-sartorial-gurkh",
            "Double-buckle Gurkha waistband with high-rise sartorial fit and forward pleats.",
            "VASTRA Tailored",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            256,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b8/2010_Run_to_the_Sun_Fashion_Show_in_Anchorage_Alaska_06.jpg/960px-2010_Run_to_the_Sun_Fashion_Show_in_Anchorage_Alaska_06.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("30", "Tobacco Brown", "#854D0E", 32), new FashionCatalogSeeder.VariantSeedItem("30", "Charcoal", "#374151", 32), new FashionCatalogSeeder.VariantSeedItem("32", "Tobacco Brown", "#854D0E", 32), new FashionCatalogSeeder.VariantSeedItem("32", "Charcoal", "#374151", 32), new FashionCatalogSeeder.VariantSeedItem("34", "Tobacco Brown", "#854D0E", 32), new FashionCatalogSeeder.VariantSeedItem("34", "Charcoal", "#374151", 32), new FashionCatalogSeeder.VariantSeedItem("36", "Tobacco Brown", "#854D0E", 32), new FashionCatalogSeeder.VariantSeedItem("36", "Charcoal", "#374151", 32))
        ));

        // Category: men-jackets
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jackets",
            "VASTRA Nappa Leather Asymmetric Biker Jacket",
            "men-jackets-1-vastra-nappa-leather-asymmetri",
            "Supple 100% lambskin leather with silver hardware, quilted shoulder panels, and satin lining.",
            "VASTRA Black Label",
            new BigDecimal("14999.00"),
            new BigDecimal("9999.00"),
            137,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1551028719-00167b16eac5?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1551028719-00167b16eac5?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Pitch Black", "#0A0A0A", 34), new FashionCatalogSeeder.VariantSeedItem("M", "Pitch Black", "#0A0A0A", 34), new FashionCatalogSeeder.VariantSeedItem("L", "Pitch Black", "#0A0A0A", 34), new FashionCatalogSeeder.VariantSeedItem("XL", "Pitch Black", "#0A0A0A", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jackets",
            "VASTRA Minimalist Wool Overcoat Trench",
            "men-jackets-2-vastra-minimalist-wool-overcoa",
            "Double-faced melton wool blend single-breasted overcoat with notched lapels and back vent.",
            "VASTRA Tailored",
            new BigDecimal("9999.00"),
            new BigDecimal("6499.00"),
            104,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://images.unsplash.com/photo-1591047139829-d91aecb6caea?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1591047139829-d91aecb6caea?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Camel Tan", "#B45309", 13), new FashionCatalogSeeder.VariantSeedItem("38", "Charcoal Grey", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("40", "Camel Tan", "#B45309", 13), new FashionCatalogSeeder.VariantSeedItem("40", "Charcoal Grey", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("42", "Camel Tan", "#B45309", 13), new FashionCatalogSeeder.VariantSeedItem("42", "Charcoal Grey", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("44", "Camel Tan", "#B45309", 13), new FashionCatalogSeeder.VariantSeedItem("44", "Charcoal Grey", "#374151", 13))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jackets",
            "VASTRA Heavy Denim Trucker Jacket",
            "men-jackets-3-vastra-heavy-denim-trucker-jac",
            "13.5oz rigid cotton denim jacket with antique brass buttons and adjustable waist tabs.",
            "VASTRA Denim Co.",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            122,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://images.unsplash.com/photo-1614252369475-531eba835eb1?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1614252369475-531eba835eb1?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Stonewash Blue", "#3B82F6", 15), new FashionCatalogSeeder.VariantSeedItem("S", "Washed Black", "#1F2937", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Stonewash Blue", "#3B82F6", 15), new FashionCatalogSeeder.VariantSeedItem("M", "Washed Black", "#1F2937", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Stonewash Blue", "#3B82F6", 15), new FashionCatalogSeeder.VariantSeedItem("L", "Washed Black", "#1F2937", 15), new FashionCatalogSeeder.VariantSeedItem("XL", "Stonewash Blue", "#3B82F6", 16), new FashionCatalogSeeder.VariantSeedItem("XL", "Washed Black", "#1F2937", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jackets",
            "VASTRA MA-1 Classic Flight Bomber Jacket",
            "men-jackets-4-vastra-ma-1-classic-flight-bom",
            "Water-resistant satin finish nylon jacket with signature orange emergency lining and sleeve pocket.",
            "VASTRA Street",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            146,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d8/Dustin_Scarpitti_2014-09-24_%28Unsplash_SsvM8xfI66g%29.jpg/960px-Dustin_Scarpitti_2014-09-24_%28Unsplash_SsvM8xfI66g%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Sage Olive", "#4B5320", 18), new FashionCatalogSeeder.VariantSeedItem("S", "Jet Black", "#000000", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Sage Olive", "#4B5320", 18), new FashionCatalogSeeder.VariantSeedItem("M", "Jet Black", "#000000", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Sage Olive", "#4B5320", 18), new FashionCatalogSeeder.VariantSeedItem("L", "Jet Black", "#000000", 18), new FashionCatalogSeeder.VariantSeedItem("XL", "Sage Olive", "#4B5320", 19), new FashionCatalogSeeder.VariantSeedItem("XL", "Jet Black", "#000000", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jackets",
            "VASTRA Suede Leather Harrington Jacket",
            "men-jackets-5-vastra-suede-leather-harringto",
            "Silky soft goatskin suede with ribbed collar, horn buttons, and tartan cotton lining.",
            "VASTRA Atelier",
            new BigDecimal("12999.00"),
            new BigDecimal("8499.00"),
            170,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/91/Faceless_%28Unsplash%29.jpg/960px-Faceless_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Cognac Tan", "#92400E", 21), new FashionCatalogSeeder.VariantSeedItem("S", "Navy Suede", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("M", "Cognac Tan", "#92400E", 21), new FashionCatalogSeeder.VariantSeedItem("M", "Navy Suede", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("L", "Cognac Tan", "#92400E", 21), new FashionCatalogSeeder.VariantSeedItem("L", "Navy Suede", "#1E3A8A", 21), new FashionCatalogSeeder.VariantSeedItem("XL", "Cognac Tan", "#92400E", 22), new FashionCatalogSeeder.VariantSeedItem("XL", "Navy Suede", "#1E3A8A", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jackets",
            "VASTRA Down Puffer Winter Parka",
            "men-jackets-6-vastra-down-puffer-winter-park",
            "800 fill power responsibly-sourced down insulation with storm flap and fleece-lined hood.",
            "VASTRA Active",
            new BigDecimal("8999.00"),
            new BigDecimal("5799.00"),
            194,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7b/Imani-bahati-man-wearing-black-jacket-on-street.jpg/960px-Imani-bahati-man-wearing-black-jacket-on-street.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Matte Black", "#111827", 24), new FashionCatalogSeeder.VariantSeedItem("S", "Ice Grey", "#E2E8F0", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Matte Black", "#111827", 24), new FashionCatalogSeeder.VariantSeedItem("M", "Ice Grey", "#E2E8F0", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Matte Black", "#111827", 24), new FashionCatalogSeeder.VariantSeedItem("L", "Ice Grey", "#E2E8F0", 24), new FashionCatalogSeeder.VariantSeedItem("XL", "Matte Black", "#111827", 25), new FashionCatalogSeeder.VariantSeedItem("XL", "Ice Grey", "#E2E8F0", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jackets",
            "VASTRA Heavyweight Wool Blend Shacket",
            "men-jackets-7-vastra-heavyweight-wool-blend-",
            "Oversized shirt-jacket in thick wool melange with dual chest pockets for layering.",
            "VASTRA Modern",
            new BigDecimal("4799.00"),
            new BigDecimal("2999.00"),
            218,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/8/89/Jacket_With_A_Hood_%28Unsplash%29.jpg/960px-Jacket_With_A_Hood_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Oatmeal Plaid", "#78716C", 27), new FashionCatalogSeeder.VariantSeedItem("S", "Navy Houndstooth", "#0F172A", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Oatmeal Plaid", "#78716C", 27), new FashionCatalogSeeder.VariantSeedItem("M", "Navy Houndstooth", "#0F172A", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Oatmeal Plaid", "#78716C", 27), new FashionCatalogSeeder.VariantSeedItem("L", "Navy Houndstooth", "#0F172A", 27), new FashionCatalogSeeder.VariantSeedItem("XL", "Oatmeal Plaid", "#78716C", 28), new FashionCatalogSeeder.VariantSeedItem("XL", "Navy Houndstooth", "#0F172A", 28))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-jackets",
            "VASTRA Hooded Windbreaker Shell Jacket",
            "men-jackets-8-vastra-hooded-windbreaker-shel",
            "Ultra-lightweight ripstop fabric with taped seams and packable hood for weather protection.",
            "VASTRA Active",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            121,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/67/Man-red-coat-mountains_%28Unsplash%29.jpg/960px-Man-red-coat-mountains_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Olive/Black", "#2E3B28", 30), new FashionCatalogSeeder.VariantSeedItem("M", "Olive/Black", "#2E3B28", 30), new FashionCatalogSeeder.VariantSeedItem("L", "Olive/Black", "#2E3B28", 30), new FashionCatalogSeeder.VariantSeedItem("XL", "Olive/Black", "#2E3B28", 31))
        ));

        // Category: men-hoodies-sweatshirts
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-hoodies-sweatshirts",
            "VASTRA Heavyweight 450 GSM Boxy Hoodie",
            "men-hoodies-sweatshirts-1-vastra-heavyweight-450-gsm-box",
            "Custom knit dense organic loopback fleece with double-lined hood and no drawstrings.",
            "VASTRA Studio",
            new BigDecimal("3999.00"),
            new BigDecimal("2499.00"),
            399,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b5/Bearded_man_in_hoodie_%28Unsplash%29.jpg/960px-Bearded_man_in_hoodie_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Washed Black", "#18181B", 33), new FashionCatalogSeeder.VariantSeedItem("S", "Bone Cream", "#FAF5FF", 33), new FashionCatalogSeeder.VariantSeedItem("S", "Forest Green", "#14532D", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Washed Black", "#18181B", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Bone Cream", "#FAF5FF", 33), new FashionCatalogSeeder.VariantSeedItem("M", "Forest Green", "#14532D", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Washed Black", "#18181B", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Bone Cream", "#FAF5FF", 33), new FashionCatalogSeeder.VariantSeedItem("L", "Forest Green", "#14532D", 33), new FashionCatalogSeeder.VariantSeedItem("XL", "Washed Black", "#18181B", 34), new FashionCatalogSeeder.VariantSeedItem("XL", "Bone Cream", "#FAF5FF", 34), new FashionCatalogSeeder.VariantSeedItem("XL", "Forest Green", "#14532D", 34))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-hoodies-sweatshirts",
            "VASTRA Loopback Raglan Crewneck Sweatshirt",
            "men-hoodies-sweatshirts-2-vastra-loopback-raglan-crewnec",
            "Vintage athletic silhouette with triangular collar V-insert and wide ribbed cuffs.",
            "VASTRA Heritage",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            240,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/93/Gotham_-_NYC_%28Unsplash%29.jpg/960px-Gotham_-_NYC_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Heather Grey", "#9CA3AF", 36), new FashionCatalogSeeder.VariantSeedItem("S", "Navy", "#1E3A8A", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Heather Grey", "#9CA3AF", 36), new FashionCatalogSeeder.VariantSeedItem("M", "Navy", "#1E3A8A", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Heather Grey", "#9CA3AF", 36), new FashionCatalogSeeder.VariantSeedItem("L", "Navy", "#1E3A8A", 36), new FashionCatalogSeeder.VariantSeedItem("XL", "Heather Grey", "#9CA3AF", 12), new FashionCatalogSeeder.VariantSeedItem("XL", "Navy", "#1E3A8A", 12))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-hoodies-sweatshirts",
            "VASTRA Minimalist Half-Zip Fleece Pullover",
            "men-hoodies-sweatshirts-3-vastra-minimalist-half-zip-fle",
            "Brushed polar fleece with matte metal half-zipper and ergonomic side seam pockets.",
            "VASTRA Modern",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            114,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/3e/Hungary_%28Unsplash_lCVP-lu0kxk%29.jpg/960px-Hungary_%28Unsplash_lCVP-lu0kxk%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Sand Taupe", "#D4C5B9", 14), new FashionCatalogSeeder.VariantSeedItem("S", "Deep Slate", "#334155", 14), new FashionCatalogSeeder.VariantSeedItem("M", "Sand Taupe", "#D4C5B9", 14), new FashionCatalogSeeder.VariantSeedItem("M", "Deep Slate", "#334155", 14), new FashionCatalogSeeder.VariantSeedItem("L", "Sand Taupe", "#D4C5B9", 14), new FashionCatalogSeeder.VariantSeedItem("L", "Deep Slate", "#334155", 14), new FashionCatalogSeeder.VariantSeedItem("XL", "Sand Taupe", "#D4C5B9", 15), new FashionCatalogSeeder.VariantSeedItem("XL", "Deep Slate", "#334155", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-hoodies-sweatshirts",
            "VASTRA Full-Zip Heavy Terry Urban Hoodie",
            "men-hoodies-sweatshirts-4-vastra-full-zip-heavy-terry-ur",
            "Heavy gauge two-way YKK metal zipper with reinforced split kangaroo front pockets.",
            "VASTRA Street",
            new BigDecimal("4199.00"),
            new BigDecimal("2699.00"),
            71,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/ad/Man_Hoodie_Salamanca_%28Unsplash%29.jpg/960px-Man_Hoodie_Salamanca_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("M", "Carbon Black", "#0F172A", 17), new FashionCatalogSeeder.VariantSeedItem("L", "Carbon Black", "#0F172A", 17), new FashionCatalogSeeder.VariantSeedItem("XL", "Carbon Black", "#0F172A", 18), new FashionCatalogSeeder.VariantSeedItem("XXL", "Carbon Black", "#0F172A", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-hoodies-sweatshirts",
            "VASTRA High-Density Micro Typography Hoodie",
            "men-hoodies-sweatshirts-5-vastra-high-density-micro-typo",
            "Subtle raised rubber tonal logo lettering across chest on premium peach-finish cotton.",
            "VASTRA Street",
            new BigDecimal("3699.00"),
            new BigDecimal("2299.00"),
            162,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://live.staticflickr.com/3926/15186687416_69d7e18458_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Dusty Rose", "#FDA4AF", 20), new FashionCatalogSeeder.VariantSeedItem("S", "Onyx", "#000000", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Dusty Rose", "#FDA4AF", 20), new FashionCatalogSeeder.VariantSeedItem("M", "Onyx", "#000000", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Dusty Rose", "#FDA4AF", 20), new FashionCatalogSeeder.VariantSeedItem("L", "Onyx", "#000000", 20), new FashionCatalogSeeder.VariantSeedItem("XL", "Dusty Rose", "#FDA4AF", 21), new FashionCatalogSeeder.VariantSeedItem("XL", "Onyx", "#000000", 21))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-hoodies-sweatshirts",
            "VASTRA Thermal Waffle Lined Winter Hoodie",
            "men-hoodies-sweatshirts-6-vastra-thermal-waffle-lined-wi",
            "Double-layered heavyweight garment with soft waffle thermal lining inside.",
            "VASTRA Heritage",
            new BigDecimal("4499.00"),
            new BigDecimal("2899.00"),
            70,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://live.staticflickr.com/3860/15209330512_322342c255_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("M", "Espresso Melange", "#451A03", 23), new FashionCatalogSeeder.VariantSeedItem("L", "Espresso Melange", "#451A03", 23), new FashionCatalogSeeder.VariantSeedItem("XL", "Espresso Melange", "#451A03", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-hoodies-sweatshirts",
            "VASTRA Oversized Acid Washed Sweatshirt",
            "men-hoodies-sweatshirts-7-vastra-oversized-acid-washed-s",
            "Sun-faded stone wash with drop shoulder aesthetic and distress ribbed detailing.",
            "VASTRA Street",
            new BigDecimal("3199.00"),
            new BigDecimal("1899.00"),
            105,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/3891/15206663221_a2be52fc71_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Faded Charcoal", "#374151", 26), new FashionCatalogSeeder.VariantSeedItem("M", "Faded Charcoal", "#374151", 26), new FashionCatalogSeeder.VariantSeedItem("L", "Faded Charcoal", "#374151", 26), new FashionCatalogSeeder.VariantSeedItem("XL", "Faded Charcoal", "#374151", 27))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-hoodies-sweatshirts",
            "VASTRA Cashmere-Touch Luxury Knit Hoodie",
            "men-hoodies-sweatshirts-8-vastra-cashmere-touch-luxury-k",
            "Knitted fine-gauge blend designed for seamless pairing underneath formal overcoats.",
            "VASTRA Atelier",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            117,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://live.staticflickr.com/3864/15186687526_109ca1de96_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("S", "Oatmeal Beige", "#E7E5E4", 29), new FashionCatalogSeeder.VariantSeedItem("M", "Oatmeal Beige", "#E7E5E4", 29), new FashionCatalogSeeder.VariantSeedItem("L", "Oatmeal Beige", "#E7E5E4", 29), new FashionCatalogSeeder.VariantSeedItem("XL", "Oatmeal Beige", "#E7E5E4", 30))
        ));

        // Category: men-blazers
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-blazers",
            "VASTRA Super 130s Merino Wool Blazer",
            "men-blazers-1-vastra-super-130s-merino-wool-",
            "Tailored from Italian Vitale Barberis Canonico merino wool with pick-stitched lapels.",
            "VASTRA Tailored",
            new BigDecimal("12999.00"),
            new BigDecimal("8499.00"),
            264,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1617137984095-74e4e5e3613f?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1617137984095-74e4e5e3613f?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Midnight Navy", "#0F172A", 33), new FashionCatalogSeeder.VariantSeedItem("38", "Charcoal Wool", "#334155", 33), new FashionCatalogSeeder.VariantSeedItem("40", "Midnight Navy", "#0F172A", 33), new FashionCatalogSeeder.VariantSeedItem("40", "Charcoal Wool", "#334155", 33), new FashionCatalogSeeder.VariantSeedItem("42", "Midnight Navy", "#0F172A", 33), new FashionCatalogSeeder.VariantSeedItem("42", "Charcoal Wool", "#334155", 33), new FashionCatalogSeeder.VariantSeedItem("44", "Midnight Navy", "#0F172A", 33), new FashionCatalogSeeder.VariantSeedItem("44", "Charcoal Wool", "#334155", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-blazers",
            "VASTRA Unstructured Summer Linen Blazer",
            "men-blazers-2-vastra-unstructured-summer-lin",
            "Zero shoulder padding, partial butterfly lining, patch pockets, and breezy European linen.",
            "VASTRA Studio",
            new BigDecimal("8999.00"),
            new BigDecimal("5799.00"),
            288,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://images.unsplash.com/photo-1593030761757-71fae45fa0e7?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1593030761757-71fae45fa0e7?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Natural Flax", "#E2D9CC", 36), new FashionCatalogSeeder.VariantSeedItem("38", "Sky Blue", "#93C5FD", 36), new FashionCatalogSeeder.VariantSeedItem("40", "Natural Flax", "#E2D9CC", 36), new FashionCatalogSeeder.VariantSeedItem("40", "Sky Blue", "#93C5FD", 36), new FashionCatalogSeeder.VariantSeedItem("42", "Natural Flax", "#E2D9CC", 36), new FashionCatalogSeeder.VariantSeedItem("42", "Sky Blue", "#93C5FD", 36), new FashionCatalogSeeder.VariantSeedItem("44", "Natural Flax", "#E2D9CC", 36), new FashionCatalogSeeder.VariantSeedItem("44", "Sky Blue", "#93C5FD", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-blazers",
            "VASTRA Double-Breasted Peak Lapel Blazer",
            "men-blazers-3-vastra-double-breasted-peak-la",
            "6-on-2 button stance, wide peak lapels, and horn buttons for commanding formal elegance.",
            "VASTRA Tailored",
            new BigDecimal("13999.00"),
            new BigDecimal("8999.00"),
            112,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/e/e9/Blazer_Jackets_on_Rack_%28Unsplash%29.jpg/960px-Blazer_Jackets_on_Rack_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Raven Black", "#000000", 14), new FashionCatalogSeeder.VariantSeedItem("38", "Navy Chalkstripe", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("40", "Raven Black", "#000000", 14), new FashionCatalogSeeder.VariantSeedItem("40", "Navy Chalkstripe", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("42", "Raven Black", "#000000", 14), new FashionCatalogSeeder.VariantSeedItem("42", "Navy Chalkstripe", "#1E3A8A", 14), new FashionCatalogSeeder.VariantSeedItem("44", "Raven Black", "#000000", 14), new FashionCatalogSeeder.VariantSeedItem("44", "Navy Chalkstripe", "#1E3A8A", 14))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-blazers",
            "VASTRA Textured Wool-Silk Hopsack Blazer",
            "men-blazers-4-vastra-textured-wool-silk-hops",
            "Open hopsack weave resisting wrinkles while providing dimensional depth and breathability.",
            "VASTRA Atelier",
            new BigDecimal("10999.00"),
            new BigDecimal("7199.00"),
            136,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/e/e4/Business_Professional_%28Unsplash%29.jpg/960px-Business_Professional_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Cobalt Blue", "#1D4ED8", 17), new FashionCatalogSeeder.VariantSeedItem("38", "Sage Grey", "#64748B", 17), new FashionCatalogSeeder.VariantSeedItem("40", "Cobalt Blue", "#1D4ED8", 17), new FashionCatalogSeeder.VariantSeedItem("40", "Sage Grey", "#64748B", 17), new FashionCatalogSeeder.VariantSeedItem("42", "Cobalt Blue", "#1D4ED8", 17), new FashionCatalogSeeder.VariantSeedItem("42", "Sage Grey", "#64748B", 17), new FashionCatalogSeeder.VariantSeedItem("44", "Cobalt Blue", "#1D4ED8", 17), new FashionCatalogSeeder.VariantSeedItem("44", "Sage Grey", "#64748B", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-blazers",
            "VASTRA Cotton-Corduroy Single Breasted Blazer",
            "men-blazers-5-vastra-cotton-corduroy-single-",
            "Soft narrow wale corduroy jacket with leather buttons and elbow patch detailing.",
            "VASTRA Heritage",
            new BigDecimal("7999.00"),
            new BigDecimal("4999.00"),
            160,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9c/Businessman_checking_the_time_%28Unsplash%29.jpg/960px-Businessman_checking_the_time_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Cognac Brown", "#92400E", 20), new FashionCatalogSeeder.VariantSeedItem("38", "Hunter Green", "#14532D", 20), new FashionCatalogSeeder.VariantSeedItem("40", "Cognac Brown", "#92400E", 20), new FashionCatalogSeeder.VariantSeedItem("40", "Hunter Green", "#14532D", 20), new FashionCatalogSeeder.VariantSeedItem("42", "Cognac Brown", "#92400E", 20), new FashionCatalogSeeder.VariantSeedItem("42", "Hunter Green", "#14532D", 20), new FashionCatalogSeeder.VariantSeedItem("44", "Cognac Brown", "#92400E", 20), new FashionCatalogSeeder.VariantSeedItem("44", "Hunter Green", "#14532D", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-blazers",
            "VASTRA Velvet Evening Smoking Jacket",
            "men-blazers-6-vastra-velvet-evening-smoking-",
            "Plush silk-blend velvet with black satin shawl lapels and silk covered buttons.",
            "VASTRA Black Label",
            new BigDecimal("14999.00"),
            new BigDecimal("9999.00"),
            138,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/1/1e/Elegant_man_in_the_autumn_%28Unsplash%29.jpg/960px-Elegant_man_in_the_autumn_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Emerald Green", "#064E3B", 23), new FashionCatalogSeeder.VariantSeedItem("38", "Royal Burgundy", "#831843", 23), new FashionCatalogSeeder.VariantSeedItem("40", "Emerald Green", "#064E3B", 23), new FashionCatalogSeeder.VariantSeedItem("40", "Royal Burgundy", "#831843", 23), new FashionCatalogSeeder.VariantSeedItem("42", "Emerald Green", "#064E3B", 23), new FashionCatalogSeeder.VariantSeedItem("42", "Royal Burgundy", "#831843", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-blazers",
            "VASTRA Windowpane Check Sartorial Blazer",
            "men-blazers-7-vastra-windowpane-check-sartor",
            "Subtle windowpane plaid woven over fine wool, paired with horn buttons.",
            "VASTRA Tailored",
            new BigDecimal("11499.00"),
            new BigDecimal("7499.00"),
            104,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/d/da/Elegant_man_with_a_laptop_%28Unsplash%29.jpg/960px-Elegant_man_with_a_laptop_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Grey/Blue Windowpane", "#475569", 26), new FashionCatalogSeeder.VariantSeedItem("40", "Grey/Blue Windowpane", "#475569", 26), new FashionCatalogSeeder.VariantSeedItem("42", "Grey/Blue Windowpane", "#475569", 26), new FashionCatalogSeeder.VariantSeedItem("44", "Grey/Blue Windowpane", "#475569", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-blazers",
            "VASTRA Travel Knit Stretch Jersey Blazer",
            "men-blazers-8-vastra-travel-knit-stretch-jer",
            "Wrinkle-free high-recovery stretch knit designed for jet-set business travel.",
            "VASTRA Modern",
            new BigDecimal("6999.00"),
            new BigDecimal("4499.00"),
            116,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/31/Hipster_Professional_%28Unsplash%29.jpg/960px-Hipster_Professional_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Slate Charcoal", "#1E293B", 29), new FashionCatalogSeeder.VariantSeedItem("40", "Slate Charcoal", "#1E293B", 29), new FashionCatalogSeeder.VariantSeedItem("42", "Slate Charcoal", "#1E293B", 29), new FashionCatalogSeeder.VariantSeedItem("44", "Slate Charcoal", "#1E293B", 29))
        ));

        // Category: men-suits
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-suits",
            "VASTRA Bespoke Italian Tuxedo Two-Piece",
            "men-suits-1-vastra-bespoke-italian-tuxedo-",
            "Super 140s wool tuxedo with black silk faille shawl lapels and single-button closure.",
            "VASTRA Tailored",
            new BigDecimal("24999.00"),
            new BigDecimal("16999.00"),
            256,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1594938298603-c8148c4dae35?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1594938298603-c8148c4dae35?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Black Tie Obsidian", "#050505", 32), new FashionCatalogSeeder.VariantSeedItem("38", "Midnight Blue", "#0B132B", 32), new FashionCatalogSeeder.VariantSeedItem("40", "Black Tie Obsidian", "#050505", 32), new FashionCatalogSeeder.VariantSeedItem("40", "Midnight Blue", "#0B132B", 32), new FashionCatalogSeeder.VariantSeedItem("42", "Black Tie Obsidian", "#050505", 32), new FashionCatalogSeeder.VariantSeedItem("42", "Midnight Blue", "#0B132B", 32), new FashionCatalogSeeder.VariantSeedItem("44", "Black Tie Obsidian", "#050505", 32), new FashionCatalogSeeder.VariantSeedItem("44", "Midnight Blue", "#0B132B", 32))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-suits",
            "VASTRA Modern Tailored Navy Two-Piece Suit",
            "men-suits-2-vastra-modern-tailored-navy-tw",
            "Single-breasted 2-button jacket with flat-front trousers tailored from Australian wool.",
            "VASTRA Tailored",
            new BigDecimal("17999.00"),
            new BigDecimal("11999.00"),
            140,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://images.unsplash.com/photo-1598808503746-f34c53b9323e?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1598808503746-f34c53b9323e?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Classic Navy", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("40", "Classic Navy", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("42", "Classic Navy", "#1E3A8A", 35), new FashionCatalogSeeder.VariantSeedItem("44", "Classic Navy", "#1E3A8A", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-suits",
            "VASTRA Charcoal Herringbone Three-Piece Suit",
            "men-suits-3-vastra-charcoal-herringbone-th",
            "Includes matching tailored waistcoat, peak lapel jacket, and straight cut trousers.",
            "VASTRA Tailored",
            new BigDecimal("22999.00"),
            new BigDecimal("14999.00"),
            52,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4b/Elegant_man_with_hot_coffee_%28Unsplash%29.jpg/960px-Elegant_man_with_hot_coffee_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Charcoal Herringbone", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("40", "Charcoal Herringbone", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("42", "Charcoal Herringbone", "#374151", 13), new FashionCatalogSeeder.VariantSeedItem("44", "Charcoal Herringbone", "#374151", 13))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-suits",
            "VASTRA Pure Summer Linen Resort Suit",
            "men-suits-4-vastra-pure-summer-linen-resor",
            "Lightweight unlined linen jacket paired with pleated drawstring matching trousers.",
            "VASTRA Studio",
            new BigDecimal("14999.00"),
            new BigDecimal("9999.00"),
            128,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f4/Elegant_man_loosening_tie_%28Unsplash%29.jpg/960px-Elegant_man_loosening_tie_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Natural Ecru", "#E7E5E4", 16), new FashionCatalogSeeder.VariantSeedItem("38", "Sage", "#6B7280", 16), new FashionCatalogSeeder.VariantSeedItem("40", "Natural Ecru", "#E7E5E4", 16), new FashionCatalogSeeder.VariantSeedItem("40", "Sage", "#6B7280", 16), new FashionCatalogSeeder.VariantSeedItem("42", "Natural Ecru", "#E7E5E4", 16), new FashionCatalogSeeder.VariantSeedItem("42", "Sage", "#6B7280", 16), new FashionCatalogSeeder.VariantSeedItem("44", "Natural Ecru", "#E7E5E4", 16), new FashionCatalogSeeder.VariantSeedItem("44", "Sage", "#6B7280", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-suits",
            "VASTRA Prince of Wales Double-Breasted Suit",
            "men-suits-5-vastra-prince-of-wales-double-",
            "Distinguished Glen check pattern with bold peak lapels and structured roped shoulders.",
            "VASTRA Atelier",
            new BigDecimal("21999.00"),
            new BigDecimal("14499.00"),
            57,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/30/Elegant_man_tying_shoes_%28Unsplash%29.jpg/960px-Elegant_man_tying_shoes_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Grey Glen Check", "#4B5563", 19), new FashionCatalogSeeder.VariantSeedItem("40", "Grey Glen Check", "#4B5563", 19), new FashionCatalogSeeder.VariantSeedItem("42", "Grey Glen Check", "#4B5563", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-suits",
            "VASTRA Royal Blue Executive Wool Suit",
            "men-suits-6-vastra-royal-blue-executive-wo",
            "Rich royal blue wool twill designed for boardroom authority and wedding guest style.",
            "VASTRA Tailored",
            new BigDecimal("18999.00"),
            new BigDecimal("12499.00"),
            88,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b2/Suit_and_tie_%28Unsplash%29.jpg/960px-Suit_and_tie_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Executive Royal Blue", "#1D4ED8", 22), new FashionCatalogSeeder.VariantSeedItem("40", "Executive Royal Blue", "#1D4ED8", 22), new FashionCatalogSeeder.VariantSeedItem("42", "Executive Royal Blue", "#1D4ED8", 22), new FashionCatalogSeeder.VariantSeedItem("44", "Executive Royal Blue", "#1D4ED8", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-suits",
            "VASTRA Jet Black Slim Modern Prom Suit",
            "men-suits-7-vastra-jet-black-slim-modern-p",
            "Sharp contemporary silhouette with narrow notch lapels and tapered trouser cut.",
            "VASTRA Modern",
            new BigDecimal("15999.00"),
            new BigDecimal("10499.00"),
            100,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/7126/13972948504_67f6dc37ba_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Jet Black", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("40", "Jet Black", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("42", "Jet Black", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("44", "Jet Black", "#000000", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-suits",
            "VASTRA Burgundy Wool Wedding Tuxedo Suit",
            "men-suits-8-vastra-burgundy-wool-wedding-t",
            "Decadent rich burgundy wool with black contrast satin peak lapels and silk side stripe.",
            "VASTRA Black Label",
            new BigDecimal("23999.00"),
            new BigDecimal("15999.00"),
            84,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/7/78/Packing_for_a_business_trip_%28Unsplash%29.jpg/960px-Packing_for_a_business_trip_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Deep Burgundy", "#4A0E17", 28), new FashionCatalogSeeder.VariantSeedItem("40", "Deep Burgundy", "#4A0E17", 28), new FashionCatalogSeeder.VariantSeedItem("42", "Deep Burgundy", "#4A0E17", 28))
        ));

        // Category: men-ethnic-wear
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-ethnic-wear",
            "VASTRA Embroidered Silk Blend Sherwani",
            "men-ethnic-wear-1-vastra-embroidered-silk-blend-",
            "Intricate gold thread zardozi embroidery over fine raw silk with handcrafted jeweled buttons.",
            "VASTRA Heritage",
            new BigDecimal("19999.00"),
            new BigDecimal("12999.00"),
            248,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a1/Rajput_Sherwani_2014-04-23_04-27.JPG/960px-Rajput_Sherwani_2014-04-23_04-27.JPG?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Ivory Cream", "#FEF3C7", 31), new FashionCatalogSeeder.VariantSeedItem("38", "Royal Gold", "#D97706", 31), new FashionCatalogSeeder.VariantSeedItem("40", "Ivory Cream", "#FEF3C7", 31), new FashionCatalogSeeder.VariantSeedItem("40", "Royal Gold", "#D97706", 31), new FashionCatalogSeeder.VariantSeedItem("42", "Ivory Cream", "#FEF3C7", 31), new FashionCatalogSeeder.VariantSeedItem("42", "Royal Gold", "#D97706", 31), new FashionCatalogSeeder.VariantSeedItem("44", "Ivory Cream", "#FEF3C7", 31), new FashionCatalogSeeder.VariantSeedItem("44", "Royal Gold", "#D97706", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-ethnic-wear",
            "VASTRA Pure Chanderi Silk Kurta Set",
            "men-ethnic-wear-2-vastra-pure-chanderi-silk-kurt",
            "Includes a lustrous straight-cut Chanderi kurta with tonal embroidery and churidar pants.",
            "VASTRA Heritage",
            new BigDecimal("6999.00"),
            new BigDecimal("4499.00"),
            272,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a8/Sherwani_pattern_in_Hyderabad.jpg/960px-Sherwani_pattern_in_Hyderabad.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Emerald Silk", "#065F46", 34), new FashionCatalogSeeder.VariantSeedItem("38", "Mustard Yellow", "#CA8A04", 34), new FashionCatalogSeeder.VariantSeedItem("40", "Emerald Silk", "#065F46", 34), new FashionCatalogSeeder.VariantSeedItem("40", "Mustard Yellow", "#CA8A04", 34), new FashionCatalogSeeder.VariantSeedItem("42", "Emerald Silk", "#065F46", 34), new FashionCatalogSeeder.VariantSeedItem("42", "Mustard Yellow", "#CA8A04", 34), new FashionCatalogSeeder.VariantSeedItem("44", "Emerald Silk", "#065F46", 34), new FashionCatalogSeeder.VariantSeedItem("44", "Mustard Yellow", "#CA8A04", 34))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-ethnic-wear",
            "VASTRA Structured Velvet Bandhgala Suit",
            "men-ethnic-wear-3-vastra-structured-velvet-bandh",
            "Royal Jodhpuri closed-neck bandhgala jacket crafted from plush velvet with pocket square.",
            "VASTRA Heritage",
            new BigDecimal("14999.00"),
            new BigDecimal("9999.00"),
            96,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/c/c5/Blue_khadi_kurta.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Midnight Black", "#09090B", 12), new FashionCatalogSeeder.VariantSeedItem("38", "Royal Navy", "#1E3A8A", 12), new FashionCatalogSeeder.VariantSeedItem("40", "Midnight Black", "#09090B", 12), new FashionCatalogSeeder.VariantSeedItem("40", "Royal Navy", "#1E3A8A", 12), new FashionCatalogSeeder.VariantSeedItem("42", "Midnight Black", "#09090B", 12), new FashionCatalogSeeder.VariantSeedItem("42", "Royal Navy", "#1E3A8A", 12), new FashionCatalogSeeder.VariantSeedItem("44", "Midnight Black", "#09090B", 12), new FashionCatalogSeeder.VariantSeedItem("44", "Royal Navy", "#1E3A8A", 12))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-ethnic-wear",
            "VASTRA Raw Silk Nehru Modi Jacket",
            "men-ethnic-wear-4-vastra-raw-silk-nehru-modi-jac",
            "Sleeveless Mandarin collar waistcoat with metallic buttons to layer over plain kurta shirts.",
            "VASTRA Heritage",
            new BigDecimal("4499.00"),
            new BigDecimal("2999.00"),
            120,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/62/Colorful_kurtas.jpg/960px-Colorful_kurtas.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Tussar Gold", "#B45309", 15), new FashionCatalogSeeder.VariantSeedItem("38", "Pistachio Green", "#84CC16", 15), new FashionCatalogSeeder.VariantSeedItem("40", "Tussar Gold", "#B45309", 15), new FashionCatalogSeeder.VariantSeedItem("40", "Pistachio Green", "#84CC16", 15), new FashionCatalogSeeder.VariantSeedItem("42", "Tussar Gold", "#B45309", 15), new FashionCatalogSeeder.VariantSeedItem("42", "Pistachio Green", "#84CC16", 15), new FashionCatalogSeeder.VariantSeedItem("44", "Tussar Gold", "#B45309", 15), new FashionCatalogSeeder.VariantSeedItem("44", "Pistachio Green", "#84CC16", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-ethnic-wear",
            "VASTRA Pathani Cotton Kurta Salwar Set",
            "men-ethnic-wear-5-vastra-pathani-cotton-kurta-sa",
            "Traditional Pathani silhouette with shirt collar, chest flap pockets, and relaxed salwar.",
            "VASTRA Heritage",
            new BigDecimal("4999.00"),
            new BigDecimal("3299.00"),
            144,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/3/38/Kurta_churidar_nehru_vest.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Jet Black", "#111827", 18), new FashionCatalogSeeder.VariantSeedItem("38", "Pristine White", "#FFFFFF", 18), new FashionCatalogSeeder.VariantSeedItem("40", "Jet Black", "#111827", 18), new FashionCatalogSeeder.VariantSeedItem("40", "Pristine White", "#FFFFFF", 18), new FashionCatalogSeeder.VariantSeedItem("42", "Jet Black", "#111827", 18), new FashionCatalogSeeder.VariantSeedItem("42", "Pristine White", "#FFFFFF", 18), new FashionCatalogSeeder.VariantSeedItem("44", "Jet Black", "#111827", 18), new FashionCatalogSeeder.VariantSeedItem("44", "Pristine White", "#FFFFFF", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-ethnic-wear",
            "VASTRA Mirror-Work Festive Kurta",
            "men-ethnic-wear-6-vastra-mirror-work-festive-kur",
            "Contemporary foil mirror-work detailing around the neckline and placket on pure viscose cotton.",
            "VASTRA Heritage",
            new BigDecimal("5499.00"),
            new BigDecimal("3599.00"),
            126,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/4/40/Kurta_closeup_sandalwood_buttons.jpg/960px-Kurta_closeup_sandalwood_buttons.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Ruby Red", "#991B1B", 21), new FashionCatalogSeeder.VariantSeedItem("38", "Turquoise", "#0D9488", 21), new FashionCatalogSeeder.VariantSeedItem("40", "Ruby Red", "#991B1B", 21), new FashionCatalogSeeder.VariantSeedItem("40", "Turquoise", "#0D9488", 21), new FashionCatalogSeeder.VariantSeedItem("42", "Ruby Red", "#991B1B", 21), new FashionCatalogSeeder.VariantSeedItem("42", "Turquoise", "#0D9488", 21))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-ethnic-wear",
            "VASTRA Lucknowi Chikankari Embroidered Kurta",
            "men-ethnic-wear-7-vastra-lucknowi-chikankari-emb",
            "Handcrafted intricate Chikankari floral embroidery on lightweight breathable pure mulmul.",
            "VASTRA Heritage",
            new BigDecimal("5999.00"),
            new BigDecimal("3999.00"),
            192,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://upload.wikimedia.org/wikipedia/commons/6/68/Kurta_ornate_side_open_chikan2.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail_unscaled"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Powder Blue", "#BAE6FD", 24), new FashionCatalogSeeder.VariantSeedItem("38", "Soft Peach", "#FFEDD5", 24), new FashionCatalogSeeder.VariantSeedItem("40", "Powder Blue", "#BAE6FD", 24), new FashionCatalogSeeder.VariantSeedItem("40", "Soft Peach", "#FFEDD5", 24), new FashionCatalogSeeder.VariantSeedItem("42", "Powder Blue", "#BAE6FD", 24), new FashionCatalogSeeder.VariantSeedItem("42", "Soft Peach", "#FFEDD5", 24), new FashionCatalogSeeder.VariantSeedItem("44", "Powder Blue", "#BAE6FD", 24), new FashionCatalogSeeder.VariantSeedItem("44", "Soft Peach", "#FFEDD5", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-ethnic-wear",
            "VASTRA Asymmetric Draped Indo-Western Kurta",
            "men-ethnic-wear-8-vastra-asymmetric-draped-indo-",
            "Modern crossover angled hemline with metal zipper accents and tailored trouser companion.",
            "VASTRA Modern",
            new BigDecimal("7499.00"),
            new BigDecimal("4999.00"),
            81,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/6/68/Kurta_pajamas_for_men_Indian_Dress.jpg/960px-Kurta_pajamas_for_men_Indian_Dress.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("38", "Charcoal Black", "#1F2937", 27), new FashionCatalogSeeder.VariantSeedItem("40", "Charcoal Black", "#1F2937", 27), new FashionCatalogSeeder.VariantSeedItem("42", "Charcoal Black", "#1F2937", 27))
        ));

        // Category: men-sneakers
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sneakers",
            "VASTRA Minimalist Italian Calfskin Low-Tops",
            "men-sneakers-1-vastra-minimalist-italian-calf",
            "Supple white Italian calf leather with cushioned Margom rubber cupsole and leather lining.",
            "VASTRA Footwear",
            new BigDecimal("6999.00"),
            new BigDecimal("4499.00"),
            324,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1549298916-b41d501d3772?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1549298916-b41d501d3772?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Triple White", "#FFFFFF", 32), new FashionCatalogSeeder.VariantSeedItem("UK 7", "White/Navy Tab", "#F8FAFC", 32), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Triple White", "#FFFFFF", 32), new FashionCatalogSeeder.VariantSeedItem("UK 8", "White/Navy Tab", "#F8FAFC", 32), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Triple White", "#FFFFFF", 32), new FashionCatalogSeeder.VariantSeedItem("UK 9", "White/Navy Tab", "#F8FAFC", 32), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Triple White", "#FFFFFF", 33), new FashionCatalogSeeder.VariantSeedItem("UK 10", "White/Navy Tab", "#F8FAFC", 33), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Triple White", "#FFFFFF", 33), new FashionCatalogSeeder.VariantSeedItem("UK 11", "White/Navy Tab", "#F8FAFC", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sneakers",
            "VASTRA Retro Suede Chunky Runner Sneakers",
            "men-sneakers-2-vastra-retro-suede-chunky-runn",
            "Multi-panel suede and nylon mesh runner with lightweight EVA midsole and gum traction sole.",
            "VASTRA Footwear",
            new BigDecimal("5999.00"),
            new BigDecimal("3799.00"),
            282,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://images.unsplash.com/photo-1600185365483-26d7a4cc7519?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1600185365483-26d7a4cc7519?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Off-White/Grey", "#E2E8F0", 35), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Olive/Taupe", "#65A30D", 35), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Off-White/Grey", "#E2E8F0", 35), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Olive/Taupe", "#65A30D", 35), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Off-White/Grey", "#E2E8F0", 35), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Olive/Taupe", "#65A30D", 35), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Off-White/Grey", "#E2E8F0", 36), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Olive/Taupe", "#65A30D", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sneakers",
            "VASTRA High-Top Leather Streetwear Sneakers",
            "men-sneakers-3-vastra-high-top-leather-street",
            "Padded collar, perforated toe box, and reinforced vulcanized rubber platform sole.",
            "VASTRA Street",
            new BigDecimal("6499.00"),
            new BigDecimal("4199.00"),
            134,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://images.unsplash.com/photo-1560769629-975ec94e6a86?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1560769629-975ec94e6a86?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Shadow Black", "#0A0A0A", 13), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Panda Black/White", "#111827", 13), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Shadow Black", "#0A0A0A", 13), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Panda Black/White", "#111827", 13), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Shadow Black", "#0A0A0A", 13), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Panda Black/White", "#111827", 13), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Shadow Black", "#0A0A0A", 14), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Panda Black/White", "#111827", 14), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Shadow Black", "#0A0A0A", 14), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Panda Black/White", "#111827", 14))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sneakers",
            "VASTRA Slip-On Suede Court Skate Sneakers",
            "men-sneakers-4-vastra-slip-on-suede-court-ska",
            "Elastic side gussets and rich water-resistant suede upper on durable waffle grip outsole.",
            "VASTRA Footwear",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            130,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Sand Suede", "#D4C5B9", 16), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Charcoal Suede", "#4B5563", 16), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Sand Suede", "#D4C5B9", 16), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Charcoal Suede", "#4B5563", 16), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Sand Suede", "#D4C5B9", 16), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Charcoal Suede", "#4B5563", 16), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Sand Suede", "#D4C5B9", 17), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Charcoal Suede", "#4B5563", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sneakers",
            "VASTRA Knit Breathable Cloud-Step Trainers",
            "men-sneakers-5-vastra-knit-breathable-cloud-s",
            "Seamless engineered sock knit upper with ultra-soft shock absorbing rebound sole.",
            "VASTRA Active",
            new BigDecimal("4499.00"),
            new BigDecimal("2799.00"),
            194,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://images.unsplash.com/photo-1511556532299-8f662fc26c06?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1511556532299-8f662fc26c06?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Stealth Black", "#18181B", 19), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Ash Grey", "#94A3B8", 19), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Stealth Black", "#18181B", 19), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Ash Grey", "#94A3B8", 19), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Stealth Black", "#18181B", 19), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Ash Grey", "#94A3B8", 19), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Stealth Black", "#18181B", 20), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Ash Grey", "#94A3B8", 20), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Stealth Black", "#18181B", 20), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Ash Grey", "#94A3B8", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sneakers",
            "VASTRA Monochrome Black-On-Black Low Sneakers",
            "men-sneakers-6-vastra-monochrome-black-on-bla",
            "Sleek tonal matte black leather low sneakers designed for both suit and denim pairing.",
            "VASTRA Footwear",
            new BigDecimal("6299.00"),
            new BigDecimal("3999.00"),
            89,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://images.unsplash.com/photo-1542291026-7eec264c27ff?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Total Black", "#000000", 22), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Total Black", "#000000", 22), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Total Black", "#000000", 22), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Total Black", "#000000", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sneakers",
            "VASTRA Vintage Basketball Leather High-Tops",
            "men-sneakers-7-vastra-vintage-basketball-leat",
            "Iconic court styling featuring colorblock leather panels and perforated ventilation.",
            "VASTRA Street",
            new BigDecimal("5799.00"),
            new BigDecimal("3699.00"),
            101,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/3a/Black_white_sneakers_logo_%28Unsplash%29.jpg/960px-Black_white_sneakers_logo_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "White/University Red", "#DC2626", 25), new FashionCatalogSeeder.VariantSeedItem("UK 8", "White/University Red", "#DC2626", 25), new FashionCatalogSeeder.VariantSeedItem("UK 9", "White/University Red", "#DC2626", 25), new FashionCatalogSeeder.VariantSeedItem("UK 10", "White/University Red", "#DC2626", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sneakers",
            "VASTRA Luxury Distressed Runner Sneakers",
            "men-sneakers-8-vastra-luxury-distressed-runne",
            "Artisanal hand-brushed scuff accents and raw sponge tongue on stacked runner platform.",
            "VASTRA Black Label",
            new BigDecimal("7999.00"),
            new BigDecimal("5299.00"),
            113,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c7/Dan_carlson_2016_%28Unsplash%29.jpg/960px-Dan_carlson_2016_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Vintage Cream", "#FEF08A", 28), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Vintage Cream", "#FEF08A", 28), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Vintage Cream", "#FEF08A", 28), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Vintage Cream", "#FEF08A", 29))
        ));

        // Category: men-formal-shoes
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-formal-shoes",
            "VASTRA Goodyear-Welted Leather Oxford Shoes",
            "men-formal-shoes-1-vastra-goodyear-welted-leather",
            "Hand-burnished full-grain crust calfskin with closed lacing and oak bark leather soles.",
            "VASTRA Footwear",
            new BigDecimal("8999.00"),
            new BigDecimal("5999.00"),
            314,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1533867617858-e7b97e060509?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1533867617858-e7b97e060509?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Espresso Brown", "#451A03", 31), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Classic Black", "#0A0A0A", 31), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Espresso Brown", "#451A03", 31), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Classic Black", "#0A0A0A", 31), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Espresso Brown", "#451A03", 31), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Classic Black", "#0A0A0A", 31), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Espresso Brown", "#451A03", 32), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Classic Black", "#0A0A0A", 32), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Espresso Brown", "#451A03", 32), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Classic Black", "#0A0A0A", 32))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-formal-shoes",
            "VASTRA Double Monk Strap Leather Shoes",
            "men-formal-shoes-2-vastra-double-monk-strap-leath",
            "Sleek dual brass buckle closure with cap toe and cushioned memory foam insole.",
            "VASTRA Footwear",
            new BigDecimal("7999.00"),
            new BigDecimal("5299.00"),
            274,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://images.unsplash.com/photo-1560343090-f0409e92791a?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1560343090-f0409e92791a?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Cognac Tan", "#92400E", 34), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Midnight Black", "#000000", 34), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Cognac Tan", "#92400E", 34), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Midnight Black", "#000000", 34), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Cognac Tan", "#92400E", 34), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Midnight Black", "#000000", 34), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Cognac Tan", "#92400E", 35), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Midnight Black", "#000000", 35))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-formal-shoes",
            "VASTRA Handcrafted Brogue Derby Shoes",
            "men-formal-shoes-3-vastra-handcrafted-brogue-derb",
            "Traditional wingtip perforations with serrated edge detailing on durable welted rubber soles.",
            "VASTRA Footwear",
            new BigDecimal("7499.00"),
            new BigDecimal("4899.00"),
            124,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://images.unsplash.com/photo-1608256246200-53e635b5b65f?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1608256246200-53e635b5b65f?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Rich Burgundy", "#831843", 12), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Tan Leather", "#B45309", 12), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Rich Burgundy", "#831843", 12), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Tan Leather", "#B45309", 12), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Rich Burgundy", "#831843", 12), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Tan Leather", "#B45309", 12), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Rich Burgundy", "#831843", 13), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Tan Leather", "#B45309", 13), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Rich Burgundy", "#831843", 13), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Tan Leather", "#B45309", 13))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-formal-shoes",
            "VASTRA Patent Leather Black Tie Tuxedo Shoes",
            "men-formal-shoes-4-vastra-patent-leather-black-ti",
            "High-gloss mirror patent leather with grosgrain ribbon laces for formal black-tie events.",
            "VASTRA Footwear",
            new BigDecimal("8499.00"),
            new BigDecimal("5499.00"),
            61,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://live.staticflickr.com/6067/6098069354_ea78667d25.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Patent Mirror Black", "#000000", 15), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Patent Mirror Black", "#000000", 15), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Patent Mirror Black", "#000000", 15), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Patent Mirror Black", "#000000", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-formal-shoes",
            "VASTRA Chelsea Dress Boots in Box Calf",
            "men-formal-shoes-5-vastra-chelsea-dress-boots-in-",
            "Elasticated side panels, pull tabs, and sleek chiselled toe on slim leather welted sole.",
            "VASTRA Footwear",
            new BigDecimal("8999.00"),
            new BigDecimal("5899.00"),
            146,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://live.staticflickr.com/3941/15532139019_00371f7e0b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Black Calfskin", "#111827", 18), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Dark Chestnut", "#78350F", 18), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Black Calfskin", "#111827", 18), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Dark Chestnut", "#78350F", 18), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Black Calfskin", "#111827", 18), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Dark Chestnut", "#78350F", 18), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Black Calfskin", "#111827", 19), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Dark Chestnut", "#78350F", 19))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-formal-shoes",
            "VASTRA Penny Loafer in Full-Grain Leather",
            "men-formal-shoes-6-vastra-penny-loafer-in-full-gr",
            "Classic saddle strap cut-out with hand-stitched apron moccasin construction.",
            "VASTRA Footwear",
            new BigDecimal("6999.00"),
            new BigDecimal("4499.00"),
            214,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/b/ba/Brown_leather_boots_on_a_wood_floor_%28Unsplash%29.jpg/960px-Brown_leather_boots_on_a_wood_floor_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Deep Cordovan", "#4A0E17", 21), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Walnut Brown", "#5A3825", 21), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Deep Cordovan", "#4A0E17", 21), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Walnut Brown", "#5A3825", 21), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Deep Cordovan", "#4A0E17", 21), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Walnut Brown", "#5A3825", 21), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Deep Cordovan", "#4A0E17", 22), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Walnut Brown", "#5A3825", 22), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Deep Cordovan", "#4A0E17", 22), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Walnut Brown", "#5A3825", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-formal-shoes",
            "VASTRA Single Monk Strap Cap-Toe Shoes",
            "men-formal-shoes-7-vastra-single-monk-strap-cap-t",
            "Clean minimalist single gunmetal buckle strap with tapered almond toe profile.",
            "VASTRA Footwear",
            new BigDecimal("7299.00"),
            new BigDecimal("4699.00"),
            97,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/1/15/Business_man_is_putting_on_elegant_shoes_%28Unsplash%29.jpg/960px-Business_man_is_putting_on_elegant_shoes_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Black Onyx", "#171717", 24), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Black Onyx", "#171717", 24), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Black Onyx", "#171717", 24), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Black Onyx", "#171717", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-formal-shoes",
            "VASTRA Wholecut Seamless Leather Dress Shoes",
            "men-formal-shoes-8-vastra-wholecut-seamless-leath",
            "Crafted from a single flawless piece of premium calfskin with no exterior seams.",
            "VASTRA Footwear",
            new BigDecimal("9999.00"),
            new BigDecimal("6699.00"),
            109,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/0/0f/Elegant_man_tying_shoes_%28Unsplash_ryVaXaOJO2Q%29.jpg/960px-Elegant_man_tying_shoes_%28Unsplash_ryVaXaOJO2Q%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Antique Brown Patina", "#713F12", 27), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Antique Brown Patina", "#713F12", 27), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Antique Brown Patina", "#713F12", 27), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Antique Brown Patina", "#713F12", 28))
        ));

        // Category: men-casual-shoes
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-casual-shoes",
            "VASTRA Suede Penny Loafers with Rubber Sole",
            "men-casual-shoes-1-vastra-suede-penny-loafers-wit",
            "Velvety Italian suede with flexible unlined construction and low-profile studded rubber sole.",
            "VASTRA Footwear",
            new BigDecimal("5999.00"),
            new BigDecimal("3899.00"),
            456,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://live.staticflickr.com/638/23498624242_8f3a1efa80.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Sand Taupe", "#D4C5B9", 30), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Navy Suede", "#1E3A8A", 30), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Chocolate Suede", "#451A03", 30), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Sand Taupe", "#D4C5B9", 30), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Navy Suede", "#1E3A8A", 30), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Chocolate Suede", "#451A03", 30), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Sand Taupe", "#D4C5B9", 30), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Navy Suede", "#1E3A8A", 30), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Chocolate Suede", "#451A03", 30), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Sand Taupe", "#D4C5B9", 31), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Navy Suede", "#1E3A8A", 31), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Chocolate Suede", "#451A03", 31), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Sand Taupe", "#D4C5B9", 31), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Navy Suede", "#1E3A8A", 31), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Chocolate Suede", "#451A03", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-casual-shoes",
            "VASTRA Driving Moccasins with Pebble Sole",
            "men-casual-shoes-2-vastra-driving-moccasins-with-",
            "Supple tumbled calfskin with hand-sewn vamp and signature rubber pebble heel grip.",
            "VASTRA Footwear",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            266,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://live.staticflickr.com/2404/2040524391_a9939593ee_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Tan Tan", "#B45309", 33), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Black Leather", "#000000", 33), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Tan Tan", "#B45309", 33), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Black Leather", "#000000", 33), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Tan Tan", "#B45309", 33), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Black Leather", "#000000", 33), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Tan Tan", "#B45309", 34), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Black Leather", "#000000", 34))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-casual-shoes",
            "VASTRA Desert Chukka Boots in Suede",
            "men-casual-shoes-3-vastra-desert-chukka-boots-in-",
            "Two-eyelet lace-up ankle boot built on natural crepe rubber sole with padded footbed.",
            "VASTRA Footwear",
            new BigDecimal("6299.00"),
            new BigDecimal("3999.00"),
            264,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/3f/Man_wearing_loafers_%28Unsplash%29.jpg/960px-Man_wearing_loafers_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Oatmeal Suede", "#E7E5E4", 36), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Charcoal Suede", "#374151", 36), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Oatmeal Suede", "#E7E5E4", 36), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Charcoal Suede", "#374151", 36), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Oatmeal Suede", "#E7E5E4", 36), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Charcoal Suede", "#374151", 36), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Oatmeal Suede", "#E7E5E4", 12), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Charcoal Suede", "#374151", 12), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Oatmeal Suede", "#E7E5E4", 12), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Charcoal Suede", "#374151", 12))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-casual-shoes",
            "VASTRA Traditional Spanish Jute Espadrilles",
            "men-casual-shoes-4-vastra-traditional-spanish-jut",
            "Eco-friendly natural jute rope sole reinforced with vulcanized rubber and breathable canvas.",
            "VASTRA Footwear",
            new BigDecimal("2999.00"),
            new BigDecimal("1899.00"),
            114,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/0/00/Anton_Darius_-_Sollers_2016-10-30_%28Unsplash%29.jpg/960px-Anton_Darius_-_Sollers_2016-10-30_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Striped Navy", "#1E293B", 14), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Natural Ecru", "#F5F5F4", 14), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Striped Navy", "#1E293B", 14), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Natural Ecru", "#F5F5F4", 14), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Striped Navy", "#1E293B", 14), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Natural Ecru", "#F5F5F4", 14), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Striped Navy", "#1E293B", 15), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Natural Ecru", "#F5F5F4", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-casual-shoes",
            "VASTRA Tassel Loafers in Pull-Up Leather",
            "men-casual-shoes-5-vastra-tassel-loafers-in-pull-",
            "Twin leather tassels with braided apron detailing on lightweight shock-absorbent sole.",
            "VASTRA Footwear",
            new BigDecimal("6499.00"),
            new BigDecimal("4199.00"),
            69,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://live.staticflickr.com/693/22979029684_25b6b899ac.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Burgundy Pull-Up", "#7F1D1D", 17), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Burgundy Pull-Up", "#7F1D1D", 17), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Burgundy Pull-Up", "#7F1D1D", 17), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Burgundy Pull-Up", "#7F1D1D", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-casual-shoes",
            "VASTRA Boat Shoes with 360 Lacing",
            "men-casual-shoes-6-vastra-boat-shoes-with-360-lac",
            "Saltwater-resistant oil-tanned leather with non-marking siped wet-traction rubber sole.",
            "VASTRA Footwear",
            new BigDecimal("4999.00"),
            new BigDecimal("3199.00"),
            81,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9d/Boat_shoes_and_jeans_%28Unsplash%29.jpg/960px-Boat_shoes_and_jeans_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Classic Navy/Brown", "#1E3A8A", 20), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Classic Navy/Brown", "#1E3A8A", 20), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Classic Navy/Brown", "#1E3A8A", 20), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Classic Navy/Brown", "#1E3A8A", 21))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-casual-shoes",
            "VASTRA Venetian Slip-On Loafers",
            "men-casual-shoes-7-vastra-venetian-slip-on-loafer",
            "Minimalist plain-toe loafer with no strap or ornamentation for a clean contemporary profile.",
            "VASTRA Footwear",
            new BigDecimal("5799.00"),
            new BigDecimal("3699.00"),
            93,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/5708/23581122896_0a4a19176f.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Black Calf", "#18181B", 23), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Black Calf", "#18181B", 23), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Black Calf", "#18181B", 23), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Black Calf", "#18181B", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-casual-shoes",
            "VASTRA Wallabee Suede Crepe Wedge Shoes",
            "men-casual-shoes-8-vastra-wallabee-suede-crepe-we",
            "Retro moccasin lace-up silhouette with dual eyelets and thick crepe wedge sole.",
            "VASTRA Footwear",
            new BigDecimal("6199.00"),
            new BigDecimal("3999.00"),
            105,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://live.staticflickr.com/596/22980292693_61e25310f3_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Maple Suede", "#D97706", 26), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Maple Suede", "#D97706", 26), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Maple Suede", "#D97706", 26), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Maple Suede", "#D97706", 27))
        ));

        // Category: men-sandals
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sandals",
            "VASTRA Criss-Cross Leather Slide Sandals",
            "men-sandals-1-vastra-criss-cross-leather-sli",
            "Wide crossover straps in oily waxed pull-up leather with ergonomic padded footbed.",
            "VASTRA Footwear",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            234,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/2/27/Dhruv_Deshmukh_2017_%28Unsplash%29.jpg/960px-Dhruv_Deshmukh_2017_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Dark Chestnut", "#5A3825", 29), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Jet Black", "#0A0A0A", 29), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Dark Chestnut", "#5A3825", 29), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Jet Black", "#0A0A0A", 29), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Dark Chestnut", "#5A3825", 29), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Jet Black", "#0A0A0A", 29), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Dark Chestnut", "#5A3825", 30), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Jet Black", "#0A0A0A", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sandals",
            "VASTRA Contoured Cork Footbed Dual-Strap Slides",
            "men-sandals-2-vastra-contoured-cork-footbed-",
            "Natural cork-latex footbed with arch support, suede insole lining, and brass buckles.",
            "VASTRA Footwear",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            324,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/1/1b/Living_in_green_%28Unsplash%29.jpg/960px-Living_in_green_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Mocca Suede", "#78350F", 32), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Onyx Leather", "#1F2937", 32), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Mocca Suede", "#78350F", 32), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Onyx Leather", "#1F2937", 32), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Mocca Suede", "#78350F", 32), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Onyx Leather", "#1F2937", 32), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Mocca Suede", "#78350F", 33), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Onyx Leather", "#1F2937", 33), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Mocca Suede", "#78350F", 33), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Onyx Leather", "#1F2937", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sandals",
            "VASTRA Fisherman Woven Leather Sandals",
            "men-sandals-3-vastra-fisherman-woven-leather",
            "Interwoven leather cage design with adjustable ankle buckle strap and flexible rubber sole.",
            "VASTRA Footwear",
            new BigDecimal("4299.00"),
            new BigDecimal("2699.00"),
            141,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://live.staticflickr.com/2450/3699056198_1b73a66910_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Vintage Tan", "#92400E", 35), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Vintage Tan", "#92400E", 35), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Vintage Tan", "#92400E", 35), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Vintage Tan", "#92400E", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sandals",
            "VASTRA Tactical Webbing Utility Sandals",
            "men-sandals-4-vastra-tactical-webbing-utilit",
            "High-tenacity nylon webbing straps with quick-release velcro and rugged vibram tread.",
            "VASTRA Active",
            new BigDecimal("2999.00"),
            new BigDecimal("1899.00"),
            134,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://live.staticflickr.com/5459/7165566094_af5803b819_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Military Olive", "#3F4E28", 13), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Triple Black", "#000000", 13), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Military Olive", "#3F4E28", 13), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Triple Black", "#000000", 13), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Military Olive", "#3F4E28", 13), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Triple Black", "#000000", 13), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Military Olive", "#3F4E28", 14), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Triple Black", "#000000", 14), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Military Olive", "#3F4E28", 14), new FashionCatalogSeeder.VariantSeedItem("UK 11", "Triple Black", "#000000", 14))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sandals",
            "VASTRA Kolhapuri Handcrafted Leather Chappal",
            "men-sandals-5-vastra-kolhapuri-handcrafted-l",
            "Authentic braided leather toe-loop chappal with vegetable dyes and contrast stitching.",
            "VASTRA Heritage",
            new BigDecimal("2799.00"),
            new BigDecimal("1799.00"),
            65,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://live.staticflickr.com/3168/2671576715_4255f3bd10_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Tan Kolhapuri", "#B45309", 16), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Tan Kolhapuri", "#B45309", 16), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Tan Kolhapuri", "#B45309", 16), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Tan Kolhapuri", "#B45309", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sandals",
            "VASTRA Single Band Minimal Leather Mule",
            "men-sandals-6-vastra-single-band-minimal-lea",
            "Broad clean leather vamp slide with rounded square toe and low stacked heel.",
            "VASTRA Modern",
            new BigDecimal("3699.00"),
            new BigDecimal("2299.00"),
            77,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://live.staticflickr.com/71/187761904_d595e2c2e6.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Pitch Black", "#111827", 19), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Pitch Black", "#111827", 19), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Pitch Black", "#111827", 19), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Pitch Black", "#111827", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sandals",
            "VASTRA Suede Clog Mule with Buckle",
            "men-sandals-7-vastra-suede-clog-mule-with-bu",
            "Enclosed rounded toe suede mule with adjustable instep buckle and soft fleece interior.",
            "VASTRA Footwear",
            new BigDecimal("4499.00"),
            new BigDecimal("2899.00"),
            89,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/6062/6079891272_bacc4ab878_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Taupe Suede", "#D4C5B9", 22), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Taupe Suede", "#D4C5B9", 22), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Taupe Suede", "#D4C5B9", 22), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Taupe Suede", "#D4C5B9", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-sandals",
            "VASTRA Waterproof Poolside Foam Slides",
            "men-sandals-8-vastra-waterproof-poolside-foa",
            "One-piece molded EVA lightweight foam slides with ergonomic textured grip bed.",
            "VASTRA Active",
            new BigDecimal("1799.00"),
            new BigDecimal("999.00"),
            202,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://upload.wikimedia.org/wikipedia/commons/3/35/Leather_sandal_for_man_in_summer1.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("UK 7", "Bone White", "#F8FAFC", 25), new FashionCatalogSeeder.VariantSeedItem("UK 7", "Matte Slate", "#475569", 25), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Bone White", "#F8FAFC", 25), new FashionCatalogSeeder.VariantSeedItem("UK 8", "Matte Slate", "#475569", 25), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Bone White", "#F8FAFC", 25), new FashionCatalogSeeder.VariantSeedItem("UK 9", "Matte Slate", "#475569", 25), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Bone White", "#F8FAFC", 26), new FashionCatalogSeeder.VariantSeedItem("UK 10", "Matte Slate", "#475569", 26))
        ));

        // Category: men-watches
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-watches",
            "VASTRA Chronograph Sapphire Automatic Watch",
            "men-watches-1-vastra-chronograph-sapphire-au",
            "Swiss automatic movement, 42mm 316L stainless steel case, sapphire crystal, and alligator strap.",
            "VASTRA Timepieces",
            new BigDecimal("19999.00"),
            new BigDecimal("13999.00"),
            66,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1523275335684-37898b6baf30?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Silver / White Dial", "#F1F5F9", 33), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Rose Gold / Black Dial", "#0F172A", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-watches",
            "VASTRA Minimalist Bauhaus Thin Dress Watch",
            "men-watches-2-vastra-minimalist-bauhaus-thin",
            "Ultra-slim 7mm profile with clean typographic subdial and genuine Horween leather band.",
            "VASTRA Timepieces",
            new BigDecimal("12999.00"),
            new BigDecimal("8499.00"),
            72,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://images.unsplash.com/photo-1508057198894-247b23fe5ade?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1508057198894-247b23fe5ade?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Brushed Steel", "#E2E8F0", 36), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Gold / Tan Strap", "#CA8A04", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-watches",
            "VASTRA Diver 300M Automatic Steel Timepiece",
            "men-watches-3-vastra-diver-300m-automatic-st",
            "Ceramic unidirectional rotating bezel, luminous hands, screw-down crown, and oyster bracelet.",
            "VASTRA Timepieces",
            new BigDecimal("17999.00"),
            new BigDecimal("11999.00"),
            28,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://live.staticflickr.com/3831/11267185953_aaee7e51ae_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Sunray Blue", "#1D4ED8", 14), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Stealth Black", "#0A0A0A", 14))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-watches",
            "VASTRA Vintage Pilot Flieger Watch",
            "men-watches-4-vastra-vintage-pilot-flieger-w",
            "High-contrast matte black dial with oversized numerals, riveted brown leather aviator strap.",
            "VASTRA Timepieces",
            new BigDecimal("14999.00"),
            new BigDecimal("9999.00"),
            17,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://live.staticflickr.com/5578/15085749175_bf337a778f_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Matte Black Dial", "#18181B", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-watches",
            "VASTRA Skeleton Dial Mechanical Watch",
            "men-watches-5-vastra-skeleton-dial-mechanica",
            "Exposed tourbillon-inspired front balance wheel with exhibition sapphire caseback.",
            "VASTRA Timepieces",
            new BigDecimal("21999.00"),
            new BigDecimal("14999.00"),
            20,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://live.staticflickr.com/5545/11267296673_863b58f660_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Gunmetal Black", "#27272A", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-watches",
            "VASTRA Field Military Canvas Strap Watch",
            "men-watches-6-vastra-field-military-canvas-s",
            "Sandblasted titanium coated case with olive green heavy canvas strap and 24h markings.",
            "VASTRA Timepieces",
            new BigDecimal("9999.00"),
            new BigDecimal("6499.00"),
            23,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://live.staticflickr.com/5579/14899152877_7736ee4fb2_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Olive Canvas", "#4B5320", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-watches",
            "VASTRA Milanese Mesh Rose Gold Dress Watch",
            "men-watches-7-vastra-milanese-mesh-rose-gold",
            "Fine woven stainless steel mesh magnetic band with sunburst midnight blue dial.",
            "VASTRA Timepieces",
            new BigDecimal("13999.00"),
            new BigDecimal("8999.00"),
            26,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/8508/8504438923_e0199572e3_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Rose Gold Mesh", "#FB7185", 26))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-watches",
            "VASTRA Dual-Time GMT World Traveler Watch",
            "men-watches-8-vastra-dual-time-gmt-world-tra",
            "Independent 24-hour red GMT hand with bi-color 24-hour ceramic bezel for global flights.",
            "VASTRA Timepieces",
            new BigDecimal("18999.00"),
            new BigDecimal("12999.00"),
            29,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://live.staticflickr.com/3944/15594360832_76d08a1485_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Pepsi Red/Blue", "#DC2626", 29))
        ));

        // Category: men-belts
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-belts",
            "VASTRA Italian Full-Grain Bridle Leather Belt",
            "men-belts-1-vastra-italian-full-grain-brid",
            "Vegetable-tanned 35mm thick leather strap with hand-burnished edges and solid brass buckle.",
            "VASTRA Accessories",
            new BigDecimal("2999.00"),
            new BigDecimal("1899.00"),
            200,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1624222247344-550fb60583dc?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1624222247344-550fb60583dc?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("32", "Rich Cognac", "#92400E", 25), new FashionCatalogSeeder.VariantSeedItem("32", "Black Bridle", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("34", "Rich Cognac", "#92400E", 25), new FashionCatalogSeeder.VariantSeedItem("34", "Black Bridle", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("36", "Rich Cognac", "#92400E", 25), new FashionCatalogSeeder.VariantSeedItem("36", "Black Bridle", "#000000", 25), new FashionCatalogSeeder.VariantSeedItem("38", "Rich Cognac", "#92400E", 25), new FashionCatalogSeeder.VariantSeedItem("38", "Black Bridle", "#000000", 25))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-belts",
            "VASTRA Reversible Formal Leather Dress Belt",
            "men-belts-2-vastra-reversible-formal-leath",
            "Twist-lock silver buckle allowing seamless transition between formal Black and Dark Brown.",
            "VASTRA Accessories",
            new BigDecimal("2799.00"),
            new BigDecimal("1699.00"),
            112,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/5/55/Ben_White_2016-10-11_%28Unsplash_mO9vKbG5csg%29.jpg/960px-Ben_White_2016-10-11_%28Unsplash_mO9vKbG5csg%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("32", "Black / Brown Reversible", "#18181B", 28), new FashionCatalogSeeder.VariantSeedItem("34", "Black / Brown Reversible", "#18181B", 28), new FashionCatalogSeeder.VariantSeedItem("36", "Black / Brown Reversible", "#18181B", 28), new FashionCatalogSeeder.VariantSeedItem("38", "Black / Brown Reversible", "#18181B", 28))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-belts",
            "VASTRA Braided Elasticized Suede Belt",
            "men-belts-3-vastra-braided-elasticized-sue",
            "Woven stretch herringbone suede offering infinite adjustability without pre-punched holes.",
            "VASTRA Accessories",
            new BigDecimal("2499.00"),
            new BigDecimal("1499.00"),
            26,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/3/3b/Clothing_flatlay_%28Unsplash%29.jpg/960px-Clothing_flatlay_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Navy Woven", "#1E3A8A", 13), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Sand Tan", "#D4C5B9", 13))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-belts",
            "VASTRA Automatic Ratchet Click Buckle Belt",
            "men-belts-4-vastra-automatic-ratchet-click",
            "Micro-adjusting track system providing 32 precision fit increments with sleek slide buckle.",
            "VASTRA Accessories",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            16,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://live.staticflickr.com/65535/53067878051_6c586edff5_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Matte Gunmetal", "#374151", 16))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-belts",
            "VASTRA Textured Saffiano Leather Dress Belt",
            "men-belts-5-vastra-textured-saffiano-leath",
            "Scratch-resistant cross-grain Saffiano leather featuring polished nickel rectangular buckle.",
            "VASTRA Accessories",
            new BigDecimal("3199.00"),
            new BigDecimal("1899.00"),
            36,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://live.staticflickr.com/65535/49852168297_61cbdddc9f_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("32", "Onyx Black", "#0A0A0A", 12), new FashionCatalogSeeder.VariantSeedItem("34", "Onyx Black", "#0A0A0A", 12), new FashionCatalogSeeder.VariantSeedItem("36", "Onyx Black", "#0A0A0A", 12))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-belts",
            "VASTRA Heavy Tactical D-Ring Canvas Web Belt",
            "men-belts-6-vastra-heavy-tactical-d-ring-c",
            "Military-grade nylon webbing with alloy Cobra quick-release buckle mechanism.",
            "VASTRA Street",
            new BigDecimal("1999.00"),
            new BigDecimal("1199.00"),
            44,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://live.staticflickr.com/143/428349468_321a88eed5_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Tactical Black", "#111827", 22), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Army Khaki", "#C2B280", 22))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-belts",
            "VASTRA Vintage Western Embossed Leather Belt",
            "men-belts-7-vastra-vintage-western-embosse",
            "Floral hand-tooled embossing with antiqued silver engraved western buckle and tip set.",
            "VASTRA Heritage",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            54,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/8316/7898493724_4c1f471261.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("32", "Aged Whiskey", "#78350F", 18), new FashionCatalogSeeder.VariantSeedItem("34", "Aged Whiskey", "#78350F", 18), new FashionCatalogSeeder.VariantSeedItem("36", "Aged Whiskey", "#78350F", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-belts",
            "VASTRA Slim Suede Casual Chino Belt",
            "men-belts-8-vastra-slim-suede-casual-chino",
            "25mm narrow profile in velvety calfskin suede designed for tailored summer trousers.",
            "VASTRA Modern",
            new BigDecimal("2699.00"),
            new BigDecimal("1599.00"),
            63,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://live.staticflickr.com/4110/5039328625_d3de33b78e_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("32", "Taupe Suede", "#A8A29E", 21), new FashionCatalogSeeder.VariantSeedItem("34", "Taupe Suede", "#A8A29E", 21), new FashionCatalogSeeder.VariantSeedItem("36", "Taupe Suede", "#A8A29E", 21))
        ));

        // Category: men-wallets
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-wallets",
            "VASTRA Slim Full-Grain Leather Bifold Wallet",
            "men-wallets-1-vastra-slim-full-grain-leather",
            "Ultra-thin silhouette holding 8 cards, currency bill compartment, and RFID blocking lining.",
            "VASTRA Accessories",
            new BigDecimal("2499.00"),
            new BigDecimal("1499.00"),
            62,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://images.unsplash.com/photo-1627123424574-724758594e93?q=80&w=800&auto=format&fit=crop", "https://images.unsplash.com/photo-1627123424574-724758594e93?q=80&w=800&auto=format&fit=crop&crop=focalpoint&fp-z=1.38&fp-y=0.35"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Espresso Brown", "#451A03", 31), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Carbon Black", "#0F172A", 31))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-wallets",
            "VASTRA Aluminum Cardholder with Pop-Up Mechanism",
            "men-wallets-2-vastra-aluminum-cardholder-wit",
            "Aerospace aluminum casing with single-trigger cascading card ejection and leather wrap.",
            "VASTRA Accessories",
            new BigDecimal("2999.00"),
            new BigDecimal("1899.00"),
            68,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9b/Scout_supply_%28Unsplash%29.jpg/960px-Scout_supply_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Matte Black Aluminum", "#111827", 34), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Titanium Grey", "#6B7280", 34))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-wallets",
            "VASTRA Front Pocket Minimalist Leather Card Case",
            "men-wallets-3-vastra-front-pocket-minimalist",
            "Dual-sided card slots with central cash slip pocket and hand-painted raw edge finish.",
            "VASTRA Accessories",
            new BigDecimal("1799.00"),
            new BigDecimal("1099.00"),
            24,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://live.staticflickr.com/4117/4901751971_816b3eb23f_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Tan Saddle", "#92400E", 12), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Navy", "#1E3A8A", 12))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-wallets",
            "VASTRA Zip-Around Coin and Card Wallet",
            "men-wallets-4-vastra-zip-around-coin-and-car",
            "Full perimeter metal YKK zipper with accordion card slots, coin pouch, and key loop.",
            "VASTRA Accessories",
            new BigDecimal("2799.00"),
            new BigDecimal("1699.00"),
            15,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://live.staticflickr.com/3727/9209664558_cb5bfa912d_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Black Saffiano", "#18181B", 15))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-wallets",
            "VASTRA Executive Long Breast Pocket Wallet",
            "men-wallets-5-vastra-executive-long-breast-p",
            "Tall coat wallet holding 16 cards, flat banknotes, and checkbook without folding.",
            "VASTRA Atelier",
            new BigDecimal("3499.00"),
            new BigDecimal("2199.00"),
            18,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://live.staticflickr.com/3745/8784244485_94bf3d1e78_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Deep Cordovan", "#4A0E17", 18))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-wallets",
            "VASTRA Magnetic Money Clip Leather Folio",
            "men-wallets-6-vastra-magnetic-money-clip-lea",
            "Heavy-duty neodymium magnetic cash clip paired with exterior quick-swipe card slots.",
            "VASTRA Accessories",
            new BigDecimal("2199.00"),
            new BigDecimal("1299.00"),
            21,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://live.staticflickr.com/7379/9206882873_487eb96491_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Distressed Whiskey", "#78350F", 21))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-wallets",
            "VASTRA Passport Travel Wallet & Boarding Folio",
            "men-wallets-7-vastra-passport-travel-wallet-",
            "Dedicated passport sleeve, SIM card slot, pen loop, and boarding pass slip for jetsetters.",
            "VASTRA Accessories",
            new BigDecimal("3299.00"),
            new BigDecimal("1999.00"),
            24,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://live.staticflickr.com/65535/40692032623_517275d750_b.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "British Tan", "#B45309", 24))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-wallets",
            "VASTRA Carbon Fiber Texture Modern Wallet",
            "men-wallets-8-vastra-carbon-fiber-texture-mo",
            "Genuine woven carbon fiber composite with elastic cash strap and RFID security mesh.",
            "VASTRA Modern",
            new BigDecimal("2699.00"),
            new BigDecimal("1599.00"),
            27,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://live.staticflickr.com/1557/26555059305_34e3bea49c.jpg"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Carbon Weave", "#27272A", 27))
        ));

        // Category: men-bags-accessories
        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-bags-accessories",
            "VASTRA Full-Grain Leather Weekend Duffle Bag",
            "men-bags-accessories-1-vastra-full-grain-leather-week",
            "Spacious 45L carry-on luggage with reinforced handles, shoe tunnel, and brass hardware.",
            "VASTRA Accessories",
            new BigDecimal("11999.00"),
            new BigDecimal("7999.00"),
            60,
            Gender.MEN,
            4.3,
            45,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c4/The_Photographers_Backpack_%28Unsplash%29.jpg/960px-The_Photographers_Backpack_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Antique Cognac", "#92400E", 30), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Obsidian Black", "#0A0A0A", 30))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-bags-accessories",
            "VASTRA Structured Leather Laptop Messenger Bag",
            "men-bags-accessories-2-vastra-structured-leather-lapt",
            "Fits up to 16-inch laptops with padded fleece compartment, trolley sleeve, and strap.",
            "VASTRA Accessories",
            new BigDecimal("8999.00"),
            new BigDecimal("5799.00"),
            66,
            Gender.MEN,
            4.4,
            82,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/e/ed/Trendy_Backpack_%28Unsplash%29.jpg/960px-Trendy_Backpack_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Dark Chestnut", "#5A3825", 33), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Jet Black", "#111827", 33))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-bags-accessories",
            "VASTRA Minimalist Matte Waterproof Backpack",
            "men-bags-accessories-3-vastra-minimalist-matte-waterp",
            "Clean welded polyurethane water-resistant shell with magnetic roll-top closure.",
            "VASTRA Modern",
            new BigDecimal("5999.00"),
            new BigDecimal("3799.00"),
            72,
            Gender.MEN,
            4.5,
            119,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/1/12/Unsplash_Backpack_%28Unsplash%29.jpg/960px-Unsplash_Backpack_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Matte Black", "#18181B", 36), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Mineral Grey", "#64748B", 36))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-bags-accessories",
            "VASTRA Polarised Acetate Square Sunglasses",
            "men-bags-accessories-4-vastra-polarised-acetate-squar",
            "Hand-polished Italian Mazzucchelli acetate frames with UV400 polarised mineral glass lenses.",
            "VASTRA Accessories",
            new BigDecimal("4499.00"),
            new BigDecimal("2899.00"),
            28,
            Gender.MEN,
            4.5,
            156,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8d/Herschel_backpack_by_rocks_%28Unsplash%29.jpg/960px-Herschel_backpack_by_rocks_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Havana Tortoise", "#78350F", 14), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Glossy Black", "#000000", 14))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-bags-accessories",
            "VASTRA Pure Mongolian Cashmere Scarf",
            "men-bags-accessories-5-vastra-pure-mongolian-cashmere",
            "Ultra-soft woven pure cashmere with traditional twisted fringe hem for winter warmth.",
            "VASTRA Atelier",
            new BigDecimal("5499.00"),
            new BigDecimal("3499.00"),
            34,
            Gender.MEN,
            4.6,
            193,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/8/86/Leather_duffel_bag_on_the_ground.jpg/960px-Leather_duffel_bag_on_the_ground.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Charcoal Melange", "#374151", 17), new FashionCatalogSeeder.VariantSeedItem("Free Size", "Camel Cashmere", "#B45309", 17))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-bags-accessories",
            "VASTRA Crossbody Sling Tactical Bag",
            "men-bags-accessories-6-vastra-crossbody-sling-tactica",
            "Fidlock magnetic buckle strap, waterproof coated zips, and multiple quick-stash pockets.",
            "VASTRA Street",
            new BigDecimal("3799.00"),
            new BigDecimal("2399.00"),
            20,
            Gender.MEN,
            4.7,
            230,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8f/Asian_man_and_duffel_%28Unsplash%29.jpg/960px-Asian_man_and_duffel_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Stealth Black", "#0F172A", 20))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-bags-accessories",
            "VASTRA Hand-Engraved Sterling Silver Cufflinks",
            "men-bags-accessories-7-vastra-hand-engraved-sterling-",
            "Solid 925 sterling silver with mother-of-pearl inlay for tuxedo french cuff elegance.",
            "VASTRA Atelier",
            new BigDecimal("3999.00"),
            new BigDecimal("2599.00"),
            23,
            Gender.MEN,
            4.8,
            267,
            true,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c3/Lander_bag_%28Unsplash%29.jpg/960px-Lander_bag_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Polished Silver", "#E2E8F0", 23))
        ));

        list.add(new FashionCatalogSeeder.ProductSeedItem(
            "men-bags-accessories",
            "VASTRA Vintage Leather Dopp Kit Toiletry Bag",
            "men-bags-accessories-8-vastra-vintage-leather-dopp-ki",
            "Water-resistant nylon lined interior with wide wire-frame doctor bag style opening.",
            "VASTRA Accessories",
            new BigDecimal("2999.00"),
            new BigDecimal("1899.00"),
            26,
            Gender.MEN,
            4.9,
            304,
            false,
            List.of("https://thumb.wikimedia.org/wikipedia/commons/thumb/1/11/Traveling_flatlay_%28Unsplash%29.jpg/960px-Traveling_flatlay_%28Unsplash%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail"),
            List.of(new FashionCatalogSeeder.VariantSeedItem("Free Size", "Vintage Brown", "#713F12", 26))
        ));

        return list;
    }
}