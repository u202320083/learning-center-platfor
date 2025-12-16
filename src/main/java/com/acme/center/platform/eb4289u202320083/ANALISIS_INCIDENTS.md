# Análisis Completo del Bounded Context `incidents`

## 📋 Resumen

Análisis del bounded context `incidents` para identificar qué falta según los requisitos del examen, siguiendo el orden de dependencias que el usuario especificó.

---

## ❌ Errores de Compilación (CRÍTICO - Debe corregirse primero)

### 1. **FailureReport.java - Errores Múltiples**

#### Error 1: Estados `FLAGGED` y `ACCEPTED` no existen
**Líneas 62, 64, 70:**
```java
this.state = FailureReportState.FLAGGED;  // ❌ No existe
this.state = FailureReportState.ACCEPTED;  // ❌ No existe
```

**Problema:** El enum `FailureReportState` solo tiene: `PENDING`, `EVALUATED`, `RESOLVED`, `CLOSED`

**Solución:** Según el examen, cuando se evalúa un failure report:
- Si está fuera de rango O excede threshold → debe ser `FLAGGED` (pero no existe)
- Si está dentro del rango → debe ser `ACCEPTED` (pero no existe)

**Opciones:**
- **Opción A:** Agregar `FLAGGED` y `ACCEPTED` al enum
- **Opción B:** Usar `PENDING` en lugar de `FLAGGED` y `ACCEPTED` (pero esto no cumple con el caso)

**Recomendación:** Agregar los estados al enum según el caso del examen.

#### Error 2: Variable `inspectedAt` no existe
**Línea 68:**
```java
this.registerEvent(new IncidentEvaluatedEvent(..., inspectedAt));  // ❌ inspectedAt no existe
```

**Solución:** Debe ser `reportedAt`

#### Error 3: Variable `vehicleCode` no existe
**Línea 80:**
```java
return vehicleCode.vehicleCode();  // ❌ vehicleCode no existe
```

**Solución:** Debe ser `assetCode.assetCode()`

#### Error 4: Método `registerEvent` con firma incorrecta
**Línea 67:**
```java
this.registerEvent(new IncidentEvaluatedEvent(...));  // ❌ Firma incorrecta
```

**Problema:** `IncidentEvaluatedEvent` extiende `ApplicationEvent`, pero `registerEvent` espera un tipo genérico.

**Solución:** Usar `super.registerEvent()` o el método correcto del aggregate root.

#### Error 5: Firma del constructor de `IncidentEvaluatedEvent` no coincide
**Línea 67-68:** El constructor usado tiene parámetros diferentes a los que acepta el constructor real.

**Solución:** Corregir la llamada al constructor para que coincida con la firma real.

---

### 2. **IncidentEvaluatedEvent.java - Problemas**

#### Error 1: Import duplicado
**Líneas 5 y 8:**
```java
import org.springframework.context.ApplicationEvent;  // Duplicado
```

**Solución:** Eliminar uno de los imports.

#### Error 2: Import no usado
**Línea 3:** `FailureReportState` importado pero no usado.

**Solución:** Eliminar import no usado.

#### Error 3: Firma del constructor
El constructor actual no coincide con el uso en `FailureReport`. Necesita incluir todos los parámetros que se están pasando.

---

### 3. **CreateFailureReportCommand.java - Problemas**

#### Error 1: Validación de `state` innecesaria
**Línea 18, 35-36:**
```java
String state,  // ❌ No debería estar en el command
if(state == null || state.isBlank()) {  // ❌ Validación innecesaria
```

**Problema:** El `state` se asigna automáticamente en el constructor de `FailureReport` como `PENDING`. No debería venir en el command.

**Solución:** Eliminar `state` del record y su validación.

#### Error 2: Validación de `resolvedAt` puede fallar
**Línea 41:**
```java
if (resolvedAt.isBefore(reportedAt)) {  // ❌ Puede fallar si resolvedAt es null
```

**Problema:** `resolvedAt` es opcional (puede ser null), pero se valida sin verificar null primero.

**Solución:** Validar solo si `resolvedAt` no es null.

#### Error 3: Imports no usados
Varios imports no se usan (Column, EnumType, Enumerated, LocalDate, FailureReportState, AssetCode).

**Solución:** Eliminar imports no usados.

---

## ❌ Lo que FALTA Completamente

### 1. **Capa Application - COMPLETO** ❌

**Faltan:**

#### Command Service:
- [ ] `FailureReportCommandService` (interface)
- [ ] `FailureReportCommandServiceImpl` con método `handle(CreateFailureReportCommand)`
- [ ] Lógica para:
  - [ ] Validar que no existan dos failure reports con mismo assetCode y failureType en el mismo día
  - [ ] Validar que reportedAt no sea mayor que fecha actual
  - [ ] Validar que resolvedAt (si existe) no sea anterior a reportedAt
  - [ ] Obtener RiskParameters vía ACL de `risks`
  - [ ] Evaluar el failure report contra los parámetros
  - [ ] Determinar estado inicial (FLAGGED o ACCEPTED)
  - [ ] Emitir evento `IncidentEvaluatedEvent` si corresponde
  - [ ] Guardar el failure report

#### Query Service (si se necesita):
- [ ] `FailureReportQueryService` (interface) - opcional, no se requiere en el examen

#### Event Handler:
- [ ] `IncidentEvaluatedEventHandler` con lógica para:
  - [ ] Actualizar state del FailureReport a EVALUATED
  - [ ] Calcular porcentaje de exceso sobre severityThreshold
  - [ ] Determinar priority de EvacuationOrder basado en porcentaje
  - [ ] Crear EvacuationOrder vía ACL de `emergency` (solo interfaz por ahora)

#### Outbound Service (ACL consumido):
- [ ] `ExternalRiskParameterService` (interface) - para consumir ACL de `risks`
- [ ] `ExternalRiskParameterServiceImpl` - implementación que usa `RisksContextFacade`

#### Outbound Service (ACL consumido - emergency):
- [ ] `ExternalEmergencyService` (interface) - para consumir ACL de `emergency`
- [ ] `ExternalEmergencyServiceImpl` - implementación que usa `EmergencyContextFacade` (solo interfaz por ahora)

---

### 2. **Capa Infrastructure - COMPLETO** ❌

**Faltan:**
- [ ] `FailureReportRepository` (interface JPA)
- [ ] Método custom: `existsByAssetCodeAndFailureTypeAndReportedAtDate` o similar
- [ ] Método para validar duplicados por día (mismo assetCode + failureType en mismo día)

---

### 3. **Capa Interfaces - COMPLETO** ❌

**Faltan:**

#### REST Controller:
- [ ] `FailureReportsController`
  - [ ] POST `/api/v1/failure-reports` - Crear failure report
  - [ ] Documentación OpenAPI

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

### 4. **ACL para Emergency (Solo Interfaz)** ⚠️

**Falta:**
- [ ] `EmergencyContextFacade` (interface) - en `emergency/interfaces/acl/`
  - [ ] Método para crear EvacuationOrder desde incidents

**Nota:** Solo crear la interfaz. La implementación se hará cuando se complete `emergency`.

---

## 📋 Orden de Implementación Sugerido

### Fase 1: Corregir Errores de Compilación
1. ✅ Agregar estados `FLAGGED` y `ACCEPTED` al enum `FailureReportState`
2. ✅ Corregir `FailureReport.evaluateAgainstFailureReport()`:
   - Cambiar `inspectedAt` → `reportedAt`
   - Cambiar `vehicleCode` → `assetCode`
   - Corregir llamada a `registerEvent()`
   - Corregir firma del constructor de `IncidentEvaluatedEvent`
3. ✅ Corregir `IncidentEvaluatedEvent`:
   - Eliminar imports duplicados/no usados
   - Ajustar constructor para que coincida con el uso
4. ✅ Corregir `CreateFailureReportCommand`:
   - Eliminar `state` del record
   - Corregir validación de `resolvedAt` (verificar null primero)
   - Eliminar imports no usados

### Fase 2: Capa Infrastructure
5. ✅ Crear `FailureReportRepository` con métodos custom

### Fase 3: Capa Application - Outbound Services (ACL consumido)
6. ✅ Crear `ExternalRiskParameterService` (interface y implementation)
7. ✅ Crear `ExternalEmergencyService` (solo interface, implementation después)

### Fase 4: Capa Application - Command Service
8. ✅ Crear `FailureReportCommandService` (interface)
9. ✅ Crear `FailureReportCommandServiceImpl` con toda la lógica de negocio

### Fase 5: Capa Application - Event Handler
10. ✅ Crear `IncidentEvaluatedEventHandler` (parcial, sin crear EvacuationOrder todavía)

### Fase 6: Capa Interfaces - REST
11. ✅ Crear DTOs (Resources)
12. ✅ Crear Assemblers
13. ✅ Crear `FailureReportsController`

### Fase 7: ACL de Emergency (Solo Interfaz)
14. ✅ Crear `EmergencyContextFacade` interface en `emergency/interfaces/acl/`

---

## 🎯 Resumen de Dependencias

### Dependencias Externas:
1. **`risks` context:** ✅ COMPLETO - Ya puede usarse vía ACL
2. **`emergency` context:** ⚠️ PENDIENTE - Solo crear interfaz ACL por ahora

### Lo que `incidents` necesita de `emergency`:
- Solo la interfaz `EmergencyContextFacade` con método para crear EvacuationOrder
- La implementación se completará cuando `emergency` esté listo

---

## ✅ Checklist de Completitud

### Domain Layer:
- [x] Aggregate Root (`FailureReport`) - pero con errores
- [x] Command (`CreateFailureReportCommand`) - pero con problemas
- [x] Event (`IncidentEvaluatedEvent`) - pero con problemas
- [x] Value Object (`FailureReportState`) - pero falta `FLAGGED` y `ACCEPTED`
- [ ] **Corregir todos los errores** ← PENDIENTE

### Application Layer:
- [ ] Command Service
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

## 📌 Notas Importantes

1. **Estados del enum:** Según el examen, se necesitan `FLAGGED` y `ACCEPTED`, pero el enum actual solo tiene `PENDING`, `EVALUATED`, `RESOLVED`, `CLOSED`. Debe agregarse.

2. **Lógica de evaluación:** El método `evaluateAgainstFailureReport()` tiene la lógica, pero necesita correcciones.

3. **ACL de emergency:** Solo crear la interfaz. La implementación se hará cuando `emergency` esté completo.

4. **Validaciones de negocio:** Deben implementarse en el Command Service, no en el command record.

