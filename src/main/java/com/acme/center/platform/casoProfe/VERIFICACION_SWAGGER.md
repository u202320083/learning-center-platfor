# Verificación para Ejecutar con Swagger

## ✅ Configuración Completa

### 1. **OpenAPI/Swagger** ✅
- ✅ Dependencia `springdoc-openapi-starter-webmvc-ui` (2.8.8) en `pom.xml`
- ✅ `OpenApiConfiguration` configurado
- ✅ Controller con anotaciones Swagger (`@Operation`, `@ApiResponses`, `@Tag`)

### 2. **Aplicación Principal** ✅
- ✅ `@SpringBootApplication` presente
- ✅ `@EnableJpaAuditing` presente (necesario para auditoría automática)

### 3. **Base de Datos** ⚠️
- ⚠️ **MySQL debe estar corriendo** en `localhost:3306`
- ⚠️ **Base de datos `casoprofe` debe existir**
- ⚠️ Credenciales: `username=root`, `password=admin`

### 4. **Poblado Inicial** ✅
- ✅ `ApplicationReadyEventHandler` configurado
- ✅ Poblará automáticamente las 18 classifications al iniciar

### 5. **Endpoints** ✅
- ✅ `POST /api/v1/claims` - Implementado y documentado

---

## ⚠️ Consideraciones Importantes

### 1. **Eventos de Dominio**
- ✅ Los eventos se publican automáticamente cuando se guarda la entidad (Spring Data)
- ⚠️ **El `ReviewRecordRegisteredEvent` se emitirá**, pero **NO hay event handler en Reviews todavía**
- ⚠️ Esto significa que el evento se publicará pero no se procesará (no es crítico para probar el endpoint)

### 2. **Validaciones que Funcionarán**
- ✅ Validación de UUID en `medicineId` (validado al crear `MedicineId`)
- ✅ Validación de Classification (actionType + legalType debe existir)
- ✅ Validación de duplicados (mismo medicineId + actionType + legalType)
- ✅ Validación de `registeredAt` (no mayor que fecha actual)

### 3. **Swagger UI**
- ✅ URL: `http://localhost:8080/swagger-ui.html` o `http://localhost:8080/swagger-ui/index.html`
- ✅ El endpoint `POST /api/v1/claims` aparecerá en Swagger
- ✅ Podrás probar el endpoint directamente desde Swagger

---

## 🎯 Para Probar el Endpoint

### Request Body Ejemplo:
```json
{
  "medicineId": "550e8400-e29b-41d4-a716-446655440000",
  "actionType": "Antibiotics",
  "legalType": "Prescription medications",
  "comments": "Test claim",
  "registeredAt": "2024-01-15T10:30:00.000Z"
}
```

### Response Esperado (201 Created):
```json
{
  "claimId": 1,
  "medicineId": "550e8400-e29b-41d4-a716-446655440000",
  "actionType": "Antibiotics",
  "legalType": "Prescription medications",
  "comments": "Test claim",
  "registeredAt": "2024-01-15T10:30:00.000Z"
}
```

**Nota**: NO incluye `createdAt` ni `updatedAt` (como se requiere)

---

## ✅ Respuesta: SÍ, puede funcionar con Swagger

### Lo que SÍ funcionará:
1. ✅ Swagger UI se cargará correctamente
2. ✅ El endpoint `POST /api/v1/claims` aparecerá en Swagger
3. ✅ Podrás hacer requests desde Swagger
4. ✅ Las validaciones funcionarán
5. ✅ El claim se creará en la base de datos
6. ✅ Retornará el response con status 201

### Lo que NO funcionará todavía:
1. ⚠️ **El evento `ReviewRecordRegisteredEvent` NO se procesará** (falta el event handler en Reviews)
   - El evento se emitirá pero no habrá nadie escuchándolo
   - Esto NO impide que el endpoint funcione, solo que no se creará el Review automáticamente

### Requisitos Previos:
1. ⚠️ **MySQL debe estar corriendo**
2. ⚠️ **Base de datos `casoprofe` debe existir**
3. ⚠️ **Las classifications se poblarán automáticamente** al iniciar la aplicación

---

## 🚀 Pasos para Ejecutar

1. **Asegurar que MySQL esté corriendo**
2. **Crear la base de datos** (si no existe):
   ```sql
   CREATE DATABASE casoprofe;
   ```
3. **Ejecutar la aplicación Spring Boot**
4. **Abrir Swagger UI**: `http://localhost:8080/swagger-ui.html`
5. **Probar el endpoint** `POST /api/v1/claims`

---

## ✅ Conclusión

**SÍ, puede funcionar con Swagger** para probar el endpoint `POST /api/v1/claims`. 

El único componente faltante es el event handler en Reviews para procesar el `ReviewRecordRegisteredEvent`, pero eso **NO impide** que el endpoint de Claims funcione correctamente.

