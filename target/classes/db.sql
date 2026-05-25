-- Script de creación de tablas para Saint Seiya Database

CREATE TABLE IF NOT EXISTS armadura (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    material VARCHAR(50) NOT NULL,
    nivel_defensa INT NOT NULL
);

CREATE TABLE IF NOT EXISTS caballero (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    constelacion VARCHAR(100) NOT NULL,
    rango VARCHAR(50) NOT NULL,
    cosmos VARCHAR(100) NOT NULL,
    nivel_poder INT NOT NULL,
    armadura_id INT NOT NULL,
    CONSTRAINT fk_armadura FOREIGN KEY (armadura_id) REFERENCES armadura(id)
);

-- Datos iniciales de armaduras
INSERT INTO armadura (nombre, tipo, material, nivel_defensa) VALUES
('Pegaso', 'Bronce', 'Oricalco', 70),
('Dragón', 'Bronce', 'Oricalco', 75),
('Cisne', 'Bronce', 'Oricalco', 72),
('Fénix', 'Bronce', 'Oricalco', 80),
('Andrómeda', 'Bronce', 'Oricalco', 71),
('Leo', 'Oro', 'Oricalco', 95),
('Géminis', 'Oro', 'Oricalco', 94);

-- Datos iniciales de caballeros
INSERT INTO caballero (nombre, constelacion, rango, cosmos, nivel_poder, armadura_id) VALUES
('Seiya', 'Pegaso', 'Caballero de Bronce', 'Pegasus Ryu Sei Ken', 88, 1),
('Shiryu', 'Dragón', 'Caballero de Bronce', 'Dragón Ascendente', 90, 2),
('Hyoga', 'Cisne', 'Caballero de Bronce', 'Aurora Execution', 85, 3),
('Ikki', 'Fénix', 'Caballero de Bronce', 'Ala Fénix', 92, 4),
('Shun', 'Andrómeda', 'Caballero de Bronce', 'Tormenta de Andrómeda', 86, 5);
