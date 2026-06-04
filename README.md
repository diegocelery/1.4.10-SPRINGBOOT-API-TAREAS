# Spring Boot Tareas API

Una aplicación Spring Boot que proporciona una API REST para gestionar una lista de tareas con base de datos SQL.

## Características

- **CRUD completo**: Crear, leer, actualizar y eliminar tareas
- **Filtros**: Obtener tareas completadas o pendientes
- **Fecha de vencimiento**: Cada tarea puede tener una fecha de vencimiento
- **Base de datos**: H2 en memoria para desarrollo y pruebas
- **Tests de integración**: Suite completa de tests de integración
- **Documentación interactiva**: Swagger UI / OpenAPI 3.0

## Requisitos

- Java JDK 21
- Maven 3.6+

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/miseia/springboot/tareas/
│   │   ├── SpringbootTareasApplication.java
│   │   ├── controller/
│   │   │   └── TareaController.java
│   │   ├── service/
│   │   │   └── TareaService.java
│   │   ├── entity/
│   │   │   └── Tarea.java
│   │   └── repository/
│   │       └── TareaRepository.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/miseia/springboot/tareas/
        ├── TareaControllerIntegrationTest.java
        └── TareaServiceIntegrationTest.java
```

## Endpoints API

### Obtener todas las tareas
```
GET /api/tareas
```

### Obtener tarea por ID
```
GET /api/tareas/{id}
```

### Crear una nueva tarea
```
POST /api/tareas
Content-Type: application/json

{
  "titulo": "Comprar leche",
  "descripcion": "Ir al supermercado",
  "fechaVencimiento": "2026-06-10"
}
```

### Actualizar una tarea
```
PUT /api/tareas/{id}
Content-Type: application/json

{
  "titulo": "Comprar leche y pan",
  "descripcion": "Ir al supermercado",
  "completada": false,
  "fechaVencimiento": "2026-06-10"
}
```

### Eliminar una tarea
```
DELETE /api/tareas/{id}
```

### Obtener tareas completadas
```
GET /api/tareas/completadas/listar
```

### Obtener tareas pendientes
```
GET /api/tareas/pendientes/listar
```

## Ejecución

### Compilar el proyecto
```bash
mvn clean compile
```

### Ejecutar tests de integración
```bash
mvn test
```

### Ejecutar solo los tests del controlador
```bash
mvn test -Dtest=TareaControllerIntegrationTest
```

### Ejecutar solo los tests del servicio
```bash
mvn test -Dtest=TareaServiceIntegrationTest
```

### Ejecutar la aplicación
```bash
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`

### Acceder a Swagger UI
Mientras la aplicación está ejecutándose, puedes acceder a la documentación interactiva en:
```
http://localhost:8080/swagger-ui.html
```

También puedes acceder al JSON de OpenAPI en:
```
http://localhost:8080/v3/api-docs
```

### Acceder a la consola H2
Mientras la aplicación está ejecutándose, puedes acceder a la consola H2 en:
```
http://localhost:8080/h2-console
```

Usa las siguientes credenciales:
- JDBC URL: `jdbc:h2:mem:testdb`
- Usuario: `sa`
- Contraseña: (vacía)

## Modelo de Datos

### Tarea

| Campo | Tipo | Nullable | Descripción |
|-------|------|----------|-------------|
| id | Long | No | Identificador único (auto-generado) |
| titulo | String | No | Título de la tarea |
| descripcion | String | Sí | Descripción detallada |
| completada | Boolean | No | Estado de la tarea (por defecto: false) |
| fechaVencimiento | LocalDate | Sí | Fecha límite para completar la tarea |

## Tests de Integración

El proyecto incluye dos suites de tests de integración:

### TareaControllerIntegrationTest
Prueba los endpoints REST:
- Crear tarea
- Obtener todas las tareas
- Obtener tarea por ID
- Actualizar tarea
- Eliminar tarea
- Obtener tareas completadas
- Obtener tareas pendientes
- Flujo CRUD completo

### TareaServiceIntegrationTest
Prueba la lógica de negocio del servicio:
- Operaciones CRUD en la base de datos
- Filtrado por estado
- Manejo de excepciones
- Actualización de campos específicos

## Cobertura de Tests

Los tests cubren:
- Casos de éxito (happy path)
- Casos de error (not found)
- Validación de datos
- Operaciones con la base de datos
- Flujos completos de CRUD
