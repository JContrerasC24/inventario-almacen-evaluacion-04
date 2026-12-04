CREATE DATABASE IF NOT EXISTS producto_db; CREATE DATABASE IF NOT EXISTS proveedor_db; CREATE DATABASE IF NOT EXISTS movimiento_db;
CREATE USER IF NOT EXISTS 'inventario'@'%' IDENTIFIED BY 'inventario_local';
GRANT ALL ON producto_db.* TO 'inventario'@'%'; GRANT ALL ON proveedor_db.* TO 'inventario'@'%'; GRANT ALL ON movimiento_db.* TO 'inventario'@'%';
CREATE TABLE IF NOT EXISTS producto_db.productos(id BIGINT AUTO_INCREMENT PRIMARY KEY,sku VARCHAR(255) UNIQUE,nombre VARCHAR(255),precio DECIMAL(38,2),proveedor_id BIGINT);
CREATE TABLE IF NOT EXISTS proveedor_db.proveedores(id BIGINT AUTO_INCREMENT PRIMARY KEY,ruc VARCHAR(255) UNIQUE,nombre VARCHAR(255),email VARCHAR(255));
CREATE TABLE IF NOT EXISTS movimiento_db.movimientos(id BIGINT AUTO_INCREMENT PRIMARY KEY,producto_id BIGINT,tipo VARCHAR(255),cantidad INT,motivo VARCHAR(255));
