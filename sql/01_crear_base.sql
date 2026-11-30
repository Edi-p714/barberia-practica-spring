-- =====================================================================
-- Script de la base de práctica para GA7-220501096-AA3-EV01
-- Crea la base, el usuario de la aplicación y la tabla clientes
-- tal como está definida en el modelo de datos del proyecto.
-- Ejecutar en MySQL Workbench conectado como root (MAMP, puerto 8889).
-- =====================================================================

-- 1. Base de datos de práctica (no confundir con la base real del proyecto)
CREATE DATABASE IF NOT EXISTS barberia_practica_spring
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- 2. Usuario propio de la aplicación: solo tiene permisos sobre esta base
CREATE USER IF NOT EXISTS 'practica_spring'@'localhost' IDENTIFIED BY 'CambiaEstaClave2026';
GRANT SELECT, INSERT, UPDATE, DELETE ON barberia_practica_spring.* TO 'practica_spring'@'localhost';
FLUSH PRIVILEGES;

USE barberia_practica_spring;

-- 3. Tabla clientes: siete atributos, sin añadir ni quitar campos
CREATE TABLE IF NOT EXISTS clientes (
    id_cliente  INT          NOT NULL AUTO_INCREMENT,
    cedula      VARCHAR(15)  NOT NULL,
    nombre      VARCHAR(50)  NOT NULL,
    apellido    VARCHAR(50)  NOT NULL,
    telefono    VARCHAR(15)  NOT NULL,
    correo      VARCHAR(100) NOT NULL,
    contrasena  VARCHAR(255) NOT NULL,           -- guarda el resumen BCrypt, nunca el texto plano
    CONSTRAINT pk_clientes        PRIMARY KEY (id_cliente),
    CONSTRAINT uq_clientes_cedula UNIQUE (cedula),
    CONSTRAINT uq_clientes_correo UNIQUE (correo),
    CONSTRAINT ck_clientes_cedula CHECK (cedula REGEXP '^[0-9]+$')  -- solo dígitos
);