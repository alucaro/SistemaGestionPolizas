# Sistema de Gestión de Pólizas

Este proyecto es una implementación (prueba) base para la gestión de pólizas de arrendamiento individuales y colectivas.

## Tecnologías
- Java 17
- Spring Boot 3.2.5
- Maven
- H2 Database (En memoria)
- Docker & Docker Compose

## Cómo ejecutar

### Con Docker
1. Asegúrate de tener Docker y Docker Compose instalados.
2. Ejecuta:
   ```bash
   docker compose up --build -d
   ```
3. La aplicación estará disponible en `http://localhost:8080`.

### Localmente (Maven)
1. Ejecuta:
   ```bash
   mvn spring-boot:run
   ```

## Seguridad
Todos los endpoints requieren el siguiente header:
- `x-api-key: 123456`

## Endpoints Principales

### Pólizas
- `GET /polizas?tipo=INDIVIDUAL&estado=VIGENTE`: Listar pólizas filtradas.
- `GET /polizas/{id}/riesgos`: Listar riesgos de una póliza.
- `POST /polizas/{id}/renovar?ipc=5.2`: Renovar póliza con incremento de IPC.
- `POST /polizas/{id}/cancelar`: Cancelar póliza y todos sus riesgos.
- `POST /polizas/{id}/riesgos`: Agregar riesgo (solo si es colectiva o individual sin riesgos).

### Riesgos
- `POST /riesgos/{id}/cancelar`: Cancelar un riesgo específico.

### Mock
- `POST /core-mock/evento`: Registrar evento en logs.

## Base de Datos
Se utiliza H2 en memoria. Puedes acceder a la consola en `http://localhost:8080/h2-console` (si se habilita en `application.properties`).
- JDBC URL: `jdbc:h2:mem:testdb`
- User: `sa`
- Password: (vacío)

## Guía de Pruebas Endpoints del sistema

## Configuración Inicial

- **URL Base**: `http://localhost:8080`
- **Headers Obligatorios**:
  - `Content-Type: application/json`
  - `x-api-key: 123456`

---

## 1. Crear una Póliza (POST)

**URL**: `{{url}}/polizas`  
**Body**:
```json
{
    "numeroPoliza": "POL-2026-001",
    "tipo": "COLECTIVA",
    "vigenciaMeses": 12,
    "canonMensual": 500000,
    "primaTotal": 6000000
}
```

## 2. Agregar Riesgo a una Póliza (POST)

Agrega un riesgo asociado a la póliza creada anteriormente (supongamos ID `1`).

**URL**: `{{url}}/polizas/1/riesgos`  
**Body**:
```json
{
    "descripcion": "Riesgo de Incendio Vivienda",
    "canonMensual": 100000,
    "primaTotal": 1200000
}
```

## 3. Listar Todas las Pólizas (GET)

**URL**: `{{url}}/polizas`

## 4. Filtrar Pólizas por Tipo y Estado (GET)

**URL**: `{{url}}/polizas?tipo=COLECTIVA&estado=VIGENTE`

## 5. Renovar una Póliza (POST)

Aplica un incremento por IPC (ejemplo: 5.5%).

**URL**: `{{url}}/polizas/1/renovar?ipc=5.5`

## 6. Cancelar una Póliza (POST)

Esto cancelará la póliza y todos sus riesgos asociados.

**URL**: `{{url}}/polizas/1/cancelar`

## 7. Cancelar un Riesgo Individual (POST)

**URL**: `{{url}}/riesgos/1/cancelar`

---