-- versioned migrations
ALTER TABLE categories MODIFY name VARCHAR(50) UNIQUE;
-- Chuyển trường price thành decimal
ALTER TABLE products MODIFY price DECIMAL(10,2);