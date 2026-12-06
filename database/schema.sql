CREATE DATABASE IF NOT EXISTS feastflow CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE feastflow;
CREATE TABLE users (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(100) NOT NULL, email VARCHAR(150) NOT NULL UNIQUE,
 phone VARCHAR(25), password_hash VARCHAR(100) NOT NULL, role ENUM('CUSTOMER','ADMIN') NOT NULL DEFAULT 'CUSTOMER',
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE categories (id BIGINT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(80) NOT NULL UNIQUE);
CREATE TABLE menu_items (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, category_id BIGINT, name VARCHAR(120) NOT NULL,
 description VARCHAR(500), price DECIMAL(10,2) NOT NULL, image_path VARCHAR(255),
 is_available BOOLEAN NOT NULL DEFAULT TRUE, is_veg BOOLEAN NOT NULL DEFAULT TRUE,
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY(category_id) REFERENCES categories(id) ON DELETE SET NULL
);
CREATE TABLE orders (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, user_id BIGINT NOT NULL, total DECIMAL(10,2) NOT NULL,
 delivery_address VARCHAR(500) NOT NULL, phone VARCHAR(25) NOT NULL,
 payment_method VARCHAR(30) NOT NULL DEFAULT 'COD',
 status ENUM('PLACED','CONFIRMED','PREPARING','OUT_FOR_DELIVERY','DELIVERED','CANCELLED') DEFAULT 'PLACED',
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY(user_id) REFERENCES users(id)
);
CREATE TABLE order_items (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, order_id BIGINT NOT NULL, menu_item_id BIGINT,
 item_name VARCHAR(120) NOT NULL, quantity INT NOT NULL, unit_price DECIMAL(10,2) NOT NULL,
 FOREIGN KEY(order_id) REFERENCES orders(id) ON DELETE CASCADE,
 FOREIGN KEY(menu_item_id) REFERENCES menu_items(id) ON DELETE SET NULL
);
INSERT INTO categories(name) VALUES ('Burgers'),('Pizza'),('Bowls'),('Desserts'),('Drinks');
INSERT INTO menu_items(category_id,name,description,price,image_path,is_veg) VALUES
(1,'Smoky House Burger','Grilled patty, cheddar, caramelised onion and house sauce.',249,'https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=900',0),
(1,'Garden Crunch Burger','Crispy vegetable patty, lettuce and herbed mayo.',199,'https://images.unsplash.com/photo-1520072959219-c595dc870360?w=900',1),
(2,'Truffle Mushroom Pizza','Roasted mushrooms, mozzarella and truffle cream.',389,'https://images.unsplash.com/photo-1579751626657-72bc17010498?w=900',1),
(2,'Classic Margherita','San Marzano tomato, basil and mozzarella.',329,'https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=900',1),
(3,'Teriyaki Rice Bowl','Steamed rice, glazed vegetables and sesame.',279,'https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=900',1),
(4,'Chocolate Lava Cake','Warm chocolate cake with a molten centre.',159,'https://images.unsplash.com/photo-160 brownie?w=900',1);
INSERT INTO users(name,email,password_hash,role) VALUES ('FeastFlow Admin','admin@feastflow.local','$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy','ADMIN');
