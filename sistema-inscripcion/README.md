# Sistema de Inscripción de Cursos Virtuales

Proyecto Spring Boot para la gestión de inscripciones a cursos virtuales.

## Tecnologías
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- Lombok
- H2 Database
- Maven
- Docker

## Estructura del Proyecto
- `entity/` Entidades JPA
- `repository/` Repositorios Spring Data
- `service/` Lógica de negocio
- `controller/` Endpoints REST
- `security/` Configuración de seguridad

## Endpoints REST

### Cursos
- `GET /cursos` — Listar cursos
- `POST /cursos` — Agregar curso

#### Ejemplo JSON para POST /cursos
```json
{
  "nombre": "Spring Boot Básico",
  "instructor": "Juan Pérez",
  "duracion": 20,
  "costo": 15000
}
```

### Inscripciones
- `GET /inscripciones` — Listar inscripciones
- `POST /inscripciones` — Registrar inscripción

#### Ejemplo JSON para POST /inscripciones
```json
{
  "estudiante": "Ana Gómez",
  "cursoIds": [1, 2]
}
```

#### Respuesta de inscripción
```json
{
  "id": 1,
  "estudiante": "Ana Gómez",
  "fecha": "2026-05-25",
  "total": 30000,
  "cursos": [
    { "id": 1, "nombre": "Spring Boot Básico", "instructor": "Juan Pérez", "duracion": 20, "costo": 15000 },
    { "id": 2, "nombre": "Java Avanzado", "instructor": "María Ruiz", "duracion": 30, "costo": 15000 }
  ]
}
```

## Seguridad
- Acceso público a `/cursos/**`, `/inscripciones/**`, `/h2-console/**`
- CSRF deshabilitado
- Frames habilitados para H2 Console

## Ejecución con Docker

### Build JAR
```sh
mvn clean package
```

### Build imagen Docker
```sh
docker build -t sistema-inscripcion .
```

### Levantar con Docker Compose
```sh
docker-compose up
```

## Despliegue
Listo para despliegue en AWS EC2 y Oracle Cloud.

## Autor
- Proyecto generado automáticamente por GitHub Copilot
