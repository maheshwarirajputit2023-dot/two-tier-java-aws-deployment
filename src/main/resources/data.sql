-- Sample Seed Data for Two-Tier Web Application
INSERT INTO products (sku, name, description, category, price, stock_quantity, created_at, updated_at)
VALUES 
('TECH-001', 'Cloud Developer Laptop', 'High-performance laptop for enterprise software development', 'Electronics', 1299.99, 25, NOW(), NOW()),
('TECH-002', 'Wireless Mechanical Keyboard', 'Bluetooth & USB-C mechanical keyboard with tactile switches', 'Accessories', 89.50, 60, NOW(), NOW()),
('TECH-003', 'Ultra-Wide 4K Monitor', '34-inch curved developer monitor with HDR support', 'Electronics', 499.00, 15, NOW(), NOW()),
('TECH-004', 'Ergonomic Desk Chair', 'Breathable mesh chair with adjustable lumbar support', 'Furniture', 249.99, 10, NOW(), NOW());
