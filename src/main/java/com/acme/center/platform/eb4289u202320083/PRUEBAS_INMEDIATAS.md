# 🧪 Pruebas Inmediatas - Solución al 404

## ⚠️ Problema Identificado

El request que probaste tiene:
- `reportedImpactValue: 50.0`
- `threshold para WATER_PIPE/burst: 75.0`
- **Resultado:** 50.0 < 75.0 → Estado `ACCEPTED` → **NO se crea evacuation order**

Por eso el GET devuelve 404 (no hay evacuation orders).

---

## ✅ Solución: Usar Valores que SÍ Generen Evacuation Orders

### 🔴 Caso 1: URGENT Priority (>15% exceso)

**Request que SÍ crea evacuation order:**

```bash
curl -X 'POST' \
  'http://localhost:8080/api/v1/failure-reports' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{
  "assetCode": "550e8400-e29b-41d4-a716-446655440001",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 90.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}'
```

**Cálculo:**
- Threshold: 75.0
- Valor: 90.0
- Exceso: (90.0 - 75.0) / 75.0 * 100 = **20%** → **URGENT**
- ValidUntil: issuedAt + 72 horas
- Zonas: ["Zone A", "Zone B", "Zone C"]

**Luego consultar evacuation orders:**
```bash
curl -X 'GET' \
  'http://localhost:8080/api/v1/evacuation-orders' \
  -H 'accept: application/json'
```

**Resultado esperado:** `200 OK` con el evacuation order creado.

---

### 🟡 Caso 3: MEDIUM Priority (<5% exceso) - WATER_PIPE

**Request con exceso mínimo:**

```bash
curl -X 'POST' \
  'http://localhost:8080/api/v1/failure-reports' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{
  "assetCode": "550e8400-e29b-41d4-a716-446655440002",
  "infrastructureType": "SEWER_LINE",
  "failureType": "overflow",
  "reportedImpactValue": 45.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}'
```

**Cálculo:**
- Threshold: 40.0
- Valor: 45.0
- Exceso: (45.0 - 40.0) / 40.0 * 100 = **12.5%** → **HIGH**
- ValidUntil: issuedAt + 48 horas
- Zonas: ["Zone A"]

---

### 🟡 Caso 3: MEDIUM Priority (<5% exceso)

```bash
curl -X 'POST' \
  'http://localhost:8080/api/v1/failure-reports' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{
  "assetCode": "550e8400-e29b-41d4-a716-446655440003",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 78.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}'
```

**Cálculo:**
- Threshold: 75.0
- Valor: 78.0
- Exceso: (78.0 - 75.0) / 75.0 * 100 = **4%** → **MEDIUM**
- ValidUntil: issuedAt + 24 horas
- Zonas: ["Zone A"]

---

### 🔵 Caso 4: URGENT Priority - RESERVOIR (Infraestructura Crítica)

**Request con RESERVOIR (threshold más alto):**

```bash
curl -X 'POST' \
  'http://localhost:8080/api/v1/failure-reports' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{
  "assetCode": "550e8400-e29b-41d4-a716-446655440004",
  "infrastructureType": "RESERVOIR",
  "failureType": "structural_crack",
  "reportedImpactValue": 180.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}'
```

**Cálculo:**
- Threshold: 150.0
- Valor: 180.0
- Exceso: (180.0 - 150.0) / 150.0 * 100 = **20%** → **URGENT**
- ValidUntil: issuedAt + 72 horas
- Zonas: ["Zone A", "Zone B", "Zone C"]

---

### 🟢 Caso 5: HIGH Priority - PUMPING_STATION (Sistema Pequeño)

**Request con PUMPING_STATION (threshold bajo):**

```bash
curl -X 'POST' \
  'http://localhost:8080/api/v1/failure-reports' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{
  "assetCode": "550e8400-e29b-41d4-a716-446655440005",
  "infrastructureType": "PUMPING_STATION",
  "failureType": "mechanical_failure",
  "reportedImpactValue": 8.8,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}'
```

**Cálculo:**
- Threshold: 8.0
- Valor: 8.8
- Exceso: (8.8 - 8.0) / 8.0 * 100 = **10%** → **HIGH**
- ValidUntil: issuedAt + 48 horas
- Zonas: ["Zone A"]

---

### ⚠️ Caso 6: FLAGGED - Fuera de Rango (Mayor que max)

**Request con valor que excede el máximo permitido:**

```bash
curl -X 'POST' \
  'http://localhost:8080/api/v1/failure-reports' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{
  "assetCode": "550e8400-e29b-41d4-a716-446655440006",
  "infrastructureType": "PUMPING_STATION",
  "failureType": "mechanical_failure",
  "reportedImpactValue": 15.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}'
```

**Cálculo:**
- Max permitido: 10.0
- Valor: 15.0
- **Estado:** `FLAGGED` (por estar fuera de rango)
- **Nota:** También excede threshold (8.0), así que se crea evacuation order

---

### ✅ Caso 7: ACCEPTED - Valor Normal (No crea evacuation order)

**Request que NO crea evacuation order (para comparar):**

```bash
curl -X 'POST' \
  'http://localhost:8080/api/v1/failure-reports' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{
  "assetCode": "550e8400-e29b-41d4-a716-446655440007",
  "infrastructureType": "SEWER_LINE",
  "failureType": "overflow",
  "reportedImpactValue": 35.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}'
```

**Cálculo:**
- Threshold: 40.0
- Valor: 35.0
- **Estado:** `ACCEPTED` (dentro del rango y por debajo del threshold)
- **Resultado:** NO se crea evacuation order

---

## 🔧 Corrección del Request Original

**❌ Incorrecto (string vacío):**
```json
{
  "resolvedAt": ""
}
```

**✅ Correcto (null):**
```json
{
  "resolvedAt": null
}
```

**O simplemente omitir el campo:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440000",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 50.0,
  "reportedAt": "2024-01-15T10:30:00"
}
```

---

## 📊 Tabla de Valores para Generar Evacuation Orders

| Infrastructure Type | Failure Type | Threshold | Valor para URGENT | Valor para HIGH | Valor para MEDIUM |
|---------------------|--------------|-----------|-------------------|-----------------|-------------------|
| WATER_PIPE | burst | 75.0 | 90.0 (20%) | 82.0 (9.3%) | 78.0 (4%) |
| SEWER_LINE | overflow | 40.0 | 48.0 (20%) | 45.0 (12.5%) | 41.5 (3.75%) |
| PUMPING_STATION | mechanical_failure | 8.0 | 9.6 (20%) | 8.8 (10%) | 8.3 (3.75%) |
| RESERVOIR | structural_crack | 150.0 | 180.0 (20%) | 165.0 (10%) | 155.0 (3.3%) |

---

## 🎯 Flujo de Prueba Recomendado

1. **Crear Failure Report URGENT** (valor > threshold + 15%)
   ```bash
   # POST con reportedImpactValue: 90.0 para WATER_PIPE/burst
   ```

2. **Verificar que se creó** (debe retornar 201)
   ```json
   {
     "id": 1,
     "assetCode": "...",
     "state": "FLAGGED",
     ...
   }
   ```

3. **Consultar Evacuation Orders** (debe retornar 200, no 404)
   ```bash
   curl -X 'GET' 'http://localhost:8080/api/v1/evacuation-orders'
   ```

4. **Verificar el evacuation order creado:**
   ```json
   [
     {
       "id": 1,
       "assetCode": "...",
       "priority": "URGENT",
       "affectedZones": ["Zone A", "Zone B", "Zone C"],
       "validUntil": "2024-01-18T10:30:00", // +72 horas
       ...
     }
   ]
   ```

---

## ⚡ Comando Rápido (Copia y Pega)

```bash
# 1. Crear Failure Report que genere URGENT evacuation order
curl -X 'POST' \
  'http://localhost:8080/api/v1/failure-reports' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{
  "assetCode": "550e8400-e29b-41d4-a716-446655440001",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 90.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}'

# 2. Esperar 1-2 segundos (para que se procese el evento)

# 3. Consultar evacuation orders
curl -X 'GET' \
  'http://localhost:8080/api/v1/evacuation-orders' \
  -H 'accept: application/json'
```

---

## 🔍 Verificación del Estado del Failure Report

Después de crear el failure report, verifica que:
- **Estado inicial:** `FLAGGED` (en la respuesta del POST)
- **Estado final:** `EVALUATED` (después de procesar el evento)

El cambio de estado ocurre automáticamente cuando se procesa el `IncidentEvaluatedEvent`.

---

## ❓ ¿Por qué el 404 es correcto?

El 404 en `/api/v1/evacuation-orders` es **correcto** cuando:
- No se ha creado ningún failure report que exceda el threshold
- O todos los failure reports están en estado `ACCEPTED`

**Solo se crean evacuation orders cuando:**
- `reportedImpactValue > severityThreshold`
- O `reportedImpactValue` está fuera del rango (min/max)

En tu caso, 50.0 < 75.0, por lo que es `ACCEPTED` y no se crea evacuation order.

