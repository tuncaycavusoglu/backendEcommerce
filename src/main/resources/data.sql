-- =========================================
-- ShoeVault E-Commerce Seed Data
-- =========================================

-- Kategoriler
INSERT INTO categories (id, name, slug) VALUES (1, 'Erkek', 'erkek') ON CONFLICT (id) DO NOTHING;
INSERT INTO categories (id, name, slug) VALUES (2, 'Kadın', 'kadin') ON CONFLICT (id) DO NOTHING;
INSERT INTO categories (id, name, slug) VALUES (3, 'Erkek Çocuk', 'erkek-cocuk') ON CONFLICT (id) DO NOTHING;
INSERT INTO categories (id, name, slug) VALUES (4, 'Kız Çocuk', 'kiz-cocuk') ON CONFLICT (id) DO NOTHING;
INSERT INTO categories (id, name, slug) VALUES (5, 'Spor', 'spor') ON CONFLICT (id) DO NOTHING;
INSERT INTO categories (id, name, slug) VALUES (6, 'Klasik', 'klasik') ON CONFLICT (id) DO NOTHING;
INSERT INTO categories (id, name, slug) VALUES (7, 'Koşu', 'kosu') ON CONFLICT (id) DO NOTHING;
INSERT INTO categories (id, name, slug) VALUES (8, 'Günlük', 'gunluk') ON CONFLICT (id) DO NOTHING;

-- Ürünler
INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(1, 'AeroFlex Pro', 'NİKE', 1, 2499, 'Nefes alabilen özel dokusu ve ultra hafif tabanı ile AeroFlex Pro, antrenmanlarda maksimum performans sunar. Dinamik destek sistemi ayağı sararken yastıklama yorgunluğu en aza indirir.', '/images/shoe_red_sport.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(2, 'StormForce X', 'ADİDAS', 1, 2899, 'Suya dayanıklı kaplaması ve geliştirilmiş tutuş sağlayan alt yüzeyi ile zorlu zeminler için tasarlandı. Şehir yaşamından araziye her an yanınızda.', '/images/shoe_gray_sport.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(3, 'Eleganza Oxford', 'HOTİÇ', 1, 3299, 'Özel yapım hakiki deri kaplaması, premium işçiliği ile ofiste ve özel davetlerde vazgeçilmez şıklık sunar.', '/images/shoe_black_classic.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(4, 'Royal Brogue', 'ALDO', 1, 3799, 'Geleneksel brogue desenleri ve el yapımı boyamasıyla dikkat çeken Royal, aristokrat bir görünüm ve tartışılmaz bir kalite vaat ediyor.', '/images/shoe_burgundy_classic.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(5, 'Scarlett Stiletto', 'ALDO', 2, 2899, 'Zarif kıvrımları ve parlak yüzeyi ile özel günlerde göz kamaştırın. İncecik topuğu zarafetinizi tamamlar.', '/images/shoe_red_women_heel.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(6, 'Luna Comfort', 'SKECHERS', 2, 1599, 'Memory foam iç tabanı sayesinde bulutların üzerinde yürüyormuş hissi veren Luna, uzun yürüyüşler için birebir.', '/images/shoe_white_casual.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(7, 'Noir Ankle Boot', 'HOTİÇ', 2, 3499, 'Asi ve şık... Hakiki deri yarım botlar, serin havalarda en iyi dostunuz.', '/images/shoe_black_women_boot.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(8, 'TurboKid Runner', 'NİKE', 3, 999, 'Çocukların dinmek bilmeyen enerjisi için özel tasarlandı.', '/images/shoe_blue_running.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(9, 'JuniorFlex Active', 'ADİDAS', 3, 1199, 'Esnek yapısı minik ayakların doğal gelişimini destekler.', '/images/shoe_green_sport.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(10, 'PrincessStep Sparkle', 'SKECHERS', 4, 1099, 'Her adımda yanan ışıkları ve parlak yapısıyla her gün parti havasında geçsin!', '/images/shoe_pink_casual.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(11, 'DaisyRun Light', 'NİKE', 4, 1299, 'Aşırı hafif yapısı ve pembe tonlarıyla okulda veya sporda harika uyum sağlar.', '/images/shoe_yellow_running.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(12, 'Urban Explorer', 'VANS', 8, 1499, 'Kaymaz Waffle tabanı ve ikonik yan stripe detayı ile sokak kültürünün vazgeçilmezi.', '/images/shoe_navy_casual.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(13, 'SpeedDemon 5.0', 'PUMA', 7, 2299, 'Ultra hafif örgü sayası ve ProFoam yastıklama sistemi.', '/images/shoe_orange_running.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(14, 'Heritage Leather', 'HOTİÇ', 6, 3599, 'Safiyet ve asalet. Minimalist tasarım anlayışı ve el boyaması patina efekti.', '/images/shoe_brown_classic.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(15, 'CloudWalker Max', 'SKECHERS', 8, 1799, 'Ekstra kalın tabanı stiline iddia katarken, nefes alabilen sayası gün boyu ferahlık sağlar.', '/images/shoe_white_casual.png')
ON CONFLICT (id) DO NOTHING;

INSERT INTO products (id, name, brand, category_id, base_price, description, image_url) VALUES
(16, 'City Glide', 'PUMA', 5, 1899, 'Retro tasarımı modern çizgilerle harmanlayan City Glide, hafif antrenmanlarda ideal yol arkadaşınız.', '/images/shoe_gray_sport.png')
ON CONFLICT (id) DO NOTHING;

-- Varyantlar (Numara & Stok)
-- AeroFlex Pro
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (1, 1, 40, 5) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (2, 1, 41, 8) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (3, 1, 42, 12) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (4, 1, 43, 3) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (5, 1, 44, 0) ON CONFLICT (id) DO NOTHING;

-- StormForce X
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (6, 2, 41, 2) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (7, 2, 42, 5) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (8, 2, 43, 0) ON CONFLICT (id) DO NOTHING;

-- Eleganza Oxford
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (9, 3, 41, 12) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (10, 3, 42, 0) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (11, 3, 43, 3) ON CONFLICT (id) DO NOTHING;

-- Royal Brogue
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (12, 4, 41, 4) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (13, 4, 42, 6) ON CONFLICT (id) DO NOTHING;

-- Scarlett Stiletto
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (14, 5, 36, 2) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (15, 5, 37, 5) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (16, 5, 38, 3) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (17, 5, 39, 1) ON CONFLICT (id) DO NOTHING;

-- Luna Comfort
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (18, 6, 37, 10) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (19, 6, 38, 15) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (20, 6, 39, 4) ON CONFLICT (id) DO NOTHING;

-- Noir Ankle Boot
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (21, 7, 37, 0) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (22, 7, 38, 8) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (23, 7, 39, 5) ON CONFLICT (id) DO NOTHING;

-- TurboKid Runner
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (24, 8, 28, 4) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (25, 8, 29, 7) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (26, 8, 30, 0) ON CONFLICT (id) DO NOTHING;

-- JuniorFlex Active
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (27, 9, 30, 5) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (28, 9, 31, 2) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (29, 9, 32, 3) ON CONFLICT (id) DO NOTHING;

-- PrincessStep Sparkle
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (30, 10, 26, 8) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (31, 10, 27, 4) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (32, 10, 28, 0) ON CONFLICT (id) DO NOTHING;

-- DaisyRun Light
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (33, 11, 28, 6) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (34, 11, 29, 5) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (35, 11, 30, 3) ON CONFLICT (id) DO NOTHING;

-- Urban Explorer
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (36, 12, 39, 10) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (37, 12, 40, 20) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (38, 12, 41, 15) ON CONFLICT (id) DO NOTHING;

-- SpeedDemon 5.0
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (39, 13, 41, 3) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (40, 13, 42, 8) ON CONFLICT (id) DO NOTHING;

-- Heritage Leather
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (41, 14, 41, 2) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (42, 14, 43, 4) ON CONFLICT (id) DO NOTHING;

-- CloudWalker Max
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (43, 15, 40, 9) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (44, 15, 41, 10) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (45, 15, 42, 11) ON CONFLICT (id) DO NOTHING;

-- City Glide
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (46, 16, 41, 6) ON CONFLICT (id) DO NOTHING;
INSERT INTO variants (id, product_id, size, stock_quantity) VALUES (47, 16, 42, 4) ON CONFLICT (id) DO NOTHING;

-- Sequence'ları güncelle
SELECT setval('categories_id_seq', (SELECT MAX(id) FROM categories));
SELECT setval('products_id_seq', (SELECT MAX(id) FROM products));
SELECT setval('variants_id_seq', (SELECT MAX(id) FROM variants));
