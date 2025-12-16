# Verificación de Requerimientos - CasoProfe

## ✅ Requerimientos CUMPLIDOS

### 1. **Classifications - Domain Layer** ✅

- ✅ **classificationId** (Long, Primary Key, Autogenerado) - Heredado de `AuditableAbstractAggregateRoot`
- ✅ **actionType** (String, obligatorio, no vacío) - Validado en constructor
- ✅ **legalType** (String, obligatorio, no vacío) - Validado en constructor
- ✅ **Poblado automático en ApplicationReady event** - Implementado en `ApplicationReadyEventHandler`
- ✅ **18 registros predefinidos** - Implementado en `ClassificationCommandServiceImpl`

### 2. **Claims - Domain Layer** ✅

- ✅ **claimId** (Long, Primary Key, Autogenerado) - Heredado de `AuditableAbstractAggregateRoot`
- ✅ **medicineId** (embedded type, UUID válido) - Implementado como `MedicineId` value object en shared
- ✅ **actionType** (String, obligatorio, no vacío) - Validado en constructor
- ✅ **legalType** (String, obligatorio, no vacío) - Validado en constructor
- ✅ **comments** (String, obligatorio, no vacío) - Validado en constructor
- ✅ **registeredAt** (Date, obligatorio, no nulo) - Validado en constructor
- ✅ **registeredAt no mayor que fecha actual** - Validado en constructor de `Claim`
- ✅ **No duplicados** (mismo medicineId, actionType, legalType) - Query creada `ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery`
- ✅ **Emitir ReviewRecordRegisteredEvent** - Implementado en constructor de `Claim` cuando corresponde
- ✅ **Auditoría** (createdAt, updatedAt) - Heredado de `AuditableAbstractAggregateRoot`

### 3. **Reviews - Domain Layer** ✅

- ✅ **reviewId** (Long, Primary Key, autogenerado) - Heredado de `AuditableAbstractAggregateRoot`
- ✅ **medicineId** (embedded type, UUID válido) - Implementado usando `MedicineId` de shared
- ✅ **reviewType** (ReviewType enumeration, no nulo) - Implementado como enum `ReviewType`
- ✅ **publishedAt** (Date, generado automáticamente) - Generado en constructor desde command
- ✅ **Auditoría** (createdAt, updatedAt) - Heredado de `AuditableAbstractAggregateRoot`

### 4. **ReviewType Enum** ✅

- ✅ **IMPORTANT** (Id: 0)
- ✅ **REGULATORY** (Id: 1)
- ✅ **URGENT** (Id: 2)

---

## ❌ Requerimientos FALTANTES

### 1. **Claims - Application Layer** ❌

- ❌ **ClaimCommandServiceImpl** - Falta implementar
  - Debe validar duplicados usando `ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery`
  - Debe lanzar `DuplicateClaimException` si existe duplicado
  - Debe crear el Claim y retornar el ID

- ❌ **ClaimQueryServiceImpl** - Falta implementar
  - Debe implementar `handle(GetClaimByIdQuery)`
  - Debe implementar `handle(ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery)`

- ❌ **ClaimRepository** - Falta crear
  - Debe extender `JpaRepository<Claim, Long>`
  - Debe tener método `existsByMedicineIdAndActionTypeAndLegalType`

### 2. **Claims - Infrastructure Layer** ❌

- ❌ **Repositorio JPA** - Falta crear `ClaimRepository`

### 3. **Claims - Interfaces Layer** ❌

- ❌ **ClaimsController** - Falta crear
  - Endpoint: `POST /api/v1/claims`
  - Debe recibir `CreateClaimResource` (DTO)
  - Debe convertir String medicineId a UUID válido
  - Debe retornar `ClaimResource` con status 201
  - **NO debe incluir atributos de auditoría en el response**

- ❌ **Resources (DTOs)** - Faltan crear
  - `CreateClaimResource` - Para recibir datos del request
  - `ClaimResource` - Para retornar en el response (sin auditoría)

- ❌ **Assemblers** - Faltan crear
  - `CreateClaimCommandFromResourceAssembler` - Convertir Resource → Command
  - `ClaimResourceFromEntityAssembler` - Convertir Entity → Resource (sin auditoría)

### 4. **Reviews - Application Layer** ❌

- ❌ **ReviewCommandServiceImpl** - Falta implementar
  - Debe crear Review y retornar ID

- ❌ **ReviewQueryServiceImpl** - Falta implementar
  - Debe implementar `handle(GetAllReviewsQuery)`

- ❌ **ReviewRecordRegisteredEventHandler** - **CRÍTICO - Falta crear**
  - Debe escuchar `ReviewRecordRegisteredEvent` desde Claims
  - Si `legalType` es "Prescription medications" → crear Review con `reviewType = URGENT`
  - Si `legalType` es "Specially controlled medications" → crear Review con `reviewType = REGULATORY`
  - Debe usar `CreateReviewCommand` para crear el Review

- ❌ **ReviewRepository** - Falta crear
  - Debe extender `JpaRepository<Review, Long>`

### 5. **Reviews - Infrastructure Layer** ❌

- ❌ **Repositorio JPA** - Falta crear `ReviewRepository`

### 6. **Reviews - Interfaces Layer** ❌

- ❌ **ReviewsController** - Falta crear
  - Endpoint: `GET /api/v1/reviews`
  - Debe retornar lista de `ReviewResource`
  - **NO debe incluir atributos de auditoría en el response**

- ❌ **Resources (DTOs)** - Faltan crear
  - `ReviewResource` - Para retornar en el response (sin auditoría)

- ❌ **Assemblers** - Falta crear
  - `ReviewResourceFromEntityAssembler` - Convertir Entity → Resource (sin auditoría)

### 7. **Anti-Corruption Layer (ACL)** ❌

- ❌ **ACL entre Claims y Reviews** - Falta implementar
  - Según el requerimiento: "se necesita un Anti-Corruption Layer (ACL) para que el bounded context que lo requiera, acceda a capacidades que exponga el otro bounded context"
  - **Nota**: Actualmente la comunicación es por eventos (ReviewRecordRegisteredEvent), pero el requerimiento menciona ACL explícitamente
  - **Pendiente de definir**: ¿Qué capacidades necesita exponer cada contexto?

### 8. **Validaciones Adicionales** ⚠️

- ⚠️ **Validación de duplicados en servicio** - La query existe pero falta usarla en el servicio
- ⚠️ **Conversión de UUID en endpoint** - El endpoint debe validar que el String sea UUID válido

---

## 📋 Resumen de Estado

### Domain Layer
- ✅ **Classifications**: Completo
- ✅ **Claims**: Completo
- ✅ **Reviews**: Completo

### Application Layer
- ✅ **Classifications**: Completo
- ❌ **Claims**: Falta implementar servicios
- ❌ **Reviews**: Falta implementar servicios y event handler

### Infrastructure Layer
- ✅ **Classifications**: Completo
- ❌ **Claims**: Falta repositorio
- ❌ **Reviews**: Falta repositorio

### Interfaces Layer
- ❌ **Claims**: Falta controller, resources, assemblers
- ❌ **Reviews**: Falta controller, resources, assemblers

### ACL
- ❌ **Falta definir e implementar** ACL entre Claims y Reviews

---

## 🎯 Prioridades de Implementación

### Alta Prioridad 🔴
1. **ReviewRecordRegisteredEventHandler** - Crítico para cumplir regla de negocio
2. **ClaimCommandServiceImpl** - Necesario para endpoint POST /api/v1/claims
3. **ReviewQueryServiceImpl** - Necesario para endpoint GET /api/v1/reviews
4. **Repositorios JPA** - Necesarios para persistencia

### Media Prioridad 🟡
5. **Controllers REST** - Endpoints requeridos
6. **Resources y Assemblers** - Para transformación de datos
7. **Validación de duplicados** - Regla de negocio importante

### Baja Prioridad 🟢
8. **ACL** - Pendiente de definir necesidades específicas

---

## 📝 Notas Importantes

1. **MedicineId**: Correctamente implementado en `shared` como identificador de negocio compartido ✅

2. **Event Handler**: El event handler debe estar en el bounded context de **Reviews**, no en Claims, ya que es Reviews quien debe reaccionar al evento.

3. **Auditoría**: Los atributos `createdAt` y `updatedAt` están correctamente implementados vía `AuditableAbstractAggregateRoot`, pero **NO deben aparecer en los responses** de los endpoints.

4. **UUID Validation**: El endpoint de Claims debe validar que el String recibido sea un UUID válido antes de crear el `MedicineId`.

5. **ReviewType Mapping**: 
   - "Prescription medications" → `ReviewType.URGENT`
   - "Specially controlled medications" → `ReviewType.REGULATORY`

