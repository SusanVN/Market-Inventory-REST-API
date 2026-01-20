DROP DATABASE IF EXISTS BD2_Vilchez;


CREATE DATABASE BD2_Vilchez;
USE BD2_Vilchez;


CREATE TABLE proveedores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_proveedor VARCHAR(100) NOT NULL,
    direccion VARCHAR(150) NOT NULL,
    apoderado_legal VARCHAR(100) NOT NULL
);


INSERT INTO proveedores (nombre_proveedor, direccion, apoderado_legal)
VALUES
('Proveedor Costa', 'Av. Los Incas 256', 'George Vilchez'),
('Distribuidora CentroLima', 'Jr. Arequipa 854', 'Junior Ninanya'),
('Comercial Amazonas', 'Calle Selva 965', 'Luciana Marquez');

CREATE TABLE productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_producto VARCHAR(100) NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,

    proveedor_id INT NOT NULL,
    CONSTRAINT fk_proveedor
        FOREIGN KEY (proveedor_id)
        REFERENCES proveedores(id)
);


INSERT INTO productos (nombre_producto, cantidad, precio_unitario, proveedor_id)
VALUES
('Arroz Faraon', 50, 4.50, 1),
('Aceite Vegetal', 30, 7.80, 2),
('Café Nescafe', 20, 15.00, 3);

select * from proveedores;
select * from productos;