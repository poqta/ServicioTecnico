-- Database: bdservicio_tecnico

CREATE SCHEMA servicios;


-- Tabla clientes
CREATE TABLE servicios.clientes (
    id_cliente INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    correo VARCHAR(120) NOT NULL UNIQUE
);


-- Tabla ordenes servicio
CREATE TABLE servicios.ordenes_servicio (
    id_orden INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_cliente INTEGER NOT NULL,
    fecha_orden DATE NOT NULL DEFAULT CURRENT_DATE,
    tipo_servicio VARCHAR(100) NOT NULL,
    costo NUMERIC(10,2) NOT NULL,
    estado VARCHAR(20) NOT NULL,

    CONSTRAINT fk_cliente
        FOREIGN KEY (id_cliente)
        REFERENCES servicios.clientes(id_cliente),

    CONSTRAINT chk_costo
        CHECK (costo >= 0),

    CONSTRAINT chk_estado
        CHECK (estado IN ('Pendiente', 'En proceso', 'Finalizada'))
);


-- Insercion clientes
INSERT INTO servicios.clientes (nombre, telefono, correo)
VALUES
    ('Carlos Martínez', '8888-1234', 'carlos@gmail.com'),
    ('María López', '7777-2345', 'maria@gmail.com'),
    ('José Hernández', '8888-3456', 'jose@gmail.com'),
    ('Ana Rodríguez', '7777-4567', 'ana@gmail.com'),
    ('Luis García', '8888-5678', 'luis@gmail.com');


-- Insercion ordenes de servicio
INSERT INTO servicios.ordenes_servicio
    (id_cliente, fecha_orden, tipo_servicio, costo, estado)
VALUES
    (1, '2026-11-02', 'Mantenimiento preventivo', 850.00, 'Finalizada'),
    (1, '2026-11-05', 'Reparación de computadora', 1500.00, 'Finalizada'),
    (1, '2026-11-12', 'Instalación de software', 450.00, 'En proceso'),
    (1, '2026-11-20', 'Diagnóstico de equipo', 350.00, 'Pendiente'),

    (2, '2026-11-03', 'Cambio de disco duro', 2200.00, 'Finalizada'),
    (2, '2026-11-08', 'Limpieza de computadora', 600.00, 'Finalizada'),
    (2, '2026-11-15', 'Eliminación de virus', 500.00, 'En proceso'),
    (2, '2026-11-25', 'Instalación de sistema operativo', 900.00, 'Pendiente'),

    (3, '2026-11-04', 'Reparación de impresora', 1200.00, 'Finalizada'),
    (3, '2026-11-10', 'Configuración de red', 750.00, 'En proceso'),
    (3, '2026-11-18', 'Diagnóstico de computadora', 350.00, 'Pendiente'),
    (3, '2026-11-26', 'Cambio de memoria RAM', 1800.00, 'Finalizada'),

    (4, '2026-11-06', 'Mantenimiento correctivo', 1100.00, 'Finalizada'),
    (4, '2026-11-16', 'Respaldo de información', 650.00, 'En proceso'),
    (4, '2026-11-28', 'Diagnóstico de laptop', 400.00, 'Pendiente');



