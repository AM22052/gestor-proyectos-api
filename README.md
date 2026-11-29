# API Gestor de Proyectos Simple

API REST desarrollada con **Spring Boot** para gestionar proyectos, tareas y empleados. Permite registrar las horas trabajadas en cada tarea y calcular el total de horas por tarea o por proyecto.

Proyecto de ciclo de la asignatura **Programación Orientada a Objetos** — Ingeniería en Desarrollo de Software, Facultad Multidisciplinaria de Occidente, Universidad de El Salvador (Ciclo II/2026).

## Integrantes

- César Ezequiel Aguilar Peralta
- José Emerson Alfaro Mendoza

**Coordinador de asignatura:** Ing. Erick Adiel Trigueros Jerez

## Descripción

Un proyecto tiene varias tareas asignadas a empleados. Los empleados registran las horas que trabajan en cada tarea, y la API permite consultar el total de horas por tarea o por proyecto.

## Entidades

- **Proyecto**: nombre, descripción, fecha de inicio
- **Tarea**: nombre, descripción, proyecto al que pertenece
- **Empleado**: nombre, email, cargo
- **RegistroHoras**: tarea, empleado, horas trabajadas, fecha

Relaciones: un proyecto tiene muchas tareas, y una tarea tiene muchos registros de horas. Cada registro pertenece a un empleado.

## Tecnologías

- Java 17
- Spring Boot, Spring Web y Spring Data JPA
- MySQL
- Maven
- Lombok y validaciones con Bean Validation
- JUnit 5 y Mockito
- Swagger (springdoc-openapi)
- Docker y Kubernetes

## Arquitectura

Arquitectura en capas: **Controller → Service → Repository → MySQL**. Los datos entran y salen mediante **DTOs**, y los errores se manejan de forma centralizada con un `GlobalExceptionHandler` (400 validación, 404 no encontrado, 409 conflicto).

## Endpoints

| Recurso | Métodos |
|---|---|
| `/api/proyectos` | GET, POST |
| `/api/proyectos/{id}` | GET, PUT, DELETE |
| `/api/proyectos/{id}/tareas` | GET |
| `/api/proyectos/{id}/horas-totales` | GET |
| `/api/tareas` | GET, POST |
| `/api/tareas/{id}` | GET, PUT, DELETE |
| `/api/tareas/{id}/horas-totales` | GET |
| `/api/empleados` | GET, POST |
| `/api/empleados/{id}` | GET, PUT, DELETE |
| `/api/registros-horas` | GET, POST |
| `/api/registros-horas/{id}` | GET, PUT, DELETE |

## Documentación de la API

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **Colección de Postman:** carpeta `postman/` (importar el archivo `.json`).

## Cómo ejecutar el proyecto

### Requisitos

- JDK 17 o superior
- MySQL 8

### Pasos

1. Clonar el repositorio:
   ```
   git clone https://github.com/AM22052/gestor-proyectos-api.git
   ```
2. Crear el archivo `src/main/resources/application-local.properties` con la contraseña de MySQL (este archivo no se sube a Git):
   ```
   spring.datasource.password=TU_CONTRASEÑA
   ```
3. Ejecutar la aplicación:
   ```
   ./mvnw spring-boot:run
   ```
   La base de datos `gestor_proyectos` se crea sola si no existe, y las tablas las genera Hibernate.
4. Abrir Swagger en `http://localhost:8080/swagger-ui/index.html`.

## Pruebas unitarias

```
./mvnw test
```

## Docker y Kubernetes

Requisito: Docker Desktop con Kubernetes habilitado.

1. Construir la imagen:
   ```
   docker build -t gestor-proyectos-api:1.0 .
   ```
2. Crear el secret con la contraseña de la base de datos del clúster:
   ```
   kubectl create secret generic db-secret --from-literal=password=TU_CONTRASEÑA
   ```
3. Desplegar MySQL y la aplicación:
   ```
   kubectl apply -f k8s/mysql.yaml
   kubectl apply -f k8s/app.yaml
   ```
4. Comprobar que los pods estén en `Running`:
   ```
   kubectl get pods
   ```
5. Acceder a la API:
   ```
   kubectl port-forward service/gestor-proyectos-api 8081:8080
   ```
   Swagger queda en `http://localhost:8081/swagger-ui/index.html`.

## Estado del proyecto

CRUD completo de proyectos, tareas, empleados y registros de horas, con cálculo de horas totales por tarea y por proyecto. Documentación con Swagger y Postman, pruebas unitarias con Mockito, y despliegue en Docker y Kubernetes.