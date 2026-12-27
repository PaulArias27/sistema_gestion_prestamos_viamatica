
# Sistema de Gestión de Préstamos de Equipos — Backend

API REST para la gestión de empleados, equipos y préstamos de equipos tecnológicos, desarrollada como parte de la prueba técnica para Viamatica.

## Tecnologías utilizadas

- Java 25
- Spring Boot 4.2.1
- Spring WebMVC
- Spring Data JPA
- Hibernate
- Spring Validation
- Microsoft SQL Server
- Maven

## Arquitectura del proyecto

El backend utiliza una arquitectura por capas para separar responsabilidades y facilitar el mantenimiento y la escalabilidad del código.

```text
src/main/java/com/viamatica/prestamos/
├── controller/     # Controladores REST
├── dto/
│   ├── request/    # Objetos de entrada
│   └── response/   # Objetos de respuesta
├── entity/         # Entidades JPA
├── exception/      # Excepciones y manejo global
├── mapper/         # Conversión entre entidades y DTO
├── repository/     # Acceso a datos
└── service/        # Interfaces y lógica de negocio
```

## Requisitos previos

Antes de ejecutar el proyecto, se necesita:

- JDK 25.
- Maven o Maven Wrapper.
- Microsoft SQL Server.
- Una base de datos llamada `GestionPrestamosDB`.

## Configuración de la base de datos

El proyecto utiliza Microsoft SQL Server.

Crear un archivo `.env` en la raíz del proyecto con las siguientes variables:

```dotenv
DB_HOST=127.0.0.1
DB_PORT=1433
DB_NAME=GestionPrestamosDB
DB_USERNAME=usuario_prestamos
DB_PASSWORD=tu_contraseña
```

El archivo `.env.example` contiene una plantilla de las variables necesarias para configurar la conexión.

**Importante:** no subir el archivo `.env` al repositorio, ya que contiene credenciales de conexión.

La aplicación utiliza `spring.config.import` para cargar la configuración local y Hibernate con `ddl-auto=validate` para verificar que el esquema de la base de datos sea compatible con las entidades.

La base de datos y sus tablas deben estar creadas antes de iniciar la aplicación.

## Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone URL_DEL_REPOSITORIO
cd gestion-prestamos-api
```

### 2. Configurar las variables de entorno

Crear el archivo `.env` utilizando como referencia `.env.example` y completar los datos de conexión a SQL Server.

### 3. Compilar el proyecto

En Windows:

```bash
mvnw.cmd clean install
```

### 4. Ejecutar la aplicación

```bash
mvnw.cmd spring-boot:run
```

La API estará disponible en:

```text
http://localhost:8080
```

## Endpoints REST

### Empleados

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/empleados` | Registrar empleado |
| GET | `/api/empleados` | Listar empleados |
| GET | `/api/empleados/{id}` | Consultar empleado |
| PUT | `/api/empleados/{id}` | Actualizar empleado |
| DELETE | `/api/empleados/{id}` | Eliminar empleado |

### Equipos

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/equipos` | Registrar equipo |
| GET | `/api/equipos` | Listar equipos |
| GET | `/api/equipos/{id}` | Consultar equipo |
| PUT | `/api/equipos/{id}` | Actualizar equipo |
| DELETE | `/api/equipos/{id}` | Eliminar equipo |

### Préstamos

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/prestamos` | Registrar préstamo |
| GET | `/api/prestamos` | Listar préstamos |
| GET | `/api/prestamos/{id}` | Consultar préstamo |
| GET | `/api/prestamos/empleado/{empleadoId}` | Consultar préstamos por empleado |
| GET | `/api/prestamos/activos` | Listar préstamos activos |
| GET | `/api/prestamos/vencidos` | Listar préstamos vencidos |
| PUT | `/api/prestamos/{id}/devolucion` | Registrar devolución |

## Reglas de negocio implementadas

- Un empleado no puede tener más de tres préstamos activos simultáneamente.
- Un equipo no puede estar asociado a más de un préstamo activo.
- La fecha prevista de devolución debe ser posterior a la fecha del préstamo.
- No se puede registrar una devolución para un préstamo que ya fue devuelto.
- Se valida la existencia del empleado y del equipo antes de registrar un préstamo.
- Se controla la duplicidad del correo electrónico de los empleados.
- Se controla la duplicidad del código de los equipos.

## Manejo de excepciones

El proyecto dispone de un manejador global de excepciones mediante `ManejadorGlobalExcepciones`, que centraliza las respuestas de error de la API.

Entre los códigos HTTP utilizados se encuentran:

- `200 OK`: operación exitosa.
- `201 Created`: registro creado.
- `204 No Content`: eliminación exitosa.
- `400 Bad Request`: solicitud o regla de negocio inválida.
- `404 Not Found`: recurso no encontrado.
- `409 Conflict`: conflicto por datos duplicados.

## Pruebas

Las operaciones de los módulos de empleados, equipos y préstamos fueron verificadas mediante Postman, incluyendo validaciones y escenarios de error.

## Estado del proyecto

### Implementado

- API REST de empleados.
- API REST de equipos.
- API REST de préstamos.
- Persistencia con SQL Server.
- Validaciones de entrada.
- Reglas de negocio.
- Manejo global de excepciones.

### Pendiente de mejora

- Incorporar pruebas automatizadas de integración y ampliar la cobertura unitaria.
- Reforzar el control de concurrencia en las reglas de préstamos.
- Incorporar documentación interactiva de la API con OpenAPI/Swagger.
- Ampliar las medidas de seguridad y autenticación.


