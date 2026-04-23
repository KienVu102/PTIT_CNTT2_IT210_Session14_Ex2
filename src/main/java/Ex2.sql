CREATE DATABASE IF NOT EXISTS session14_ex2_db;
USE session14_ex2_db;

CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    stock INT
);

CREATE TABLE orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    status VARCHAR(50),
    product_id BIGINT,
    quantity INT
);

INSERT INTO products (id, name, stock) VALUES (1, 'Bàn phím cơ', 10);

INSERT INTO orders (id, status, product_id, quantity) VALUES (1, 'PROCESSING', 1, 2);

INSERT INTO orders (id, status, product_id, quantity) VALUES (2, 'PROCESSING', 999, 1);