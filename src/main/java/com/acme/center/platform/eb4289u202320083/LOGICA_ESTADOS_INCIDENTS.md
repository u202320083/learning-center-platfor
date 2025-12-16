# Lógica de Estados para FailureReport

## 📋 Estados según la Tabla del Examen

Según el caso del examen, la tabla especifica:

| Id | Name |
|----|------|
| 0 | PENDING |
| 1 | EVALUATED |
| 2 | RESOLVED |
| 3 | CLOSED |

## 🔄 Flujo de Estados según el Caso

### Estado Inicial:
- Al crear un `FailureReport` → `PENDING` (por defecto)

### Al Evaluar contra RiskParameters:

**Según el caso del examen:**
> "al momento de registrar un failure report, si el reportedImpactValue está fuera del rango entre minImpactValue y maxImpactValue o excede el severityThreshold definido para el infrastructureType y failureType correspondiente en RiskParameters, el failure report se registra con state FLAGGED, y se debe emitir un evento IncidentEvaluatedEvent. En caso contrario, el state es ACCEPTED."

**PERO** el enum de la tabla no tiene `FLAGGED` ni `ACCEPTED`.

## 💡 Interpretación Correcta

Dado que el enum solo tiene: `PENDING`, `EVALUATED`, `RESOLVED`, `CLOSED`, la lógica debe ser:

### Opción 1: Mapeo Directo
- `FLAGGED` (del caso) → `EVALUATED` (del enum) - porque se evaluó y se encontró problema
- `ACCEPTED` (del caso) → `PENDING` o mantener `PENDING` - porque está aceptado pero aún no resuelto

### Opción 2: Flujo de Estados
1. **PENDING** - Estado inicial al crear
2. **EVALUATED** - Cuando se evalúa y se encuentra problema (equivalente a FLAGGED)
   - Se emite `IncidentEvaluatedEvent`
3. **RESOLVED** - Cuando el incidente se resuelve
4. **CLOSED** - Cuando el incidente se cierra

### Lógica Propuesta:

```java
// Al crear → PENDING (ya está correcto)

// Al evaluar:
if (está fuera de rango O excede threshold) {
    state = EVALUATED;  // Equivalente a FLAGGED
    emitir IncidentEvaluatedEvent;
} else {
    // Mantener PENDING o cambiar a otro estado
    // Pero según el caso, debería ser "ACCEPTED"
    // Como no existe, podría mantenerse PENDING
    // O podría ser que "ACCEPTED" = que no necesita evaluación adicional
}
```

## ❓ Pregunta para Aclarar

¿Cómo debería mapearse "ACCEPTED" del caso del examen a los estados de la tabla?

**Opciones:**
1. **Mantener PENDING** - El reporte está aceptado pero sigue pendiente
2. **Usar otro estado** - ¿Cuál sería el más apropiado?

## 🔍 Revisión de la Lógica Actual

**Código actual (líneas 53-71):**
```java
if (reportedImpactValue < minImpactValue || reportedImpactValue > maxImpactValue) {
    // Está fuera del rango
    if (deviationPercentage > 15.0 || reportedImpactValue > severityThreshold) {
        this.state = FailureReportState.EVALUATED;  // ✅ Correcto (equivale a FLAGGED)
    } else {
        this.state = FailureReportState.RESOLVED;  // ❌ Incorrecto
    }
    this.addDomainEvent(...);  // ✅ Emite evento
} else {
    this.state = FailureReportState.CLOSED;  // ❌ Incorrecto (debería ser ACCEPTED, pero no existe)
}
```

**Problemas:**
1. No verifica si excede threshold cuando está dentro del rango
2. Usa `RESOLVED` cuando debería ser otro estado
3. Usa `CLOSED` cuando debería ser "ACCEPTED"

## ✅ Lógica Correcta Propuesta

```java
public void evaluateAgainstFailureReport(Double minImpactValue, Double maxImpactValue, Double severityThreshold) {
    boolean isOutOfRange = reportedImpactValue < minImpactValue || reportedImpactValue > maxImpactValue;
    boolean exceedsThreshold = reportedImpactValue > severityThreshold;
    
    if (isOutOfRange || exceedsThreshold) {
        // Problema detectado → EVALUATED (equivale a FLAGGED)
        this.state = FailureReportState.EVALUATED;
        this.addDomainEvent(new IncidentEvaluatedEvent(...));
    } else {
        // Dentro del rango y no excede threshold → ACCEPTED
        // Como no existe ACCEPTED, mantener PENDING o usar otro estado
        // Opción: mantener PENDING (está aceptado pero sigue pendiente)
        // O podría ser que "ACCEPTED" significa que no necesita más evaluación
        this.state = FailureReportState.PENDING;  // O ¿qué estado usar?
    }
}
```

## 🎯 Pregunta Clave

**¿Qué estado de la tabla debería usarse cuando el failure report está "ACCEPTED" (dentro del rango y no excede threshold)?**

- ¿Mantener `PENDING`?
- ¿Usar otro estado?
- ¿Agregar lógica adicional?

