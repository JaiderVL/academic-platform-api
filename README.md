# 🎓 Academic Platform - Backend API

API REST para gestión académica desarrollada con Spring Boot y PostgreSQL.

## 📋 Descripción

Backend de sistema de gestión académica que permite administrar alumnos, materias y calificaciones mediante una API REST con arquitectura en capas.

### Características

- ✅ CRUD completo de Alumnos
- ✅ CRUD completo de Materias
- ✅ Registro y consulta de Notas
- ✅ Base de datos PostgreSQL con Docker
- ✅ Datos de prueba precargados

## 🛠️ Stack Tecnológico

- **Java**: 17
- **Spring Boot**: 3.5.4
- **Spring Data JPA**: Persistencia de datos
- **PostgreSQL**: 15
- **Maven**: Gestión de dependencias
- **Lombok**: 1.18.36
- **Docker**: Contenedorización

## 🚀 Instalación y Ejecución

### Prerrequisitos

- Docker Desktop instalado
- Docker Compose instalado
- Puertos 8080 y 5432 disponibles

### Pasos de instalación (4 comandos)

1. **Clonar el repositorio**

   ```bash
   git clone <tu-repositorio-backend>
   cd academic-platform-backend
   ```

2. **Crear archivo .env con las variables de entorno**

   ```bash
   copy .env.example .env
   ```

### Opción A: Despliegue con Docker (Todo el Backend)

1. **Levantar backend + DB**:

   ```bash
   docker-compose up --build
   ```

### Opción B: Ejecución Local (API local + DB en Docker)

1. **Levantar solo la base de datos**:

   ```bash
   docker-compose up -d db
   ```

2. **Ejecutar la API con Maven**:

   ```bash
   mvn spring-boot:run
   ```

## 📊 Datos de Prueba

El sistema viene precargado con datos de ejemplo mediante el script `db/init.sql`:

### Alumnos (3)

- **Juan Perez** - juan.perez@mail.com (Nacimiento: 2000-05-15)
- **Maria Gonzalez** - maria.gonzalez@mail.com (Nacimiento: 1999-08-22)
- **Carlos Rodriguez** - carlos.rodriguez@mail.com (Nacimiento: 2001-03-10)

### Materias (3)

- **Matemáticas** (MAT101) - 4 créditos
- **Programación** (PROG201) - 5 créditos
- **Base de Datos** (BD301) - 4 créditos

### Notas (5 registros)

Calificaciones distribuidas entre alumnos y materias con valores entre 3.5 y 5.0

### Restaurar desde dump

Si necesitas restaurar los datos manualmente:

```bash
docker exec -i academic-db psql -U postgres academic_db < db/datos_prueba.dump
```

## 🔌 API Endpoints

### Alumnos

| Método | Endpoint        | Descripción    |
| ------ | --------------- | -------------- |
| GET    | `/alumnos`      | Listar todos   |
| GET    | `/alumnos/{id}` | Obtener por ID |
| POST   | `/alumnos`      | Crear nuevo    |
| PUT    | `/alumnos/{id}` | Actualizar     |
| DELETE | `/alumnos/{id}` | Eliminar       |

### Materias

| Método | Endpoint         | Descripción    |
| ------ | ---------------- | -------------- |
| GET    | `/materias`      | Listar todas   |
| GET    | `/materias/{id}` | Obtener por ID |
| POST   | `/materias`      | Crear nueva    |
| PUT    | `/materias/{id}` | Actualizar     |
| DELETE | `/materias/{id}` | Eliminar       |

### Notas

| Método | Endpoint              | Descripción          |
| ------ | --------------------- | -------------------- |
| GET    | `/notas`              | Listar todas         |
| GET    | `/notas/{id}`         | Obtener por ID       |
| GET    | `/notas/alumno/{id}`  | Notas de un alumno   |
| GET    | `/notas/materia/{id}` | Notas de una materia |
| POST   | `/notas`              | Registrar nueva nota |
| DELETE | `/notas/{id}`         | Eliminar             |

## ⚙️ Variables de Entorno

Crear archivo `.env` basado en `.env.example`:

```env
# Base de datos
DB_URI=jdbc:postgresql://db:5432/academic_db
DB_USER=postgres
DB_PASSWORD=postgres

# Backend
SERVER_PORT=8080

# CORS (configurar según URL del frontend)
CORS_ORIGINS=http://localhost:3000

# PostgreSQL Container
POSTGRES_DB=academic_db
POSTGRES_USER=postgres
POSTGRES_PASSWORD=postgres
```

### Variables requeridas por Spring Boot

El backend utiliza estas variables en `application.yml`:

- `DB_URI`: URL de conexión JDBC a PostgreSQL
- `DB_USER`: Usuario de la base de datos
- `DB_PASSWORD`: Contraseña de la base de datos
- `CORS_ORIGINS`: Orígenes permitidos para CORS

## 👨‍💻 Autor

**Jaider Yesid Vergara Lopez**  
_Desarrollador Full Stack_

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/jaidervl)

---

_Desarrollado como prueba técnica._
