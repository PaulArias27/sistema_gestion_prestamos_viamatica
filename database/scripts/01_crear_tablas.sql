USE GestionPrestamosDB;
GO

--1.- Tabla empleado
CREATE TABLE Empleado(
	id INT IDENTITY(1,1) PRIMARY KEY,
	nombre NVARCHAR(120) NOT NULL,
	email NVARCHAR(150)NOT NULL UNIQUE
);
GO

--2.- Tabla equipo
CREATE TABLE Equipo(
	id INT IDENTITY(1,1) PRIMARY KEY,
	codigo NVARCHAR(50) NOT NULL UNIQUE,
	nombre NVARCHAR(120) NOT NULL,
	tipo NVARCHAR(50) NOT NULL
);
GO

--3.- Tabla prestamo
CREATE TABLE Prestamo(
	id INT IDENTITY(1,1) PRIMARY KEY,

	empleado_id INT NOT NULL,
	equipo_id INT NOT NULL,

	fecha_prestamo DATE NOT NULL,
	fecha_prevista DATE NOT NULL,
	fecha_devolucion DATE null,

	CONSTRAINT FK_Prestamo_Empleado FOREIGN KEY (empleado_id)
		REFERENCES Empleado(id),

	CONSTRAINT FK_Prestamo_Equipo FOREIGN KEY(equipo_id)
		REFERENCES Equipo(id),

	CONSTRAINT CK_Prestamo_fechas
		CHECK(fecha_prevista >= fecha_prestamo),

	CONSTRAINT CK_Prestamo_Devolucion
		CHECK(fecha_devolucion is null OR fecha_devolucion >= fecha_prestamo)

);
GO

--4.-Indices
-- evitar dos prestamos activos del mismo equipo
CREATE UNIQUE INDEX UX_Prestamo_Equipo_Activo ON Prestamo(equipo_id)
WHERE fecha_devolucion IS NULL;
GO

--optimizar busqueda de prestamos activos por empleado
CREATE INDEX IX_Prestamo_Empleado_Activo ON Prestamo(empleado_id)
WHERE fecha_devolucion IS NULL;
GO

--optimizar consulta pior fecha prevista
CREATE INDEX IX_Prestamo_Fecha_Prevista ON Prestamo(fecha_prevista);
GO



USE GestionPrestamosDB;
GO
SELECT TABLE_NAME AS Tabla FROM INFORMATION_SCHEMA.TABLES
WHERE TABLE_TYPE = 'BASE TABLE' 
ORDER BY TABLE_NAME;