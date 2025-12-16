# Estado Actual del Bounded Context Claims

## ✅ COMPLETADO

### Domain Layer ✅
- ✅ **Claim** aggregate root con todas las reglas de negocio
- ✅ **Classification** aggregate (aunque debería estar en classifications context)
- ✅ **CreateClaimCommand** con validaciones
- ✅ **GetClaimByIdQuery** y **ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery**
- ✅ **ReviewRecordRegisteredEvent** - Evento de dominio
- ✅ **DuplicateClaimException** - Excepción de dominio
- ✅ **ClaimCommandService** y **ClaimQueryService** interfaces

### Application Layer ✅
- ✅ **ClaimCommandServiceImpl** - Implementado con:
  - Validación de Classification (usando ACL)
  - Validación de duplicados
  - Creación de Claim
  - Retorna ID
- ✅ **ClaimQueryServiceImpl** - Implementado con:
  - GetClaimByIdQuery
  - ExistsClaimByMedicineIdAndActionTypeAndLegalTypeQuery
- ✅ **ExternalClassificationService** - ACL para validar classifications

### Infrastructure Layer ✅
- ✅ **ClaimRepository** - Repositorio JPA con método para validar duplicados

---

## ❌ FALTANTE para cumplir el requerimiento

### Interfaces Layer (REST API) ❌

Para cumplir con el endpoint **POST /api/v1/claims**, falta:

#### 1. **ClaimsController** ❌
- Endpoint: `POST /api/v1/claims`
- Debe recibir `CreateClaimResource`
- Debe retornar `ClaimResource` con status 201
- **NO debe incluir atributos de auditoría** (createdAt, updatedAt)

#### 2. **Resources (DTOs)** ❌
- ❌ **CreateClaimResource** - Para recibir datos del request
  - medicineId (String - UUID)
  - actionType (String)
  - legalType (String)
  - comments (String)
  - registeredAt (Date o String con formato fecha)
  
- ❌ **ClaimResource** - Para retornar en el response
  - claimId (Long) - **NO createdAt, updatedAt**
  - medicineId (String)
  - actionType (String)
  - legalType (String)
  - comments (String)
  - registeredAt (Date o String)

#### 3. **Assemblers** ❌
- ❌ **CreateClaimCommandFromResourceAssembler**
  - Convierte `CreateClaimResource` → `CreateClaimCommand`
  - Debe validar que medicineId sea UUID válido
  
- ❌ **ClaimResourceFromEntityAssembler**
  - Convierte `Claim` → `ClaimResource`
  - **NO incluir createdAt ni updatedAt**

---

## 📋 Resumen: ¿Qué falta para cumplir el caso?

### Para el endpoint POST /api/v1/claims:

1. ✅ **Domain Layer** - Completo
2. ✅ **Application Layer** - Completo
3. ✅ **Infrastructure Layer** - Completo
4. ❌ **Interfaces Layer** - **FALTA TODO**
   - Controller
   - Resources (DTOs)
   - Assemblers

### Estructura que falta crear:

```
claims/
└── interfaces/
    └── rest/
        ├── ClaimsController.java ❌
        ├── resources/
        │   ├── CreateClaimResource.java ❌
        │   └── ClaimResource.java ❌
        └── transform/
            ├── CreateClaimCommandFromResourceAssembler.java ❌
            └── ClaimResourceFromEntityAssembler.java ❌
```

---

## 🎯 Próximos Pasos

Para completar el bounded context Claims y cumplir con el requerimiento del endpoint POST /api/v1/claims, se necesita:

1. **Crear Resources (DTOs)**
   - `CreateClaimResource` - Request DTO
   - `ClaimResource` - Response DTO (sin auditoría)

2. **Crear Assemblers**
   - `CreateClaimCommandFromResourceAssembler` - Resource → Command
   - `ClaimResourceFromEntityAssembler` - Entity → Resource

3. **Crear Controller**
   - `ClaimsController` - POST /api/v1/claims
   - Usar assemblers para transformación
   - Retornar status 201 con ClaimResource

---

## ✅ Lo que SÍ está listo

- Toda la lógica de negocio está implementada
- Validaciones de dominio funcionando
- ACL para validar classifications
- Validación de duplicados
- Emisión de eventos de dominio
- Persistencia configurada

**Solo falta la capa de interfaces REST para exponer el endpoint.**

