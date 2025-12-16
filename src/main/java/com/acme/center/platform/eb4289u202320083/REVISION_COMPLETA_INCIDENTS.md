# Revisión Completa del Bounded Context `incidents`

## 📋 Estado Actual

### ✅ Lo que EXISTE (Domain Layer):

1. **`FailureReport`** (Aggregate Root) - ⚠️ Con errores lógicos
2. **`CreateFailureReportCommand`** - ⚠️ Con problemas
3. **`IncidentEvaluatedEvent`** - ⚠️ Con imports duplicados
4. **`FailureReportState`** enum - ⚠️ Falta `FLAGGED` y `ACCEPTED`

### ❌ Lo que NO EXISTE (Completamente vacío):

1. **Capa Application** - ❌ VACÍA
2. **Capa Infrastructure** - ❌ VACÍA
3. **Capa Interfaces** - ❌ VACÍA

---

## ❌ Problemas en Domain Layer

### 1. **FailureReportState enum - Faltan estados**

**Problema:** El enum solo tiene `PENDING`, `EVALUATED`, `RESOLVED`, `CLOSED`, pero según el caso del examen se necesitan:
- `FLAGGED` - Cuando está fuera de rango O excede threshold
- `ACCEPTED` - Cuando está dentro del rango

**Solución:** Agregar los estados faltantes al enum.

---

### 2. **FailureReport.evaluateAgainstFailureReport() - Lógica incorrecta**

**Problemas:**
- Línea 62: Usa `EVALUATED` en lugar de `FLAGGED`
- Línea 64: Usa `RESOLVED` en lugar de `ACCEPTED`
- Línea 69: Usa `CLOSED` en lugar de `ACCEPTED`
- La lógica no evalúa correctamente: debe verificar si excede threshold incluso si está dentro del rango

**Lógica correcta según el caso:**
```
Si (reportedImpactValue < minImpactValue OR reportedImpactValue > maxImpactValue) 
   O (reportedImpactValue > severityThreshold):
   → state = FLAGGED + emitir evento
Sino:
   → state = ACCEPTED (sin evento)
```

---

### 3. **CreateFailureReportCommand - Campo `state` innecesario**

**Problema:** 
- Línea 18: Tiene campo `state` que no debería estar
- Línea 35-36: Valida `state` innecesariamente
- El `state` se asigna automáticamente como `PENDING` en el constructor de `FailureReport`

**Solución:** Eliminar `state` del record y su validación.

---

### 4. **CreateFailureReportCommand - Validación de `resolvedAt`**

**Problema:**
- Línea 41: `resolvedAt.isBefore(reportedAt)` puede fallar si `resolvedAt` es null

**Solución:** Validar solo si `resolvedAt` no es null.

---

### 5. **Imports no usados**

**Archivos con imports no usados:**
- `IncidentEvaluatedEvent.java` - Import duplicado de `ApplicationEvent`
- `CreateFailureReportCommand.java` - Varios imports no usados

---

## ❌ Lo que FALTA Completamente

### 1. **Capa Application - COMPLETO** ❌

#### Domain Services (Interfaces):
- [ ] `FailureReportCommandService` (interface)
- [ ] `FailureReportQueryService` (interface) - opcional

#### Command Service Implementation:
- [ ] `FailureReportCommandServiceImpl`
  - [ ] Método `handle(CreateFailureReportCommand)`
  - [ ] Validar que no existan dos failure reports con mismo assetCode y failureType en el mismo día
  - [ ] Validar que reportedAt no sea mayor que fecha actual
  - [ ] Validar que resolvedAt (si existe) no sea anterior a reportedAt
  - [ ] Obtener RiskParameters vía ACL de `risks`
  - [ ] Evaluar el failure report contra los parámetros
  - [ ] Determinar estado inicial (FLAGGED o ACCEPTED)
  - [ ] Emitir evento `IncidentEvaluatedEvent` si corresponde
  - [ ] Guardar el failure report

#### Event Handler:
- [ ] `IncidentEvaluatedEventHandler`
  - [ ] Actualizar state del FailureReport a EVALUATED
  - [ ] Calcular porcentaje de exceso sobre severityThreshold
  - [ ] Determinar priority de EvacuationOrder basado en porcentaje
  - [ ] Crear EvacuationOrder vía ACL de `emergency` (solo interfaz por ahora)

#### Outbound Services (ACL consumido):
- [ ] `ExternalRiskParameterService` (interface)
- [ ] `ExternalRiskParameterServiceImpl` - usa `RisksContextFacade`
- [ ] `ExternalEmergencyService` (interface) - para `emergency`
- [ ] `ExternalEmergencyServiceImpl` - usa `EmergencyContextFacade` (solo interfaz por ahora)

---

### 2. **Capa Infrastructure - COMPLETO** ❌

- [ ] `FailureReportRepository` (interface JPA)
- [ ] Método custom: `existsByAssetCodeAndFailureTypeAndReportedAtBetween` o similar
- [ ] Método para validar duplicados por día (mismo assetCode + failureType en mismo día)

---

### 3. **Capa Interfaces - COMPLETO** ❌

#### REST Controller:
- [ ] `FailureReportsController`
  - [ ] POST `/api/v1/failure-reports` - Crear failure report
  - [ ] Documentación OpenAPI con `@Operation`, `@ApiResponse`, `@Tag`

#### DTOs (Resources):
- [ ] `CreateFailureReportResource` (DTO de entrada)
- [ ] `FailureReportResource` (DTO de salida)

#### Assemblers:
- [ ] `CreateFailureReportCommandFromResourceAssembler` (Resource → Command)
- [ ] `FailureReportResourceFromEntityAssembler` (Entity → Resource)

#### Exception Handlers (opcional pero recomendado):
- [ ] Excepciones de dominio:
  - [ ] `DuplicateFailureReportException`
  - [ ] `InvalidDateException`
- [ ] Global Exception Handler (opcional)

---

### 4. **ACL de Emergency (Solo Interfaz)** ⚠️

**Falta:**
- [ ] `EmergencyContextFacade` (interface) - en `emergency/interfaces/acl/`
  - [ ] Método para crear EvacuationOrder desde incidents

**Nota:** Solo crear la interfaz. La implementación se hará cuando se complete `emergency`.

---

## 📋 Checklist Completo

### Domain Layer:
- [x] Aggregate Root (`FailureReport`) - pero con errores lógicos
- [x] Command (`CreateFailureReportCommand`) - pero con problemas
- [x] Event (`IncidentEvaluatedEvent`) - pero con imports duplicados
- [x] Value Object (`FailureReportState`) - pero falta `FLAGGED` y `ACCEPTED`
- [ ] **Corregir todos los errores** ← PENDIENTE

### Application Layer:
- [ ] Domain Services (interfaces)
- [ ] Command Service Implementation
- [ ] Event Handler
- [ ] Outbound Services (ACL consumido)
- [ ] **Todo completo** ← PENDIENTE

### Infrastructure Layer:
- [ ] Repository
- [ ] **Completo** ← PENDIENTE

### Interfaces Layer:
- [ ] REST Controller
- [ ] DTOs
- [ ] Assemblers
- [ ] **Completo** ← PENDIENTE

### ACL (Emergency):
- [ ] Interface `EmergencyContextFacade` (solo interfaz)
- [ ] **Pendiente** ← PENDIENTE

---

## 🎯 Resumen de lo que Falta

### Errores a Corregir (Domain):
1. Agregar `FLAGGED` y `ACCEPTED` al enum
2. Corregir lógica de evaluación en `FailureReport`
3. Eliminar `state` de `CreateFailureReportCommand`
4. Corregir validación de `resolvedAt`
5. Limpiar imports no usados

### Capas Completas a Implementar:
1. **Application Layer** - Todo (command service, event handler, outbound services)
2. **Infrastructure Layer** - Repository
3. **Interfaces Layer** - Controller, DTOs, Assemblers
4. **ACL Emergency** - Solo interfaz

---

## 📊 Estado General

| Capa | Estado | Completitud |
|------|--------|-------------|
| Domain | ⚠️ Parcial | 60% (tiene errores) |
| Application | ❌ Vacía | 0% |
| Infrastructure | ❌ Vacía | 0% |
| Interfaces | ❌ Vacía | 0% |
| **TOTAL** | ❌ **Incompleto** | **~15%** |

---

## 🚨 Prioridades

### Fase 1: Corregir Domain (CRÍTICO)
1. Agregar estados al enum
2. Corregir lógica de evaluación
3. Corregir `CreateFailureReportCommand`
4. Limpiar imports

### Fase 2: Infrastructure
5. Crear Repository

### Fase 3: Application - Outbound Services
6. Crear `ExternalRiskParameterService`
7. Crear `ExternalEmergencyService` (solo interface)

### Fase 4: Application - Command Service
8. Crear `FailureReportCommandService` con toda la lógica

### Fase 5: Application - Event Handler
9. Crear `IncidentEvaluatedEventHandler` (parcial)

### Fase 6: Interfaces - REST
10. Crear DTOs, Assemblers y Controller

### Fase 7: ACL Emergency
11. Crear `EmergencyContextFacade` interface

