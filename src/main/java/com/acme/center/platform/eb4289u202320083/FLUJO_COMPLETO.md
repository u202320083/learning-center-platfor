# 🔄 Flujo Completo del Sistema - AquaResponse Platform

## 📋 Flujo de Creación de Failure Report

### 1. **Request HTTP** → `POST /api/v1/failure-reports`
```
Request Body:
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440000",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 90.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

### 2. **Controller** → `FailureReportsController.createFailureReport()`
- Recibe `CreateFailureReportResource`
- Convierte a `CreateFailureReportCommand` (Assembler)
- Llama a `FailureReportCommandService.handle()`
- Convierte resultado a `FailureReportResource` (Assembler)
- Retorna `201 Created`

### 3. **Command Service** → `FailureReportCommandServiceImpl.handle()`

#### 3.1 Validaciones:
- ✅ `reportedAt` no mayor que fecha/hora actual
- ✅ `resolvedAt` (si existe) no anterior a `reportedAt`
- ✅ No duplicados (mismo `assetCode` + `failureType` en mismo día)

#### 3.2 Obtener Risk Parameters:
- Llama a `ExternalRiskParameterService.fetchRiskParameterValues()`
- Obtiene: `[minImpactValue, maxImpactValue, severityThreshold]`
- Si no existe → `IllegalArgumentException`

#### 3.3 Crear FailureReport:
```java
var failureReport = new FailureReport(command);
// Estado inicial: PENDING
```

#### 3.4 Evaluar contra Risk Parameters:
```java
failureReport.evaluateAgainstFailureReport(minImpactValue, maxImpactValue, severityThreshold);
// Estado cambia a: FLAGGED o ACCEPTED
```

#### 3.5 Guardar para obtener ID:
```java
var savedFailureReport = failureReportRepository.save(failureReport);
// Estado: FLAGGED (si excede threshold) o ACCEPTED
```

#### 3.6 Si FLAGGED - Procesar Evento:
```java
if (savedFailureReport.getState().toString().equals("FLAGGED")) {
    // 1. Emitir evento (mientras estado es FLAGGED)
    savedFailureReport.emitIncidentEvaluatedEventIfFlagged(severityThreshold);
    
    // 2. Cambiar estado a EVALUATED
    savedFailureReport.markAsEvaluated();
    
    // 3. Guardar para publicar evento y persistir estado EVALUATED
    savedFailureReport = failureReportRepository.save(savedFailureReport);
}
```

**Resultado:** `FailureReport` con estado `EVALUATED` y evento `IncidentEvaluatedEvent` registrado.

---

## 📨 Flujo de Procesamiento de Evento

### 4. **Spring Data JPA** → Publica Eventos
- Al guardar `FailureReport` con eventos registrados
- Spring Data JPA automáticamente publica los eventos
- Los eventos se procesan **después** de que la transacción se completa

### 5. **Event Handler** → `IncidentEvaluatedEventHandler.on()`

#### 5.1 Verificar si excede threshold:
```java
if (reportedImpactValue > severityThreshold) {
    // Crear evacuation order
}
```

#### 5.2 Calcular porcentaje de exceso:
```java
excessPercentage = ((reportedImpactValue - severityThreshold) / severityThreshold) * 100.0
```

#### 5.3 Determinar Priority:
- `>15%` → `URGENT`
- `5-15%` → `HIGH`
- `<5%` → `MEDIUM`

#### 5.4 Calcular ValidUntil:
- `URGENT` → `issuedAt + 72 horas`
- `HIGH` → `issuedAt + 48 horas`
- `MEDIUM` → `issuedAt + 24 horas`

#### 5.5 Calcular AffectedZones:
- `>15%` → `["Zone A", "Zone B", "Zone C"]`
- `≤15%` → `["Zone A"]`

#### 5.6 Generar Reason:
```java
reason = "{failureType} failure in {infrastructureType} with impact value {reportedImpactValue} exceeding threshold by {excessPercentage}%"
```

#### 5.7 Crear EvacuationOrder:
```java
externalEmergencyService.createEvacuationOrder(
    assetCode, affectedZones, reason, priority, issuedAt, validUntil
);
```

---

## 🔗 Flujo de ACL (Anti-Corruption Layer)

### 6. **ExternalEmergencyService** → `ExternalEmergencyService.createEvacuationOrder()`
- Recibe parámetros del handler
- Llama a `EmergencyContextFacade.createEvacuationOrder()`

### 7. **EmergencyContextFacade** → `EmergencyContextFacadeImpl.createEvacuationOrder()`
- Convierte `String priority` → `EvacuationOrderPriority` enum
- Crea `CreateEvacuationOrderCommand`
- Llama a `EvacuationOrderCommandService.handle()`
- Retorna ID del `EvacuationOrder` creado

### 8. **EvacuationOrderCommandService** → `EvacuationOrderCommandServiceImpl.handle()`
- Valida el comando (validaciones en el record)
- Crea `EvacuationOrder` entity
- Guarda en base de datos
- Retorna `Optional<EvacuationOrder>`

---

## ✅ Estados Finales

### FailureReport:
- **Estado inicial:** `PENDING`
- **Después de evaluación:** `FLAGGED` o `ACCEPTED`
- **Después de procesar evento:** `EVALUATED` (solo si era FLAGGED)

### EvacuationOrder:
- **Estado inicial:** `ISSUED`
- **Priority:** `URGENT`, `HIGH`, o `MEDIUM` (según exceso)
- **ValidUntil:** Calculado según priority

---

## 🔍 Puntos Críticos del Flujo

### ✅ **Correcto:**
1. El evento se emite **mientras** el estado es `FLAGGED`
2. El estado cambia a `EVALUATED` **después** de emitir el evento
3. El handler **NO guarda** el `FailureReport` (evita bucle infinito)
4. El handler solo crea `EvacuationOrder` si `reportedImpactValue > severityThreshold`

### ⚠️ **Verificaciones:**
1. El evento contiene `severityThreshold` para calcular exceso
2. El evento contiene `state: "FLAGGED"` (aunque la entidad ya esté en EVALUATED)
3. El handler no necesita consultar el `FailureReport` (toda la info está en el evento)
4. No hay bucles infinitos (el handler no guarda la entidad que recibió el evento)

---

## 📊 Diagrama de Flujo Simplificado

```
POST /api/v1/failure-reports
    ↓
Controller
    ↓
CommandService
    ├─ Validaciones
    ├─ Obtener Risk Parameters
    ├─ Crear FailureReport (PENDING)
    ├─ Evaluar → FLAGGED o ACCEPTED
    ├─ Guardar (obtener ID)
    └─ Si FLAGGED:
        ├─ Emitir IncidentEvaluatedEvent
        ├─ Cambiar estado a EVALUATED
        └─ Guardar (publicar evento)
            ↓
        Spring Data JPA publica evento
            ↓
        IncidentEvaluatedEventHandler
            ├─ Calcular exceso %
            ├─ Determinar priority
            ├─ Calcular validUntil
            ├─ Calcular affectedZones
            ├─ Generar reason
            └─ Crear EvacuationOrder (vía ACL)
                ↓
            EmergencyContextFacade
                ↓
            EvacuationOrderCommandService
                ↓
            Guardar EvacuationOrder
```

---

## 🧪 Casos de Prueba del Flujo

### Caso 1: ACCEPTED (no crea evacuation order)
- `reportedImpactValue: 50.0`
- `threshold: 75.0`
- **Resultado:** Estado `ACCEPTED`, no se emite evento, no se crea evacuation order

### Caso 2: FLAGGED - MEDIUM (crea evacuation order)
- `reportedImpactValue: 78.0`
- `threshold: 75.0`
- **Exceso:** 4%
- **Resultado:** Estado `EVALUATED`, evacuation order con priority `MEDIUM`, validUntil +24h

### Caso 3: FLAGGED - HIGH (crea evacuation order)
- `reportedImpactValue: 45.0`
- `threshold: 40.0`
- **Exceso:** 12.5%
- **Resultado:** Estado `EVALUATED`, evacuation order con priority `HIGH`, validUntil +48h

### Caso 4: FLAGGED - URGENT (crea evacuation order)
- `reportedImpactValue: 90.0`
- `threshold: 75.0`
- **Exceso:** 20%
- **Resultado:** Estado `EVALUATED`, evacuation order con priority `URGENT`, validUntil +72h, zonas múltiples

---

## ✅ Verificación Final

- [x] Flujo completo implementado
- [x] Sin bucles infinitos
- [x] Estados correctos en cada paso
- [x] Eventos emitidos correctamente
- [x] Handler no guarda la entidad que recibió el evento
- [x] ACL funcionando correctamente
- [x] Alineado con learning-center-platform

