-- Script de creacion de la base de datos "club_deportivo"
-- Gestion de Reservas: Reserva (entidad principal) + Cliente (segunda entidad, sprint extra)

DROP DATABASE IF EXISTS club_deportivo;
CREATE DATABASE club_deportivo;
USE club_deportivo;

-- Tabla de clientes (sprint extra - segunda entidad)
CREATE TABLE clientes (
    idcliente INT NOT NULL AUTO_INCREMENT,
    nombre    VARCHAR(30) NOT NULL,
    telefono  VARCHAR(20),
    socio     TINYINT(1) NOT NULL DEFAULT 0, -- 1 = es socio, 0 = no es socio
    PRIMARY KEY (idcliente)
);

INSERT INTO clientes (nombre, telefono, socio) VALUES
('Raul Gomez',      '3415551111', 1),
('Natalia Lopez',   '3415552222', 0),
('Martin Diaz',     '3415553333', 1),
('Sofia Fernandez', '3415554444', 0);

CREATE TABLE reservas (
    idreserva INT NOT NULL AUTO_INCREMENT,
    cancha    VARCHAR(30) NOT NULL,
    idcliente INT NOT NULL,
    fecha     VARCHAR(10) NOT NULL,  -- formato dd/mm/aaaa
    hora      VARCHAR(5)  NOT NULL,  -- formato HH:mm
    precio    NUMERIC(8,2) NOT NULL, -- ya calculado con el descuento si corresponde
    PRIMARY KEY (idreserva),
    FOREIGN KEY (idcliente) REFERENCES clientes(idcliente)
);

-- Raul (socio) y Martin (socio) tienen el precio con 20% de descuento ya aplicado
INSERT INTO reservas (cancha, idcliente, fecha, hora, precio) VALUES
('Futbol 5', 1, '15/10/2026', '18:00', 2800),  -- Raul es socio: 3500 - 20%
('Tenis',    2, '16/10/2026', '09:00', 2500),  -- Natalia no es socia: precio completo
('Padel',    3, '16/10/2026', '20:00', 2400),  -- Martin es socio: 3000 - 20%
('Rugby',    4, '18/10/2026', '15:00', 6500);  -- Sofia no es socia: precio completo
