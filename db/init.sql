-- Database Initialization Script
-- Academic Management System

-- 1. Table Creation

CREATE TABLE IF NOT EXISTS alumnos (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    fecha_nacimiento DATE NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS materias (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    creditos INTEGER NOT NULL CHECK (creditos > 0 AND creditos <= 10),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS notas (
    id BIGSERIAL PRIMARY KEY,
    alumno_id BIGINT NOT NULL,
    materia_id BIGINT NOT NULL,
    valor DECIMAL(3,2) NOT NULL CHECK (valor >= 0.0 AND valor <= 5.0),
    fecha_registro DATE NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_alumno FOREIGN KEY (alumno_id) REFERENCES alumnos(id) ON DELETE CASCADE,
    CONSTRAINT fk_materia FOREIGN KEY (materia_id) REFERENCES materias(id) ON DELETE CASCADE,
    CONSTRAINT uk_alumno_materia_fecha UNIQUE (alumno_id, materia_id, fecha_registro)
);

-- 2. Indexes

CREATE INDEX IF NOT EXISTS idx_alumnos_email ON alumnos(email);
CREATE INDEX IF NOT EXISTS idx_materias_codigo ON materias(codigo);
CREATE INDEX IF NOT EXISTS idx_notas_alumno ON notas(alumno_id);
CREATE INDEX IF NOT EXISTS idx_notas_materia ON notas(materia_id);

-- 3. Seed Data

-- Clear existing data to avoid duplicates in development
TRUNCATE TABLE notas, alumnos, materias RESTART IDENTITY CASCADE;

-- Insert students
INSERT INTO alumnos (nombre, apellido, email, fecha_nacimiento) VALUES
('Juan', 'Perez', 'juan.perez@mail.com', '2000-03-15'),
('Maria', 'Gonzalez', 'maria.gonzalez@mail.com', '2001-07-22'),
('Carlos', 'Rodriguez', 'carlos.rodriguez@mail.com', '1999-11-08');


-- Insert subjects
INSERT INTO materias (nombre, codigo, creditos) VALUES
('Matematicas', 'MAT101', 4),
('Programacion', 'PROG201', 5),
('Base de Datos', 'BD301', 4);

-- Insert grades
INSERT INTO notas (id, alumno_id, materia_id, valor, fecha_registro, created_at) VALUES 
(1, 1, 1, 4.50, '2024-03-10', NOW()),
(2, 1, 2, 3.80, '2024-03-15', NOW()),
(3, 2, 1, 5.00, '2024-03-12', NOW()),
(4, 2, 3, 4.20, '2024-03-20', NOW()),
(5, 3, 2, 4.00, '2024-03-18', NOW());

-- Database initialization completed successfully
SELECT 'Base de datos inicializada correctamente' as status;
