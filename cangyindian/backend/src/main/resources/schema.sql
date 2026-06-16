CREATE DATABASE IF NOT EXISTS cangyindian DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE cangyindian;

DROP TABLE IF EXISTS user;
CREATE TABLE user (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role INT NOT NULL DEFAULT 0,
    phone VARCHAR(20),
    points INT DEFAULT 0,
    INDEX idx_role (role)
);

DROP TABLE IF EXISTS category;
CREATE TABLE category (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(50) NOT NULL
);

DROP TABLE IF EXISTS dish;
CREATE TABLE dish (
    dish_id INT PRIMARY KEY AUTO_INCREMENT,
    category_id INT,
    dish_name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    image VARCHAR(255),
    status INT DEFAULT 1,
    stock INT DEFAULT 100,
    remark VARCHAR(255),
    INDEX idx_category_id (category_id),
    INDEX idx_status (status)
);

DROP TABLE IF EXISTS table_info;
CREATE TABLE table_info (
    table_id INT PRIMARY KEY AUTO_INCREMENT,
    table_no VARCHAR(20) NOT NULL,
    status INT DEFAULT 0,
    INDEX idx_status (status)
);

DROP TABLE IF EXISTS orders;
CREATE TABLE orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    table_id INT,
    order_type INT NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    pay_status INT DEFAULT 0,
    order_status INT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    remark VARCHAR(255),
    INDEX idx_user_id (user_id),
    INDEX idx_table_id (table_id),
    INDEX idx_order_status (order_status),
    INDEX idx_create_time (create_time)
);

DROP TABLE IF EXISTS order_item;
CREATE TABLE order_item (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    dish_id INT NOT NULL,
    dish_num INT NOT NULL,
    single_price DECIMAL(10,2) NOT NULL,
    INDEX idx_order_id (order_id),
    INDEX idx_dish_id (dish_id)
);

DROP TABLE IF EXISTS reserve;
CREATE TABLE reserve (
    reserve_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    table_id INT NOT NULL,
    reserve_time DATETIME NOT NULL,
    status INT DEFAULT 0,
    remark VARCHAR(255),
    INDEX idx_user_id (user_id),
    INDEX idx_table_id (table_id),
    INDEX idx_reserve_time (reserve_time)
);

INSERT INTO category (category_name) VALUES ('热菜'), ('凉菜'), ('饮品'), ('主食');

INSERT INTO dish (category_id, dish_name, price, image, status, stock, remark) VALUES
(1, '宫保鸡丁', 38.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=kung%20pao%20chicken%20Chinese%20dish&image_size=square', 1, 50, '微辣'),
(1, '鱼香肉丝', 32.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=fish%20fragrant%20shredded%20pork%20Chinese%20dish&image_size=square', 1, 50, '酸甜辣'),
(1, '红烧肉', 48.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=braised%20pork%20belly%20Chinese%20dish&image_size=square', 1, 30, '肥而不腻'),
(1, '糖醋里脊', 36.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=sweet%20and%20sour%20pork%20tenderloin%20Chinese%20dish&image_size=square', 1, 40, '酸甜'),
(2, '凉拌黄瓜', 12.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=cold%20cucumber%20salad%20Chinese%20appetizer&image_size=square', 1, 100, '清爽'),
(2, '夫妻肺片', 28.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=Fu%20Qi%20Fei%20Pian%20Sichuan%20beef%20salad&image_size=square', 1, 40, '麻辣'),
(2, '皮蛋豆腐', 18.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=century%20egg%20tofu%20salad%20Chinese%20dish&image_size=square', 1, 50, '清淡'),
(3, '可乐', 8.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=cola%20drink%20in%20glass&image_size=square', 1, 200, '冰'),
(3, '雪碧', 8.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=Sprite%20lemon%20lime%20drink%20in%20glass&image_size=square', 1, 200, '冰'),
(3, '酸梅汤', 12.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=sour%20plum%20drink%20Chinese%20traditional&image_size=square', 1, 100, '酸甜'),
(4, '米饭', 3.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=steamed%20rice%20Chinese%20food&image_size=square', 1, 500, '白米饭'),
(4, '馒头', 2.00, 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=steamed%20bun%20Chinese%20mantou&image_size=square', 1, 200, '白面馒头');

INSERT INTO table_info (table_no, status) VALUES
('1号桌', 0), ('2号桌', 0), ('3号桌', 0), ('4号桌', 0), ('5号桌', 0),
('6号桌', 0), ('7号桌', 0), ('8号桌', 0), ('9号桌', 0), ('10号桌', 0);

INSERT INTO user (username, password, role, phone, points) VALUES
('admin', 'admin123', 1, '13800138000', 0),
('user1', 'user123', 0, '13900139001', 100),
('user2', 'user123', 0, '13900139002', 50);