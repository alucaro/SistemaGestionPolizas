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
