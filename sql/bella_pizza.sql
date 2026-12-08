CREATE DATABASE IF NOT EXISTS bella_pizza;
USE bella_pizza;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100),
    usuario VARCHAR(50),
    email VARCHAR(100),
    password VARCHAR(255),
    tipo VARCHAR(20),
    activo BOOLEAN
);

CREATE TABLE IF NOT EXISTS pizzas (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100),
    descripcion VARCHAR(255),
    precio DECIMAL(8,2),
    imagen VARCHAR(255),
    activa BOOLEAN
);

CREATE TABLE IF NOT EXISTS pedidos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_usuario INT,
    id_pizza INT,
    fecha DATETIME,
    cantidad INT,
    precio DECIMAL(8,2),
    importe DECIMAL(8,2),
    estado VARCHAR(30) DEFAULT 'Pendiente',
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id),
    FOREIGN KEY (id_pizza) REFERENCES pizzas(id)
);

INSERT INTO usuarios (nombre, usuario, email, password, tipo, activo)
SELECT 'Administrador', 'lili', 'admin@bellapizza.com', '1234', 'Propietario', TRUE
WHERE NOT EXISTS (SELECT 1 FROM usuarios WHERE usuario = 'lili');
