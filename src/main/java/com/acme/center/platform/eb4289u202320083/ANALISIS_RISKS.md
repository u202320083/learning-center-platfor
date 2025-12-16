# Análisis del Bounded Context `risks` - Qué necesita `incidents`

## 📋 Resumen

Este documento analiza qué necesita el bounded context `incidents` del bounded context `risks`, y evalúa si `risks` está completo y correcto para soportar esos requerimientos.

---

## 🔍 Qué necesita `incidents` de `risks`

Según los requisitos del examen, cuando se crea un `FailureReport`, `incidents` necesita:

1. **Obtener RiskParameters** para el `infrastructureType` y `failureType` del failure report
2. **Evaluar el `reportedImpactValue`** contra:
   - `minImpactValue` y `maxImpactValue` (rango esperado)
   - `severityThreshold` (umbral de severidad)
3. **Determinar el estado inicial** del FailureReport:
   - Si está **fuera del rango** [minImpactValue, maxImpactValue] **O excede severityThreshold** → `FLAGGED`
   - Si está **dentro del rango** → `ACCEPTED`
4. **Emitir evento `IncidentEvaluatedEvent`** cuando el estado es `FLAGGED`
5. **Calcular porcentaje de exceso sobre severityThreshold** para determinar la priority de EvacuationOrder:
   - Si excede >15% → URGENT
   - Si excede 5-15% → HIGH  
   - Si excede <5% → MEDIUM

---

## ✅ Lo que `risks` tiene actualmente

### Domain Layer:
- ✅ `RiskParameter` aggregate con todos los atributos necesarios
- ✅ Método `isValueWithinRange()` - Útil para verificar si está en rango
- ✅ Método `calculateDeviationPercentage()` - **PERO calcula sobre el rango, no sobre threshold**

### Application Layer:
- ✅ `RisksContextFacadeImpl` que expone `fetchRiskParameterValues()` retornando `Double[]` con [minImpactValue, maxImpactValue, severityThreshold]

### Infrastructure Layer:
- ✅ `RiskParameterRepository` con método `findByInfrastructureTypeAndFailureType()`

---

## ❌ Problemas encontrados en `risks`

### 1. **Espacios en blanco en valores del seeding** 🚨 CRÍTICO

**Ubicación:** `RiskParameterCommandServiceImpl.java`

**Problema:**
```java
seedRiskParameterIfNotExists("WATER_PIPE ", "burst", 0.0, 100.0, 75.0);  // ← espacio al final
seedRiskParameterIfNotExists("SEWER_LINE ", "overflow", 0.0, 50.0, 40.0);  // ← espacio al final
seedRiskParameterIfNotExists("PUMPING_STATION ", "mechanical_failure ", 0.0, 10.0, 8.0);  // ← espacios
seedRiskParameterIfNotExists("RESERVOIR", "structural_crack ", 0.0, 200.0, 150.0);  // ← espacio
```

**Impacto:**
- Cuando `incidents` busque por `infrastructureType="WATER_PIPE"` (sin espacio), no encontrará el registro que tiene `"WATER_PIPE "` (con espacio)
- Causará que la evaluación falle porque no encontrará los parámetros

**Solución:** Eliminar todos los espacios en blanco de los strings.

---

### 2. **Falta método para calcular exceso sobre severityThreshold** ⚠️ IMPORTANTE

**Problema:**
El método `calculateDeviationPercentage()` calcula la desviación sobre el **rango** (maxImpactValue - minImpactValue), pero según el examen, necesitamos calcular el **porcentaje de exceso sobre el severityThreshold**.

**Fórmula requerida:**
```
Porcentaje de exceso = ((reportedImpactValue - severityThreshold) / severityThreshold) * 100
```

**Ejemplo:**
- severityThreshold = 75.0
- reportedImpactValue = 90.0
- Porcentaje de exceso = ((90 - 75) / 75) * 100 = 20% → URGENT

**Solución:** Agregar método `calculateExcessPercentageOverThreshold(Double reportedImpactValue)` en `RiskParameter`.

---

### 3. **ACL retorna array primitivo** ⚠️ MEJORABLE

**Problema actual:**
```java
Double[] fetchRiskParameterValues(String infrastructureType, String failureType);
```

**Problemas:**
- Retorna `null` si no encuentra el parámetro (puede causar NullPointerException)
- Retorna array primitivo sin semántica clara (¿qué posición es qué?)
- No retorna el objeto completo `RiskParameter`, solo los valores

**Opciones de mejora:**
1. **Opción A (Actual - Funcional):** Mantener el array pero mejorar el manejo de null
2. **Opción B (Mejor):** Retornar `Optional<RiskParameter>` completo
3. **Opción C (Intermedio):** Retornar un record/value object con los valores nombrados

**Recomendación:** Para mantener el ACL simple y desacoplado, mantener el array pero:
- Retornar `Optional<Double[]>` en lugar de `Double[]` o `null`
- O mejor aún, crear un record `RiskParameterValues` con campos nombrados

---

### 4. **Falta método de evaluación completa** 💡 SUGERENCIA

**Problema:**
`incidents` necesitará hacer múltiples operaciones:
1. Verificar si está en rango
2. Verificar si excede threshold
3. Calcular porcentaje de exceso

**Sugerencia:** Agregar método en `RiskParameter` que haga la evaluación completa:
```java
public EvaluationResult evaluateImpactValue(Double reportedImpactValue) {
    // Retorna un objeto con: isOutOfRange, exceedsThreshold, excessPercentage, etc.
}
```

**Nota:** Esto es opcional, puede hacerse en la capa de aplicación de `incidents`.

---

## ✅ Lo que está bien en `risks`

1. ✅ Estructura completa de capas (domain, application, infrastructure, interfaces)
2. ✅ ACL implementado correctamente
3. ✅ Seeding automático en ApplicationReady
4. ✅ Validaciones en el constructor de `RiskParameter`
5. ✅ Repository con métodos custom necesarios
6. ✅ Queries y Commands bien definidos

---

## 🔧 Correcciones necesarias

### Prioridad ALTA:
1. [ ] **Eliminar espacios en blanco** en los valores del seeding
2. [ ] **Agregar método** `calculateExcessPercentageOverThreshold()` en `RiskParameter`

### Prioridad MEDIA:
3. [ ] **Mejorar ACL** para retornar `Optional` o un record en lugar de array/null
4. [ ] **Agregar JavaDoc** a todos los métodos y clases

### Prioridad BAJA (Opcional):
5. [ ] Agregar método de evaluación completa en `RiskParameter`
6. [ ] Agregar excepciones de dominio si no se encuentra RiskParameter

---

## 📝 Comparación con requisitos del examen

| Requisito | Estado | Notas |
|-----------|--------|-------|
| RiskParameters con id, infrastructureType, failureType, minImpactValue, maxImpactValue, severityThreshold | ✅ | Completo |
| Seeding automático en ApplicationReady | ✅ | Implementado |
| Datos de seeding según tabla del examen | ⚠️ | Tiene espacios en blanco |
| ACL para que incidents obtenga parámetros | ✅ | Implementado, pero mejorable |
| Método para verificar si valor está en rango | ✅ | `isValueWithinRange()` existe |
| Método para calcular exceso sobre threshold | ❌ | Falta, solo hay cálculo sobre rango |

---

## 🎯 Recomendaciones finales

### Para que `risks` esté completo y listo para `incidents`:

1. **Corregir seeding** (CRÍTICO - debe hacerse primero)
2. **Agregar método de cálculo de exceso sobre threshold** (IMPORTANTE)
3. **Mejorar ACL** para manejar mejor los casos de no encontrado (RECOMENDADO)
4. **Agregar JavaDoc** (BUENA PRÁCTICA)

### Estructura sugerida para el método nuevo:

```java
/**
 * Calculates the percentage of excess over the severity threshold.
 * 
 * @param reportedImpactValue The reported impact value to evaluate
 * @return The percentage of excess. Returns 0.0 if the value does not exceed the threshold.
 */
public double calculateExcessPercentageOverThreshold(Double reportedImpactValue) {
    if (reportedImpactValue == null || reportedImpactValue <= severityThreshold) {
        return 0.0;
    }
    return ((reportedImpactValue - severityThreshold) / severityThreshold) * 100.0;
}
```

---

## ✅ Checklist de completitud de `risks`

- [x] Domain model completo
- [x] Application services implementados
- [x] Infrastructure (repositories) implementado
- [x] ACL implementado
- [x] Seeding automático
- [ ] **Seeding sin espacios en blanco** ← CORREGIR
- [ ] **Método de cálculo de exceso sobre threshold** ← AGREGAR
- [ ] JavaDoc completo
- [ ] Manejo de casos edge (null, no encontrado)

---

## 🔗 Integración con `incidents`

Una vez corregido `risks`, `incidents` podrá:

1. ✅ Llamar a `RisksContextFacade.fetchRiskParameterValues(infrastructureType, failureType)`
2. ✅ Obtener los valores [minImpactValue, maxImpactValue, severityThreshold]
3. ✅ Evaluar si `reportedImpactValue` está en rango
4. ✅ Evaluar si `reportedImpactValue` excede `severityThreshold`
5. ✅ Calcular porcentaje de exceso (con el nuevo método)
6. ✅ Determinar estado inicial del FailureReport
7. ✅ Emitir evento si corresponde

---

## 📌 Conclusión

El bounded context `risks` está **casi completo**, pero tiene **2 problemas críticos** que deben corregirse antes de que `incidents` pueda usarlo correctamente:

1. **Espacios en blanco en seeding** → Causará que no encuentre los parámetros
2. **Falta método de cálculo de exceso sobre threshold** → Necesario para determinar priority de EvacuationOrder

Una vez corregidos estos problemas, `risks` estará listo para soportar a `incidents`.

