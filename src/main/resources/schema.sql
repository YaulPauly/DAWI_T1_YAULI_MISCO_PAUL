CREATE DATABASE IF NOT EXISTS BD_Examen1;
USE BD_Examen1;

CREATE TABLE carrera (
                         id              INT AUTO_INCREMENT PRIMARY KEY,
                         nombre_carrera  VARCHAR(100) NOT NULL,
                         facultad        VARCHAR(100) NOT NULL
);

CREATE TABLE curso (
                       id              INT AUTO_INCREMENT PRIMARY KEY,
                       nombre_curso    VARCHAR(100) NOT NULL,
                       ciclo           VARCHAR(20)  NOT NULL,
                       docente         VARCHAR(100) NOT NULL,
                       id_carrera      INT NOT NULL,
                       CONSTRAINT fk_curso_carrera
                           FOREIGN KEY (id_carrera) REFERENCES carrera(id)
);

CREATE TABLE alumno (
                        id               INT AUTO_INCREMENT PRIMARY KEY,
                        nombre           VARCHAR(100) NOT NULL,
                        apellido         VARCHAR(100) NOT NULL,
                        fecha_nacimiento DATE         NOT NULL,
                        id_carrera       INT NOT NULL,
                        CONSTRAINT fk_alumno_carrera
                            FOREIGN KEY (id_carrera) REFERENCES carrera(id)
);

INSERT INTO carrera (nombre_carrera, facultad) VALUES
    ('Ingeniería de Sistemas', 'Ingeniería'),
    ('Administración de Empresas', 'Ciencias Empresariales'),
    ('Arquitectura', 'Arquitectura y Urbanismo');

INSERT INTO curso (nombre_curso, ciclo, docente, id_carrera) VALUES
    ('Programación Web', 'III', 'Dra. Maria Torres', 1),
    ('Estructuras de Datos', 'IV', 'Ing. Carlos Rojas', 1),
    ('Marketing Digital', 'V', 'Mg. Ana Salazar', 2),
    ('Gestión de Proyectos', 'VI', 'Lic. Victor Lozano', 2),
    ('Diseño Arquitectónico', 'III', 'Arq. Sofia Medina', 3);

INSERT INTO alumno (nombre, apellido, fecha_nacimiento, id_carrera) VALUES
    ('Luis', 'Gonzales', '2001-04-12', 1),
    ('Carla', 'Ramirez', '2000-09-30', 2),
    ('Sofia', 'Leon', '2002-01-18', 3);
