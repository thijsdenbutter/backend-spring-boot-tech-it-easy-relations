-- ============================================
--   Table: televisions
-- ============================================
INSERT INTO televisions (
    id, type, brand, name, price, available_size, refresh_rate,
    screen_type, screen_quality, smart_tv, wifi, voice_control,
    hdr, bluetooth, ambi_light, original_stock, sold
) VALUES
      (1, 'LED', 'Samsung', 'Crystal UHD 55AU7175', 699.99, 55, 60, 'Flat', '4K', true, true, false, true, true, false, 25, 5),
      (2, 'OLED', 'LG', 'OLED evo C3 65 inch', 2199.00, 65, 120, 'Curved', '4K Ultra HD', true, true, true, true, true, true, 10, 2),
      (3, 'LCD', 'Philips', 'HD Ready 32PFS5505', 249.95, 32, 50, 'Flat', 'HD Ready', false, false, false, false, false, false, 50, 10),
      (4, 'QLED', 'Sony', 'Bravia XR 85X95K', 3299.99, 85, 144, 'Flat', '8K', true, true, true, true, true, true, 8, 1),
      (5, 'LED', 'Toshiba', '32L2163DG', 199.00, 32, 50, 'Flat', 'Full HD', true, true, false, false, true, false, 30, 4);

-- ============================================
--   Table: remote_controllers
-- ============================================
INSERT INTO remote_controllers (id, compatible_with, battery_type, name, brand, price, original_stock)
VALUES
    (1, 'Samsung', 'AAA', 'Smart Remote 3000', 'Logitech', 29.99, 150),
    (2, 'LG', 'AA', 'Magic Control', 'LG', 24.95, 75),
    (3, 'Philips', 'AAA', 'Universal Remote XL', 'Philips', 34.50, 120);

-- ============================================
--   Table: ci_modules
-- ============================================
INSERT INTO ci_modules (id, name, type, price)
VALUES
    (1, 'HDMI Interface Module', 'HDMI 2.1', 49.95),
    (2, 'Wi-Fi Adapter Module', 'Wi-Fi 6', 39.99),
    (3, 'Bluetooth Audio CI Module', 'BT 5.2', 44.90);

-- ============================================
--   Table: wall_brackets
-- ============================================
INSERT INTO wall_brackets (id, size, adjustable, name, price)
VALUES
    (1, 'Small', false, 'FixedMount 200', 34.95),
    (2, 'Medium', true, 'FlexMount 400', 59.99),
    (3, 'Large', true, 'HeavyDuty 800', 79.50);
-- ============================================
--   Table: users
-- ============================================
INSERT INTO users (username, password, enabled, apikey, email)
VALUES ('henk', '$2a$12$G40aBjz8nDmqLd4Ce6acRuJG3CG53Wd8jPgE6nC6NpK4PO77krAW6', true, '7847493', 'test@testy.tst');

-- ============================================
--   Table: authorities
-- ============================================
INSERT INTO authorities (username, authority) VALUES ('henk', 'ROLE_ADMIN');