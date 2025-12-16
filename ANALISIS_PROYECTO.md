# Análisis del Proyecto Learning Center Platform

## 📋 Resumen Ejecutivo

**Learning Center Platform** es una aplicación Spring Boot que implementa una plataforma de aprendizaje en línea siguiendo principios de **Domain-Driven Design (DDD)** con arquitectura de **Bounded Contexts**. El proyecto demuestra buenas prácticas de desarrollo con Java, Spring Boot, Spring Data JPA, y MySQL.

---

## 🎯 Funcionalidades Principales

### 1. **Contexto de Perfiles (Profiles Context)**
- ✅ Crear perfiles de usuario
- ✅ Obtener perfil por ID
- ✅ Obtener todos los perfiles
- ✅ **Anti-Corruption Layer (ACL)**: Expone servicios para otros contextos
  - Crear perfil y retornar ID
  - Obtener ID de perfil por email

### 2. **Contexto de Aprendizaje (Learning Context)**
- ✅ Gestión de cursos (CRUD completo)
- ✅ Gestión de rutas de aprendizaje (Learning Paths)
- ✅ Gestión de estudiantes
- ✅ Gestión de inscripciones (Enrollments)
  - Solicitar inscripción
  - Confirmar/Rechazar/Cancelar inscripciones
  - Completar tutoriales
- ✅ **Anti-Corruption Layer**: Consume servicios del contexto de Perfiles
- ✅ **Eventos de dominio**: TutorialCompletedEvent para actualizar métricas

### 3. **Contexto IAM (Identity and Access Management)**
- ✅ Registro de usuarios (Sign Up)
- ✅ Autenticación (Sign In)
- ✅ Autorización basada en JWT (JSON Web Tokens)
- ✅ Gestión de roles (Admin, Instructor, Student)
- ✅ Hash de contraseñas con BCrypt
- ✅ Filtro de autorización en el pipeline de Spring Security
- ✅ **Anti-Corruption Layer**: Expone servicios para otros contextos

---

## 🏗️ Arquitectura y Estructura

### Arquitectura General

El proyecto sigue una **arquitectura hexagonal (puertos y adaptadores)** combinada con **Domain-Driven Design**:

```
┌─────────────────────────────────────────────────────────┐
│                    INTERFACES LAYER                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │   REST API   │  │      ACL     │  │  Transform   │  │
│  │ Controllers  │  │   Facades    │  │  Assemblers  │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
└─────────────────────────────────────────────────────────┘
                        ↓
┌─────────────────────────────────────────────────────────┐
│                  APPLICATION LAYER                       │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │   Commands   │  │    Queries    │  │   Events     │  │
│  │   Services   │  │   Services    │  │  Handlers    │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
│  ┌────────────────────────────────────────────────────┐  │
│  │         Outbound Services (ACL)                    │  │
│  └────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
                        ↓
┌─────────────────────────────────────────────────────────┐
│                    DOMAIN LAYER                          │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │  Aggregates  │  │   Entities   │  │ Value Objects│  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │   Commands   │  │    Queries   │  │    Events    │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
│  ┌────────────────────────────────────────────────────┐  │
│  │         Domain Services (Interfaces)               │  │
│  └────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
                        ↓
┌─────────────────────────────────────────────────────────┐
│                INFRASTRUCTURE LAYER                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │  Persistence │  │  Security    │  │  External    │  │
│  │   (JPA/Repo) │  │  (JWT/BCrypt)│  │   Services   │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
└─────────────────────────────────────────────────────────┘
```

### Estructura de Paquetes por Bounded Context

Cada bounded context sigue la misma estructura:

```
{context}/
├── application/
│   ├── acl/                    # Anti-Corruption Layer (solo si expone)
│   └── internal/
│       ├── commandservices/     # Implementaciones de comandos
│       ├── queryservices/        # Implementaciones de queries
│       ├── eventhandlers/        # Manejadores de eventos
│       └── outboundservices/    # Servicios externos (ACL consumido)
├── domain/
│   ├── model/
│   │   ├── aggregates/          # Aggregate Roots
│   │   ├── entities/            # Entidades de dominio
│   │   ├── valueobjects/        # Value Objects
│   │   ├── commands/            # Command objects (records)
│   │   ├── queries/             # Query objects (records)
│   │   └── events/              # Domain events
│   ├── exceptions/              # Excepciones de dominio
│   └── services/                # Interfaces de servicios de dominio
├── infrastructure/
│   ├── persistence/
│   │   └── jpa/
│   │       └── repositories/    # Repositorios JPA
│   ├── authorization/           # (Solo IAM)
│   ├── hashing/                 # (Solo IAM)
│   └── tokens/                  # (Solo IAM)
└── interfaces/
    ├── rest/
    │   ├── {Entity}Controller.java
    │   ├── resources/            # DTOs de REST
    │   └── transform/            # Assemblers (DTO ↔ Domain)
    └── acl/                      # Facades para ACL
```

### Contexto Compartido (Shared)

```
shared/
├── domain/
│   └── model/
│       ├── aggregates/
│       │   └── AuditableAbstractAggregateRoot.java
│       └── entities/
│           └── AuditableModel.java
├── infrastructure/
│   ├── persistence/
│   │   ├── jpa/
│   │   │   └── configuration/
│   │   │       └── strategy/
│   │   │           └── SnakeCaseWithPluralizedTablePhysicalNamingStrategy.java
│   │   └── flyway/
│   │       └── FlywayConfiguration.java
│   └── documentation/
│       └── openapi/
│           └── configuration/
│               └── OpenApiConfiguration.java
└── interfaces/
    └── rest/
        └── resources/
            └── MessageResource.java
```

---

## 🎨 Patrones de Diseño Implementados

### 1. **Domain-Driven Design (DDD)**

#### **Bounded Contexts**
- **Profiles**: Gestión de perfiles de usuario
- **Learning**: Gestión de cursos, estudiantes e inscripciones
- **IAM**: Autenticación y autorización

#### **Aggregate Roots**
- `Profile` (Profiles)
- `User` (IAM)
- `Course`, `Student`, `Enrollment` (Learning)

#### **Value Objects**
- `EmailAddress`, `PersonName`, `StreetAddress` (Profiles)
- `AcmeStudentRecordId`, `ProfileId`, `TutorialId` (Learning)
- `LearningPath`, `ProgressRecord`, `EnrollmentStatus` (Learning)
- `Roles` (IAM)

#### **Entities**
- `Role` (IAM)
- `LearningPathItem`, `ProgressRecordItem` (Learning)

#### **Domain Events**
- `TutorialCompletedEvent` → Actualiza métricas del estudiante

### 2. **CQRS (Command Query Responsibility Segregation)**

**Separación clara entre comandos y queries:**

```java
// Domain Layer - Interfaces
public interface CourseCommandService {
    Long handle(CreateCourseCommand command);
    Optional<Course> handle(UpdateCourseCommand command);
    void handle(DeleteCourseCommand command);
}

public interface CourseQueryService {
    Optional<Course> handle(GetCourseByIdQuery query);
    List<Course> handle(GetAllCoursesQuery query);
}
```

**Implementación en Application Layer:**
- `CourseCommandServiceImpl` → Maneja escrituras
- `CourseQueryServiceImpl` → Maneja lecturas

### 3. **Anti-Corruption Layer (ACL)**

**Patrón para comunicación entre bounded contexts:**

**Ejemplo: Profiles Context expone servicios:**
```java
// interfaces/acl/ProfilesContextFacade.java
public interface ProfilesContextFacade {
    Long createProfile(...);
    Long fetchProfileIdByEmail(String email);
}

// application/acl/ProfilesContextFacadeImpl.java
@Service
public class ProfilesContextFacadeImpl implements ProfilesContextFacade {
    // Implementación usando servicios internos
}
```

**Learning Context consume servicios:**
```java
// application/outboundservices/acl/ExternalProfileService.java
public interface ExternalProfileService {
    Long createProfile(...);
    Long fetchProfileIdByEmail(String email);
}
```

### 4. **Assembler Pattern (Transform Pattern)**

**Conversión entre capas:**
```java
// Resource → Command
SignInCommandFromResourceAssembler.toCommandFromResource(resource)

// Entity → Resource
UserResourceFromEntityAssembler.toResourceFromEntity(entity)
```

### 5. **Repository Pattern**

```java
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
}
```

### 6. **Service Layer Pattern**

- **Domain Services**: Interfaces en `domain/services/`
- **Application Services**: Implementaciones en `application/internal/`

### 7. **Event-Driven Architecture**

```java
// Domain Event
public class TutorialCompletedEvent extends ApplicationEvent {
    private final Long enrollmentId;
    private final TutorialId tutorialId;
}

// Event Handler
@EventListener
public void on(TutorialCompletedEvent event) {
    // Actualizar métricas del estudiante
}
```

### 8. **Strategy Pattern**

**Naming Strategy personalizado:**
```java
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy 
    implements PhysicalNamingStrategy {
    // Convierte: User → users, Course → courses
}
```

---

## 💻 Tecnologías y Dependencias

### Stack Tecnológico

| Categoría | Tecnología | Versión/Uso |
|-----------|-----------|-------------|
| **Framework** | Spring Boot | 3.5.0 |
| **Lenguaje** | Java | 24 |
| **Base de Datos** | MySQL | Connector J |
| **ORM** | Spring Data JPA / Hibernate | Incluido en Spring Boot |
| **Validación** | Jakarta Validation | Incluido |
| **Seguridad** | Spring Security | Incluido |
| **JWT** | jjwt | 0.12.6 |
| **Documentación** | SpringDoc OpenAPI | 2.8.8 |
| **Migraciones** | Flyway | Incluido |
| **Utilidades** | Lombok | Incluido |
| **Pluralización** | Pluralize | 1.0.0 |

### Configuraciones Clave

#### **application.properties**
```properties
# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.naming.physical-strategy=com.acme.center.platform.shared.infrastructure.persistence.jpa.configuration.strategy.SnakeCaseWithPluralizedTablePhysicalNamingStrategy

# JWT
authorization.jwt.secret=WriteHereYourSecretStringForTokenSigningCredentials
authorization.jwt.expiration.days=7

# Flyway
spring.flyway.enabled=false
```

#### **Docker**
- Dockerfile para contenedorización
- docker-compose.yml para orquestación

---

## 🔐 Seguridad

### Implementación de Seguridad

1. **Spring Security Configuration**
   - Filtro de autorización Bearer Token
   - Configuración CORS
   - Deshabilitación CSRF (stateless)
   - Session management: STATELESS

2. **JWT (JSON Web Tokens)**
   - Generación de tokens
   - Validación de tokens
   - Extracción de username del token

3. **Password Hashing**
   - BCrypt para hash de contraseñas
   - Verificación de contraseñas

4. **Roles y Permisos**
   - Admin, Instructor, Student
   - Asignación de roles en sign-up
   - Validación en endpoints

### Endpoints Públicos
```java
.requestMatchers(
    "/api/v1/authentication/**",
    "/v3/api-docs/**",
    "/swagger-ui/**"
).permitAll()
```

---

## 📚 Documentación API

### OpenAPI / Swagger

- **Configuración**: `OpenApiConfiguration.java`
- **Endpoints documentados**: Todos los controllers usan anotaciones `@Operation`, `@ApiResponse`
- **Autenticación JWT**: Configurada en OpenAPI con `bearerAuth`
- **URL**: `/swagger-ui.html` o `/swagger-ui/index.html`

---

## 🗄️ Persistencia

### Estrategias de Persistencia

1. **JPA/Hibernate**
   - Entidades con `@Entity`
   - Value Objects con `@Embeddable` y `@Embedded`
   - Repositorios extendiendo `JpaRepository`

2. **Naming Strategy Personalizado**
   - Tablas en plural: `users`, `courses`, `enrollments`
   - Nombres en snake_case: `user_id`, `created_at`

3. **Auditoría**
   - `AuditableAbstractAggregateRoot`: Base para agregados
   - Campos: `id`, `createdAt`, `updatedAt`
   - `@EnableJpaAuditing` en la aplicación principal

4. **Flyway**
   - Migraciones SQL en `resources/db/migration/`
   - Actualmente deshabilitado (`spring.flyway.enabled=false`)

---

## 🔄 Flujo de Datos

### Flujo Típico de un Request

```
1. HTTP Request → Controller
2. Controller → Assembler (Resource → Command/Query)
3. Controller → Service (Command/Query Service)
4. Service → Repository
5. Repository → Database
6. Database → Repository → Entity
7. Entity → Service → Optional<Entity>
8. Service → Controller
9. Controller → Assembler (Entity → Resource)
10. Resource → HTTP Response
```

### Ejemplo: Crear un Curso

```java
// 1. Controller recibe CreateCourseResource
@PostMapping
public ResponseEntity<CourseResource> createCourse(
    @RequestBody CreateCourseResource resource) {
    
    // 2. Assembler convierte Resource → Command
    var command = CreateCourseCommandFromResourceAssembler
        .toCommandFromResource(resource);
    
    // 3. Service maneja el comando
    var courseId = courseCommandService.handle(command);
    
    // 4. Query para obtener el curso creado
    var query = new GetCourseByIdQuery(courseId);
    var course = courseQueryService.handle(query);
    
    // 5. Assembler convierte Entity → Resource
    var resource = CourseResourceFromEntityAssembler
        .toResourceFromEntity(course.get());
    
    // 6. Retorna Resource
    return ResponseEntity.ok(resource);
}
```

---

## 📝 Convenciones de Código

### Nomenclatura

- **Aggregates**: `User`, `Course`, `Profile`
- **Entities**: `Role`, `LearningPathItem`
- **Value Objects**: `EmailAddress`, `PersonName`, `TutorialId`
- **Commands**: `CreateCourseCommand`, `SignUpCommand`
- **Queries**: `GetCourseByIdQuery`, `GetAllUsersQuery`
- **Services**: `UserCommandService`, `CourseQueryService`
- **Controllers**: `AuthenticationController`, `CoursesController`
- **Resources (DTOs)**: `UserResource`, `SignInResource`
- **Assemblers**: `UserResourceFromEntityAssembler`

### Estructura de Records (Java Records)

```java
// Commands y Queries como records
public record CreateCourseCommand(String title, String description) {
    // Validación en constructor compacto
    public CreateCourseCommand {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title cannot be null or blank");
        }
    }
}
```

### Value Objects como Records

```java
@Embeddable
public record EmailAddress(@Email String address) {
    public EmailAddress() {
        this(null);
    }
}
```

---

## 🎯 Puntos Clave para Replicar el Proyecto

### 1. **Estructura de Paquetes**

✅ **Mantener la estructura por bounded context:**
```
{context}/
├── application/
├── domain/
├── infrastructure/
└── interfaces/
```

✅ **Separar claramente:**
- Commands vs Queries (CQRS)
- Domain vs Application services
- Resources (DTOs) vs Domain models

### 2. **Domain-Driven Design**

✅ **Identificar bounded contexts** según el dominio de negocio

✅ **Definir agregados claros:**
- Un agregado = una transacción
- Proteger invariantes del dominio

✅ **Usar Value Objects:**
- Para conceptos que no tienen identidad
- Para encapsular validaciones
- Para mejorar la expresividad del código

✅ **Separar Commands y Queries:**
- Commands: Modifican estado
- Queries: Solo lectura

### 3. **Anti-Corruption Layer (ACL)**

✅ **Cuando un contexto necesita comunicarse con otro:**
1. El contexto que expone: Crea `{Context}Facade` en `interfaces/acl/`
2. El contexto que consume: Crea `External{Context}Service` en `application/outboundservices/acl/`
3. Implementar el facade en `application/acl/`
4. Inyectar el facade donde se necesite

### 4. **Assemblers/Transformers**

✅ **Siempre convertir entre capas:**
- Resource → Command/Query (en controllers)
- Entity → Resource (en controllers)
- Nunca exponer entidades directamente

### 5. **Repositorios**

✅ **Interfaces en `infrastructure/persistence/jpa/repositories/`**
✅ **Extender `JpaRepository<Entity, ID>`**
✅ **Métodos de consulta con convención de nombres de Spring Data**

### 6. **Validación**

✅ **Validación en Value Objects y Commands**
✅ **Usar anotaciones Jakarta Validation (`@Email`, `@NotBlank`, etc.)**
✅ **Validación de negocio en constructores de records**

### 7. **Eventos de Dominio**

✅ **Usar `AbstractAggregateRoot` para eventos**
✅ **Registrar eventos con `registerEvent()`**
✅ **Manejadores con `@EventListener`**

### 8. **Seguridad**

✅ **Configurar Spring Security con JWT**
✅ **Filtro personalizado para Bearer tokens**
✅ **Separar endpoints públicos de privados**
✅ **Hash de contraseñas con BCrypt**

### 9. **Documentación**

✅ **Anotar controllers con OpenAPI:**
- `@Operation` para descripción
- `@ApiResponse` para respuestas
- `@Tag` para agrupación

### 10. **Configuración**

✅ **Properties por perfil** (dev, prod)
✅ **Naming strategy personalizado** si se requiere
✅ **Auditoría JPA** para timestamps automáticos

### 11. **Testing**

⚠️ **Nota**: El proyecto actual tiene estructura básica de tests, pero se recomienda:
- Tests unitarios para servicios
- Tests de integración para repositorios
- Tests de API para controllers

### 12. **Manejo de Errores**

✅ **Excepciones de dominio** en `domain/exceptions/`
✅ **Manejo centralizado** (considerar `@ControllerAdvice`)

---

## ⚠️ Consideraciones Importantes

### Fortalezas del Proyecto

1. ✅ **Arquitectura clara y bien organizada**
2. ✅ **Separación de responsabilidades**
3. ✅ **Uso correcto de DDD y CQRS**
4. ✅ **ACL bien implementado**
5. ✅ **Documentación API con OpenAPI**
6. ✅ **Seguridad con JWT**

### Áreas de Mejora Potenciales

1. ⚠️ **Manejo de errores**: Podría beneficiarse de un `@ControllerAdvice` global
2. ⚠️ **Validación**: Algunas validaciones podrían estar en el dominio
3. ⚠️ **Tests**: Estructura de tests podría expandirse
4. ⚠️ **Logging**: Considerar logging estructurado
5. ⚠️ **Transacciones**: Revisar `@Transactional` en servicios
6. ⚠️ **Flyway**: Actualmente deshabilitado, considerar habilitarlo

---

## 📦 Dependencias Maven Clave

```xml
<!-- Spring Boot -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>

<!-- JWT -->
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.12.6</version>
</dependency>

<!-- OpenAPI -->
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.8.8</version>
</dependency>

<!-- MySQL -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
</dependency>

<!-- Lombok -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
</dependency>
```

---

## 🚀 Pasos para Replicar

1. **Crear estructura base de Spring Boot**
2. **Definir bounded contexts** según el dominio
3. **Crear estructura de paquetes** para cada contexto
4. **Implementar agregados y value objects**
5. **Crear interfaces de servicios** (Command/Query)
6. **Implementar servicios** en application layer
7. **Crear repositorios JPA**
8. **Implementar controllers y assemblers**
9. **Configurar seguridad** (si aplica)
10. **Configurar OpenAPI**
11. **Implementar ACL** si hay comunicación entre contextos
12. **Configurar base de datos y migraciones**

---

## 📖 Referencias

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Domain-Driven Design](https://domainlanguage.com/ddd/)
- [CQRS Pattern](https://martinfowler.com/bliki/CQRS.html)
- [Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/)
- [Spring Security](https://spring.io/projects/spring-security)

---

**Fecha de Análisis**: 2024
**Versión del Proyecto**: 0.0.1-SNAPSHOT
**Spring Boot Version**: 3.5.0
**Java Version**: 24

