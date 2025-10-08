/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  Felipe Rodriguez
 * Created: 1 sept 2025
 */

DROP DATABASE IF EXISTS crud_java_mvc;
-- Crear base de datos si no existe
CREATE DATABASE IF NOT EXISTS crud_java_mvc;
USE crud_java_mvc;

-- Crear tabla Roles
CREATE TABLE Genero(
    id INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(50) NOT NULL,
    PRIMARY KEY(id)
);
-- Crear tabla Persona
CREATE TABLE Videojuego(
    id INT NOT NULL AUTO_INCREMENT,
    titulo VARCHAR(255) NOT NULL,
    desarrollador VARCHAR(255) NOT NULL,
    editor VARCHAR(255) NOT NULL,
    fecha_lanzamiento DATE NOT NULL,
    plataforma VARCHAR(180) NOT NULL,
    genero_id INT NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (genero_id) REFERENCES Genero(id)
);
-- Insertar algunos datos de ejemplo en la tabla Roles
INSERT INTO Genero (nombre) VALUES 
('RPG'),
('Acción-Aventura'),
('Shooter'),
('Estrategia'),
('Deportes'),
('Simulación'),
('Plataformas'),
('Lucha');
USE crud_java_mvc;

INSERT INTO Videojuego (titulo, desarrollador, editor, fecha_lanzamiento, plataforma, genero_id) VALUES
('The Witcher 3: Wild Hunt', 'CD Projekt Red', 'CD Projekt', '2015-05-19', 'PC, PS4, Xbox One, Switch', 1),
('Red Dead Redemption 2', 'Rockstar Studios', 'Rockstar Games', '2018-10-26', 'PS4, Xbox One, PC', 2),
('The Legend of Zelda: Breath of the Wild', 'Nintendo EPD', 'Nintendo', '2017-03-03', 'Nintendo Switch, Wii U', 2),
('Grand Theft Auto V', 'Rockstar North', 'Rockstar Games', '2013-09-17', 'PS3, Xbox 360, PS4, Xbox One, PC', 2),
('Minecraft', 'Mojang Studios', 'Mojang Studios', '2011-11-18', 'Multiplataforma', 6),
('Elden Ring', 'FromSoftware', 'Bandai Namco Entertainment', '2022-02-25', 'PC, PS4, PS5, Xbox One, Xbox Series X/S', 1),
('God of War', 'Santa Monica Studio', 'Sony Interactive Entertainment', '2018-04-20', 'PS4, PC', 2),
('Overwatch 2', 'Blizzard Entertainment', 'Blizzard Entertainment', '2022-10-04', 'PC, PS4, PS5, Xbox One, Xbox Series X/S, Switch', 3),
('Stardew Valley', 'ConcernedApe', 'ConcernedApe', '2016-02-26', 'PC, PS4, Xbox One, Switch, iOS, Android', 6),
('Super Mario Odyssey', 'Nintendo EPD', 'Nintendo', '2017-10-27', 'Nintendo Switch', 7),
('Cyberpunk 2077', 'CD Projekt Red', 'CD Projekt', '2020-12-10', 'PC, PS4, PS5, Xbox One, Xbox Series X/S', 1),
('FIFA 23', 'EA Vancouver & EA Romania', 'EA Sports', '2022-09-27', 'PC, PS4, PS5, Xbox One, Xbox Series X/S, Switch', 5),
('Age of Empires IV', 'Relic Entertainment & World''s Edge', 'Xbox Game Studios', '2021-10-28', 'PC', 4),
('Hollow Knight', 'Team Cherry', 'Team Cherry', '2017-02-24', 'PC, Switch, PS4, Xbox One', 2),
('Celeste', 'Maddy Makes Games', 'Maddy Makes Games', '2018-01-25', 'PC, Switch, PS4, Xbox One', 7),
('Street Fighter 6', 'Capcom', 'Capcom', '2023-06-02', 'PC, PS4, PS5, Xbox Series X/S', 8),
('Baldur''s Gate 3', 'Larian Studios', 'Larian Studios', '2023-08-03', 'PC, PS5', 1),
('Final Fantasy VII Remake', 'Square Enix', 'Square Enix', '2020-04-10', 'PS4, PS5, PC', 1),
('Uncharted 4: A Thief''s End', 'Naughty Dog', 'Sony Computer Entertainment', '2016-05-10', 'PS4, PS5, PC', 2),
('The Sims 4', 'Maxis', 'Electronic Arts', '2014-09-02', 'PC, PS4, Xbox One', 6);
-- DRECRIBE LA TABLA Persona
DESCRIBE Videojuego;
DESCRIBE Genero;

-- Mostrar datos de la tabla
SELECT * FROM Videojuego;
SELECT * FROM Genero;