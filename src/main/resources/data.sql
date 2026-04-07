INSERT INTO category (id, name, description) VALUES
                                                 (1, 'Produce', 'Fresh organic fruits and vegetables'),
                                                 (2, 'Dairy & Eggs', 'Organic dairy products and pasture-raised eggs'),
                                                 (3, 'Bulk & Grains', 'Bulk bins: grains, nuts, seeds, dried fruit'),
                                                 (4, 'Beverages', 'Organic juices, kombucha, and specialty drinks'),
                                                 (5, 'Supplements', 'Vitamins, herbs, and wellness products');


INSERT INTO product (id, name, sku, category_id, quantity, unit, price, organic, active) VALUES
                                                                                             (1,  'Honeycrisp Apples',     'PRD-001', 1, 120, 'lb',    2.99,  true, true),
                                                                                             (2,  'Rainbow Chard',         'PRD-002', 1,   8, 'bunch', 3.49,  true, true),
                                                                                             (3,  'Hass Avocados',         'PRD-003', 1,  45, 'each',  1.79,  true, true),
                                                                                             (4,  'Whole Milk (Organic)',  'PRD-004', 2,  30, 'gal',   7.99,  true, true),
                                                                                             (5,  'Pasture-Raised Eggs',   'PRD-005', 2,   5, 'dozen', 6.49,  true, true),
                                                                                             (6,  'Greek Yogurt (Plain)',  'PRD-006', 2,  22, 'each',  4.29,  true, true),
                                                                                             (7,  'Rolled Oats',           'PRD-007', 3,  60, 'lb',    1.49, false, true),
                                                                                             (8,  'Almonds (Raw)',         'PRD-008', 3,   3, 'lb',    9.99, false, true),
                                                                                             (9,  'Jasmine Rice',          'PRD-009', 3,  75, 'lb',    1.99, false, true),
                                                                                             (10, 'GT''s Kombucha',        'PRD-010', 4,  18, 'each',  4.79,  true, true),
                                                                                             (11, 'Cold-Pressed OJ',       'PRD-011', 4,   9, 'each',  6.99,  true, true),
                                                                                             (12, 'Sparkling Water',       'PRD-012', 4,  40, 'case', 14.99, false, true),
                                                                                             (13, 'Magnesium Glycinate',   'PRD-013', 5,  15, 'each', 24.99, false, true),
                                                                                             (14, 'Vitamin D3',            'PRD-014', 5,   2, 'each', 12.99, false, true),
                                                                                             (15, 'Ashwagandha Extract',   'PRD-015', 5,  11, 'each', 19.99, false, false);