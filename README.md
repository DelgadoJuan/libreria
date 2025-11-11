# 📚 Sistema de Gestión de Librería

## 📖 Descripción del Proyecto

Este proyecto es un **CRUD (Create, Read, Update, Delete) simple** para la gestión de libros en una librería. Fue desarrollado con la **intención principal de aprender y aplicar la Arquitectura Hexagonal (también conocida como Arquitectura de Puertos y Adaptadores)**.

### 🎯 Objetivos del Proyecto

- Aprender los principios de la **Arquitectura Hexagonal**
- Entender la separación de responsabilidades entre capas
- Implementar **Puertos y Adaptadores** correctamente
- Practicar la **inversión de dependencias**
- Crear un código limpio, mantenible y testeable
- Aplicar buenas prácticas de desarrollo en Java con Spring Boot

---

## Arquitectura Hexagonal

### ¿Qué es la Arquitectura Hexagonal?

La **Arquitectura Hexagonal**, también conocida como **Arquitectura de Puertos y Adaptadores**, es un patrón arquitectónico creado por **Alistair Cockburn** que tiene como objetivo principal **aislar la lógica de negocio de los detalles técnicos** (bases de datos, frameworks, APIs externas, etc.).

### Principios Fundamentales

1. **Separación de Responsabilidades**: El dominio (lógica de negocio) no debe conocer nada sobre infraestructura.
2. **Inversión de Dependencias**: Las dependencias apuntan hacia adentro (hacia el dominio), no hacia afuera.
3. **Independencia de Frameworks**: El dominio no depende de Spring, JPA, o cualquier otro framework.
4. **Testabilidad**: La lógica de negocio puede ser testeada sin necesidad de bases de datos o servidores web.

### Componentes de la Arquitectura Hexagonal

#### 1. **Dominio (Domain Layer) - El Corazón**
- **Modelos de Dominio**: Entidades puras sin dependencias de frameworks
- **Reglas de Negocio**: Lógica que define cómo funciona el negocio
- **Puertos de Entrada (Input Ports)**: Interfaces que definen qué puede hacer la aplicación
- **Puertos de Salida (Output Ports)**: Interfaces que definen qué necesita la aplicación del exterior

#### 2. **Aplicación (Application Layer) - Casos de Uso**
- **Interactores (Use Cases)**: Implementan la lógica de los casos de uso
- **Orquestan** las operaciones del dominio
- **Implementan** los puertos de entrada

#### 3. **Infraestructura (Infrastructure Layer) - Adaptadores**
- **Adaptadores de Entrada**: Controladores REST, GraphQL, CLI, etc.
- **Adaptadores de Salida**: Repositorios JPA, servicios externos, etc.
- **Implementan** los puertos definidos en el dominio

## Estructura del Proyecto

```
libreria/
├── src/
│   ├── main/
│   │   ├── java/com/juan/libreria/
│   │   │   ├── domain/              # Capa de Dominio (Núcleo)
│   │   │   │   ├── model/           # Modelos de dominio puros
│   │   │   │   ├── port/
│   │   │   │   │   └── input/       # Puertos de entrada (Input Ports)
│   │   │   │   └── repository/      # Puertos de salida (Output Ports)
│   │   │   │
│   │   │   ├── usecase/             # Capa de Aplicación (Casos de Uso)
│   │   │   │   └── *.java           # Interactores que implementan los casos de uso
│   │   │   │
│   │   │   ├── infrastructure/      # Capa de Infraestructura (Adaptadores)
│   │   │   │   ├── web/             # Adaptadores de entrada (REST)
│   │   │   │   │   ├── controller/  # Controladores REST
│   │   │   │   │   ├── dto/         # Data Transfer Objects
│   │   │   │   │   ├── mapper/      # Mappers DTO ↔ Domain
│   │   │   │   │   └── exception/   # Manejo de excepciones
│   │   │   │   ├── database/        # Adaptadores de salida (Persistence)
│   │   │   │   │   ├── adapter/     # Adaptador de repositorio
│   │   │   │   │   ├── entity/      # Entidades JPA
│   │   │   │   │   ├── mapper/      # Mappers Entity ↔ Domain
│   │   │   │   │   └── repository/  # Repositorios JPA
│   │   │   │   └── config/          # Configuraciones
│   │   │   │
│   │   │   └── LibreriaApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.yaml     # Configuración de la aplicación
│   │       └── db/migration/        # Migraciones de Flyway
│   │
│   └── test/
│       └── java/com/juan/libreria/
│           ├── usecase/             # Tests de casos de uso
│           └── infrastructure/      # Tests de infraestructura
│               └── controller/      # Tests de controladores
│
├── docker-compose.example.yml       # Plantilla de Docker Compose
└── pom.xml                          # Configuración de Maven
```

---

## 🛠️ Tecnologías Utilizadas

### Framework y Lenguaje
- **Java 21**: Lenguaje de programación
- **Spring Boot 3.5.7**: Framework para aplicaciones Java
- **Spring Web**: Para crear APIs REST
- **Spring Data JPA**: Para acceso a datos con JPA

### Base de Datos
- **PostgreSQL**: Base de datos relacional
- **Flyway**: Herramienta de migración de base de datos

### Contenedores
- **Docker Compose**: Para levantar un contenedor PostgreSQL (opcional)

### Validación y Mapeo
- **Jakarta Validation**: Para validación de datos en DTOs
- **MapStruct**: Para mapeo automático entre objetos
- **Lombok**: Para reducir código boilerplate

### Documentación
- **SpringDoc OpenAPI (Swagger)**: Para documentación automática de la API

### Testing
- **JUnit 5**: Framework de testing
- **Mockito**: Framework para mocking en tests
- **Spring Boot Test**: Utilidades de testing de Spring Boot

---

## 🚀 Cómo Ejecutar el Proyecto

### Prerrequisitos

- **Java 21** o superior
- **Maven 3.6+**
- **PostgreSQL** instalado y ejecutándose (o Docker Compose)
- **Base de datos `libreria` creada** (si no usas Docker Compose)

### Opción 1: Usar Docker Compose (Recomendado)

Docker Compose permite ejecutar PostgreSQL en un contenedor sin necesidad de instalarlo localmente.

#### Configuración con Docker Compose

1. **Copiar el archivo de ejemplo**:
```bash
cp docker-compose.example.yml docker-compose.yml
```

2. **Editar `docker-compose.yml`** con tus credenciales personalizadas (opcional):
```yaml
services:
  postgres:
    environment:
      POSTGRES_USER: tu_usuario
      POSTGRES_PASSWORD: tu_contraseña
      POSTGRES_DB: libreria
```

3. **Iniciar PostgreSQL con Docker Compose**:
```bash
docker-compose up -d
```

4. **Verificar que el contenedor está corriendo**:
```bash
docker-compose ps
```

5. **Actualizar `application.yaml`** con las credenciales de `docker-compose.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/libreria
    username: libreria_postgres  # O el usuario que definiste
    password: libreria_postgres  # O la contraseña que definiste
```

6. **Detener PostgreSQL** (cuando termines):
```bash
docker-compose down
```

7. **Eliminar volúmenes y datos** (si quieres empezar de cero):
```bash
docker-compose down -v
```

#### Comandos Útiles de Docker Compose

```bash
# Iniciar los contenedores en segundo plano
docker-compose up -d

# Ver logs de los contenedores
docker-compose logs -f postgres

# Ver el estado de los contenedores
docker-compose ps

# Detener los contenedores
docker-compose stop

# Reiniciar los contenedores
docker-compose restart

# Detener y eliminar contenedores
docker-compose down

# Detener y eliminar contenedores y volúmenes (elimina los datos)
docker-compose down -v

# Construir e iniciar los contenedores
docker-compose up --build
```

#### Ventajas de usar Docker Compose

- ✅ No necesitas instalar PostgreSQL localmente
- ✅ Configuración rápida y sencilla
- ✅ Aislamiento del entorno de desarrollo
- ✅ Fácil de limpiar y reiniciar
- ✅ Consistente entre diferentes máquinas

### Opción 2: Instalar PostgreSQL Localmente

Si prefieres instalar PostgreSQL en tu máquina:

1. **Instalar PostgreSQL** en tu sistema operativo

2. **Crear la base de datos**:
```sql
CREATE DATABASE libreria;
```

3. **Configurar las credenciales en `application.yaml`**:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/libreria
    username: tu_usuario
    password: tu_contraseña
```

### Ejecutar la Aplicación

1. **Clonar el repositorio** (si aplica)

2. **Ejecutar con Maven**:
```bash
mvn spring-boot:run
```

3. **O compilar y ejecutar**:
```bash
mvn clean package
java -jar target/libreria-0.0.1-SNAPSHOT.jar
```

4. **La aplicación estará disponible en**: `http://localhost:8080`

### Notas Importantes

- Si usas **Docker Compose**, asegúrate de que el contenedor de PostgreSQL esté corriendo antes de iniciar la aplicación
- Usa `docker-compose.example.yml` como plantilla para crear tu `docker-compose.yml` personalizado
- Los datos de PostgreSQL se persisten en un volumen de Docker, por lo que no se perderán al detener el contenedor

---

## 📚 Documentación con Swagger

La API está documentada automáticamente con **Swagger/OpenAPI**. Puedes acceder a la documentación interactiva en:

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **API Docs (JSON)**: `http://localhost:8080/api-docs`

### Características de la Documentación

- Descripción de cada endpoint
- Esquemas de request y response
- Ejemplos de uso
- Códigos de respuesta posibles
- Validaciones requeridas

---

## 🧪 Testing

### Estructura de Tests

Los tests están organizados siguiendo la misma estructura que el código de producción:

```
src/test/java/com/juan/libreria/
├── usecase/                    # Tests de casos de uso
│   ├── SaveBookInteractorTest.java
│   ├── FindBookInteractorTest.java
│   ├── FindAllBookInteractorTest.java
│   ├── UpdateBookInteractorTest.java
│   └── DeleteBookInteractorTest.java
│
└── infrastructure/             # Tests de infraestructura
    └── controller/
        └── BookControllerTest.java
```

### Ejecutar Tests

```bash
# Ejecutar todos los tests
mvn test

# Ejecutar tests con cobertura
mvn test jacoco:report
```

## 📚 Referencias

- [Arquitectura Hexagonal - Alistair Cockburn](https://alistair.cockburn.us/hexagonal-architecture/)
- [Clean Architecture - Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
