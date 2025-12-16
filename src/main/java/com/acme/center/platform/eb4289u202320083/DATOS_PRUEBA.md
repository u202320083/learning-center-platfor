# Datos de Prueba - AquaResponse Platform

## 📋 Información de Risk Parameters (Seed Automático)

Los siguientes risk parameters se crean automáticamente al iniciar la aplicación:

| Infrastructure Type | Failure Type | Min Impact | Max Impact | Severity Threshold |
|---------------------|--------------|------------|------------|-------------------|
| WATER_PIPE | burst | 0.0 | 100.0 | 75.0 |
| SEWER_LINE | overflow | 0.0 | 50.0 | 40.0 |
| PUMPING_STATION | mechanical_failure | 0.0 | 10.0 | 8.0 |
| RESERVOIR | structural_crack | 0.0 | 200.0 | 150.0 |

---

## 🧪 Casos de Prueba

### 1. ✅ Caso ACCEPTED (Dentro del rango y por debajo del threshold)

**Endpoint:** `POST /api/v1/failure-reports`

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440000",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 50.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- Estado: `ACCEPTED`
- No se crea evacuation order
- HTTP Status: `201 Created`

---

### 2. 🟡 Caso FLAGGED - MEDIUM Priority (<5% exceso sobre threshold)

**Cálculo:** 
- Threshold: 75.0
- Valor: 78.0 (exceso de 3.0 = 4% sobre threshold)
- Priority: MEDIUM
- ValidUntil: issuedAt + 24 horas
- AffectedZones: ["Zone A"]

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440001",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 78.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- Estado: `FLAGGED` → `EVALUATED`
- Se crea evacuation order con:
  - Priority: `MEDIUM`
  - ValidUntil: `issuedAt + 24 horas`
  - AffectedZones: `["Zone A"]`
- HTTP Status: `201 Created`

---

### 3. 🟠 Caso FLAGGED - HIGH Priority (5-15% exceso sobre threshold)

**Cálculo:**
- Threshold: 40.0
- Valor: 45.0 (exceso de 5.0 = 12.5% sobre threshold)
- Priority: HIGH
- ValidUntil: issuedAt + 48 horas
- AffectedZones: ["Zone A"]

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440002",
  "infrastructureType": "SEWER_LINE",
  "failureType": "overflow",
  "reportedImpactValue": 45.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- Estado: `FLAGGED` → `EVALUATED`
- Se crea evacuation order con:
  - Priority: `HIGH`
  - ValidUntil: `issuedAt + 48 horas`
  - AffectedZones: `["Zone A"]`
- HTTP Status: `201 Created`

---

### 4. 🔴 Caso FLAGGED - URGENT Priority (>15% exceso sobre threshold)

**Cálculo:**
- Threshold: 75.0
- Valor: 90.0 (exceso de 15.0 = 20% sobre threshold)
- Priority: URGENT
- ValidUntil: issuedAt + 72 horas
- AffectedZones: ["Zone A", "Zone B", "Zone C"]

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440003",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 90.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- Estado: `FLAGGED` → `EVALUATED`
- Se crea evacuation order con:
  - Priority: `URGENT`
  - ValidUntil: `issuedAt + 72 horas`
  - AffectedZones: `["Zone A", "Zone B", "Zone C"]`
- HTTP Status: `201 Created`

---

### 5. ⚠️ Caso FLAGGED - Fuera de Rango (Mayor que max)

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440004",
  "infrastructureType": "PUMPING_STATION",
  "failureType": "mechanical_failure",
  "reportedImpactValue": 15.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- Estado: `FLAGGED` (por estar fuera de rango: max=10.0, valor=15.0)
- Se crea evacuation order (si también excede threshold)
- HTTP Status: `201 Created`

---

### 6. ⚠️ Caso FLAGGED - Fuera de Rango (Menor que min)

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440005",
  "infrastructureType": "RESERVOIR",
  "failureType": "structural_crack",
  "reportedImpactValue": -5.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- Estado: `FLAGGED` (por estar fuera de rango: min=0.0, valor=-5.0)
- HTTP Status: `201 Created`

---

### 7. 🔍 Consultar Evacuation Orders

**Endpoint:** `GET /api/v1/evacuation-orders`

**Resultado Esperado:**
- Lista de todos los evacuation orders creados
- Incluye audit attributes (createdAt, updatedAt)
- HTTP Status: `200 OK` o `404 Not Found` si no hay órdenes

---

## 🚫 Casos de Error (Validaciones)

### Error 1: Duplicado (mismo assetCode + failureType en el mismo día)

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440000",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 50.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- HTTP Status: `400 Bad Request`
- Mensaje: "A failure report already exists for assetCode ... with failureType ... on date ..."

---

### Error 2: reportedAt en el futuro

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440006",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 50.0,
  "reportedAt": "2025-12-31T23:59:59",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- HTTP Status: `400 Bad Request`
- Mensaje: "reportedAt cannot be greater than current date and time"

---

### Error 3: resolvedAt antes de reportedAt

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440007",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 50.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": "2024-01-14T10:30:00"
}
```

**Resultado Esperado:**
- HTTP Status: `400 Bad Request`
- Mensaje: "resolvedAt cannot be before reportedAt date"

---

### Error 4: Risk Parameter no encontrado

**Request Body:**
```json
{
  "assetCode": "550e8400-e29b-41d4-a716-446655440008",
  "infrastructureType": "INVALID_TYPE",
  "failureType": "invalid_failure",
  "reportedImpactValue": 50.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- HTTP Status: `400 Bad Request`
- Mensaje: "Risk parameter not found for infrastructureType ... and failureType ..."

---

### Error 5: assetCode inválido (no es UUID)

**Request Body:**
```json
{
  "assetCode": "invalid-uuid",
  "infrastructureType": "WATER_PIPE",
  "failureType": "burst",
  "reportedImpactValue": 50.0,
  "reportedAt": "2024-01-15T10:30:00",
  "resolvedAt": null
}
```

**Resultado Esperado:**
- HTTP Status: `400 Bad Request`
- Mensaje: Error de validación de UUID

---

## 📝 Comandos cURL para Pruebas Rápidas

### Crear Failure Report (ACCEPTED)
```bash
curl -X POST http://localhost:8080/api/v1/failure-reports \
  -H "Content-Type: application/json" \
  -d '{
    "assetCode": "550e8400-e29b-41d4-a716-446655440000",
    "infrastructureType": "WATER_PIPE",
    "failureType": "burst",
    "reportedImpactValue": 50.0,
    "reportedAt": "2024-01-15T10:30:00",
    "resolvedAt": null
  }'
```

### Crear Failure Report (URGENT Priority)
```bash
curl -X POST http://localhost:8080/api/v1/failure-reports \
  -H "Content-Type: application/json" \
  -d '{
    "assetCode": "550e8400-e29b-41d4-a716-446655440003",
    "infrastructureType": "WATER_PIPE",
    "failureType": "burst",
    "reportedImpactValue": 90.0,
    "reportedAt": "2024-01-15T10:30:00",
    "resolvedAt": null
  }'
```

### Consultar Evacuation Orders
```bash
curl -X GET http://localhost:8080/api/v1/evacuation-orders \
  -H "Content-Type: application/json"
```

---

## 🎯 Flujo Completo de Prueba Recomendado

1. **Iniciar la aplicación** - Los risk parameters se crean automáticamente
2. **Crear Failure Report ACCEPTED** - Verificar que no se crea evacuation order
3. **Crear Failure Report MEDIUM** - Verificar evacuation order con priority MEDIUM
4. **Crear Failure Report HIGH** - Verificar evacuation order con priority HIGH
5. **Crear Failure Report URGENT** - Verificar evacuation order con priority URGENT y múltiples zonas
6. **Consultar Evacuation Orders** - Verificar que todos los órdenes aparecen con audit attributes
7. **Probar validaciones** - Intentar crear duplicados, fechas inválidas, etc.

---

## 📊 Tabla de Referencia Rápida

| Valor Reportado | Threshold | Exceso % | Priority | ValidUntil | Zonas |
|----------------|-----------|----------|----------|------------|-------|
| 78.0 | 75.0 | 4% | MEDIUM | +24h | Zone A |
| 45.0 | 40.0 | 12.5% | HIGH | +48h | Zone A |
| 90.0 | 75.0 | 20% | URGENT | +72h | Zone A, B, C |
| 50.0 | 75.0 | -33% | ACCEPTED | N/A | N/A |

---

## 🔑 Notas Importantes

- **UUIDs**: Usa UUIDs válidos v4 para `assetCode`
- **Fechas**: Usa formato ISO 8601: `YYYY-MM-DDTHH:mm:ss`
- **Puerto**: Ajusta el puerto si no es 8080
- **Base URL**: `http://localhost:8080` (ajusta según tu configuración)
- **Estado del Failure Report**: Cambia de `FLAGGED` a `EVALUATED` automáticamente cuando se procesa el evento

