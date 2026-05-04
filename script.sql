CREATE DATABASE IF NOT EXISTS gestor_pedidos;
USE gestor_pedidos;

CREATE TABLE cliente (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telefono VARCHAR(20)
);

CREATE TABLE pedido (
    id INT PRIMARY KEY AUTO_INCREMENT,
    descripcion VARCHAR(200) NOT NULL,
    cantidad INT NOT NULL,
    fecha DATE NOT NULL,
    cliente_id INT,
    FOREIGN KEY (cliente_id) REFERENCES cliente(id) ON DELETE CASCADE
);

-- Datos de ejemplo
INSERT INTO cliente (nombre, email, telefono) VALUES
('Ana García', 'ana@email.com', '611223344'),
('Juan Pérez', 'juan@email.com', '622334455');

INSERT INTO pedido (descripcion, cantidad, fecha, cliente_id) VALUES
('Portátil', 1, '2025-03-01', 1),
('Ratón', 2, '2025-03-02', 2);