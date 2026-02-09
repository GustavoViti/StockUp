CREATE DATABASE stockup_db;
USE inventory_db;
CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price DECIMAL(10,2) NOT NULL
);
CREATE TABLE raw_materials (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    stock_quantity INT NOT NULL
);
CREATE TABLE product_materials (
    product_id INT NOT NULL,
    material_id INT NOT NULL,
    quantity_needed INT NOT NULL,
    PRIMARY KEY(product_id, material_id),
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE,
    FOREIGN KEY (material_id) REFERENCES raw_materials(id) ON DELETE CASCADE
);
-- Produtos
INSERT INTO products (name, price) VALUES
('Product A', 100.00),
('Product B', 50.00),
('Product C', 200.00);

-- Matérias-primas
INSERT INTO raw_materials (name, stock_quantity) VALUES
('Material X', 100),
('Material Y', 50),
('Material Z', 200);

-- Associação Produto ↔ Matéria-prima
INSERT INTO product_materials (product_id, material_id, quantity_needed) VALUES
(1, 1, 10),  -- Product A precisa de 10 de Material X
(1, 2, 5),   -- Product A precisa de 5 de Material Y
(2, 2, 10),  -- Product B precisa de 10 de Material Y
(3, 1, 20),  -- Product C precisa de 20 de Material X
(3, 3, 10);  -- Product C precisa de 10 de Material Z


