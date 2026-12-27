
USE GestionPrestamosDB;
GO

--1.- insertar empleados

INSERT INTO Empleado (nombre, email)
VALUES
('Carlos Mendoza', 'carlos@empresa.com'),
('Ana Torres', 'ana@empresa.com'),
('Luis Ramirez', 'luis@empresa.com'),
('Maria Fernandez', 'maria@empresa.com'),
('Pedro Castillo', 'pedro@empresa.com');
GO

--2.-insertar equipos

INSERT INTO Equipo (codigo, nombre, tipo)
VALUES
('LAP-001', 'Dell Latitude 5440', 'Laptop'),
('LAP-002', 'HP ProBook 450', 'Laptop'),
('LAP-003', 'Lenovo ThinkPad E14', 'Laptop'),
('MON-001', 'Dell Monitor 24 pulgadas', 'Monitor'),
('MON-002', 'LG Monitor 27 pulgadas', 'Monitor'),
('PRO-001', 'Epson PowerLite', 'Proyector'),
('PRO-002', 'BenQ MX560', 'Proyector'),
('LAP-004', 'Asus ExpertBook', 'Laptop');
GO

--3.-obtener indentificadores

DECLARE @Hoy DATE = CAST(GETDATE() AS DATE);

DECLARE @Carlos INT =
    (SELECT id FROM Empleado
     WHERE email = 'carlos@empresa.com');

DECLARE @Ana INT =
    (SELECT id FROM Empleado
     WHERE email = 'ana@empresa.com');

DECLARE @Luis INT =
    (SELECT id FROM Empleado
     WHERE email = 'luis@empresa.com');

DECLARE @Maria INT =
    (SELECT id FROM Empleado
     WHERE email = 'maria@empresa.com');

DECLARE @Equipo1 INT =
    (SELECT id FROM Equipo WHERE codigo = 'LAP-001');

DECLARE @Equipo2 INT =
    (SELECT id FROM Equipo WHERE codigo = 'LAP-002');

DECLARE @Equipo3 INT =
    (SELECT id FROM Equipo WHERE codigo = 'LAP-003');

DECLARE @Equipo4 INT =
    (SELECT id FROM Equipo WHERE codigo = 'MON-001');

DECLARE @Equipo5 INT =
    (SELECT id FROM Equipo WHERE codigo = 'MON-002');

DECLARE @Equipo6 INT =
    (SELECT id FROM Equipo WHERE codigo = 'PRO-001');

--4.-insertar prestamos

INSERT INTO Prestamo (
    empleado_id,
    equipo_id,
    fecha_prestamo,
    fecha_prevista,
    fecha_devolucion
)
VALUES

-- Carlos: dos préstamos activos
(@Carlos, @Equipo1,
 DATEADD(DAY, -10, @Hoy),
 DATEADD(DAY, -3, @Hoy),
 NULL),

(@Carlos, @Equipo4,
 DATEADD(DAY, -2, @Hoy),
 DATEADD(DAY, 5, @Hoy),
 NULL),

-- Ana: un préstamo activo
(@Ana, @Equipo2,
 DATEADD(DAY, -1, @Hoy),
 DATEADD(DAY, 4, @Hoy),
 NULL),

-- Luis: tres préstamos activos
(@Luis, @Equipo3,
 DATEADD(DAY, -12, @Hoy),
 DATEADD(DAY, -5, @Hoy),
 NULL),

(@Luis, @Equipo5,
 DATEADD(DAY, -3, @Hoy),
 DATEADD(DAY, 2, @Hoy),
 NULL),

(@Luis, @Equipo6,
 DATEADD(DAY, -2, @Hoy),
 DATEADD(DAY, 3, @Hoy),
 NULL),

-- Maria: préstamo histórico devuelto
(@Maria, @Equipo1,
 DATEADD(DAY, -30, @Hoy),
 DATEADD(DAY, -20, @Hoy),
 DATEADD(DAY, -22, @Hoy));
GO

--5.-verificar informacion

SELECT * FROM Empleado;

SELECT * FROM Equipo;

SELECT * FROM Prestamo;
GO
