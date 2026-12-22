DROP DATABASE IF EXISTS sales_db;
CREATE DATABASE sales_db;
USE sales_db;

CREATE TABLE customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(80) NOT NULL,
    city VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(80) NOT NULL,
    category VARCHAR(40) NOT NULL,
    price DECIMAL(10,2) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    order_date DATE NOT NULL,
    discount DECIMAL(10,2) NULL,
    FOREIGN KEY (customer_id) REFERENCES customers (customer_id)
) ENGINE=InnoDB;

CREATE TABLE order_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders (order_id),
    FOREIGN KEY (product_id) REFERENCES products (product_id)
) ENGINE=InnoDB;

CREATE TABLE payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders (order_id)
) ENGINE=InnoDB;

INSERT INTO customers (customer_id, customer_name, city, email) VALUES
    (1, 'Ravi Kumar', 'Trichy', 'ravi.kumar@mail.com'),
    (2, 'Anitha Devi', 'Chennai', 'anitha.devi@mail.com'),
    (3, 'Mohammed Irfan', 'Madurai', 'mohammed.irfan@mail.com'),
    (4, 'Kavitha Selvam', 'Coimbatore', 'kavitha.selvam@mail.com'),
    (5, 'Senthil Murugan', 'Trichy', 'senthil.murugan@mail.com'),
    (6, 'Divya Bharathi', 'Chennai', 'divya.bharathi@mail.com'),
    (7, 'Arjun Prakash', 'Coimbatore', 'arjun.prakash@mail.com'),
    (8, 'Fathima Begum', 'Madurai', 'fathima.begum@mail.com'),
    (9, 'Vignesh Raj', 'Trichy', 'vignesh.raj@mail.com'),
    (10, 'Meenakshi Sundaram', 'Chennai', 'meenakshi.sundaram@mail.com'),
    (11, 'Sangeetha Mohan', 'Salem', 'sangeetha.mohan@mail.com'),
    (12, 'Karthik Raja', 'Salem', 'karthik.raja@mail.com');

INSERT INTO products (product_id, product_name, category, price) VALUES
    (1, 'Basmati Rice 5kg', 'Grocery', 420.00),
    (2, 'Sunflower Oil 1L', 'Grocery', 150.00),
    (3, 'Toor Dal 1kg', 'Grocery', 160.00),
    (4, 'Bluetooth Earphones', 'Electronics', 1299.00),
    (5, 'Power Bank 10000mAh', 'Electronics', 999.00),
    (6, 'LED Desk Lamp', 'Electronics', 650.00),
    (7, 'Cotton T-Shirt', 'Clothing', 499.00),
    (8, 'Denim Jeans', 'Clothing', 1599.00),
    (9, 'Steel Water Bottle', 'Home', 350.00),
    (10, 'Non-stick Pan', 'Home', 899.00);

INSERT INTO orders (order_id, customer_id, order_date, discount) VALUES
    (1, 1, '2026-09-12', NULL),
    (2, 2, '2026-09-20', NULL),
    (3, 1, '2026-10-03', 50.00),
    (4, 3, '2026-10-05', NULL),
    (5, 5, '2026-10-08', NULL),
    (6, 6, '2026-10-11', 100.00),
    (7, 2, '2026-10-14', NULL),
    (8, 1, '2026-10-19', NULL),
    (9, 4, '2026-10-22', NULL),
    (10, 5, '2026-10-27', 75.00),
    (11, 7, '2026-11-02', NULL),
    (12, 3, '2026-11-06', NULL),
    (13, 1, '2026-11-09', 150.00),
    (14, 8, '2026-11-13', NULL),
    (15, 2, '2026-11-17', NULL),
    (16, 6, '2026-11-21', NULL),
    (17, 5, '2026-11-24', NULL),
    (18, 10, '2026-11-28', 200.00),
    (19, 1, '2026-12-02', NULL),
    (20, 3, '2026-12-05', NULL),
    (21, 2, '2026-12-09', 100.00),
    (22, 4, '2026-12-11', NULL),
    (23, 5, '2026-12-12', NULL),
    (24, 9, '2026-12-14', NULL),
    (25, 6, '2026-12-16', NULL),
    (26, 7, '2026-12-18', NULL),
    (27, 8, '2026-12-19', NULL),
    (28, 10, '2026-12-20', NULL);

INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES
    (1, 1, 2, 420.00),
    (1, 3, 1, 160.00),
    (2, 7, 1, 499.00),
    (2, 9, 2, 350.00),
    (3, 4, 1, 1299.00),
    (3, 3, 3, 160.00),
    (4, 2, 2, 150.00),
    (4, 3, 2, 160.00),
    (4, 1, 1, 420.00),
    (5, 8, 1, 1599.00),
    (6, 5, 1, 999.00),
    (6, 6, 1, 650.00),
    (7, 7, 2, 499.00),
    (7, 1, 1, 420.00),
    (8, 4, 1, 1299.00),
    (9, 10, 1, 899.00),
    (9, 9, 1, 350.00),
    (10, 8, 1, 1599.00),
    (10, 7, 1, 499.00),
    (11, 5, 1, 999.00),
    (12, 6, 2, 650.00),
    (12, 2, 1, 150.00),
    (13, 4, 2, 1299.00),
    (13, 1, 1, 420.00),
    (14, 10, 1, 899.00),
    (14, 1, 2, 420.00),
    (15, 7, 3, 499.00),
    (16, 8, 1, 1599.00),
    (16, 3, 1, 160.00),
    (17, 5, 2, 999.00),
    (17, 9, 1, 350.00),
    (18, 4, 1, 1299.00),
    (18, 10, 1, 899.00),
    (18, 6, 1, 650.00),
    (19, 2, 2, 150.00),
    (19, 3, 3, 160.00),
    (20, 7, 1, 499.00),
    (20, 9, 3, 350.00),
    (21, 8, 2, 1599.00),
    (22, 1, 2, 420.00),
    (22, 10, 1, 899.00),
    (23, 5, 1, 999.00),
    (23, 4, 1, 1299.00),
    (24, 6, 1, 650.00),
    (25, 9, 2, 350.00),
    (25, 2, 1, 150.00),
    (26, 3, 5, 160.00),
    (26, 1, 1, 420.00),
    (27, 7, 2, 499.00),
    (28, 8, 1, 1599.00),
    (28, 5, 1, 999.00),
    (28, 1, 1, 420.00);

INSERT INTO payments (order_id, amount, payment_date) VALUES
    (1, 1000.00, '2026-09-13'),
    (2, 1199.00, '2026-09-21'),
    (3, 1729.00, '2026-10-04'),
    (4, 1040.00, '2026-10-06'),
    (5, 1599.00, '2026-10-09'),
    (6, 1549.00, '2026-10-12'),
    (7, 1418.00, '2026-10-15'),
    (8, 1299.00, '2026-10-20'),
    (9, 1249.00, '2026-10-23'),
    (10, 2023.00, '2026-10-28'),
    (11, 999.00, '2026-11-03'),
    (12, 1450.00, '2026-11-07'),
    (13, 2868.00, '2026-11-10'),
    (14, 1739.00, '2026-11-14'),
    (15, 1497.00, '2026-11-18'),
    (16, 1759.00, '2026-11-22'),
    (17, 2348.00, '2026-11-25'),
    (18, 2648.00, '2026-11-29'),
    (19, 780.00, '2026-12-03'),
    (20, 1549.00, '2026-12-06'),
    (21, 3098.00, '2026-12-10'),
    (22, 1739.00, '2026-12-12'),
    (23, 2298.00, '2026-12-13'),
    (25, 850.00, '2026-12-17');
