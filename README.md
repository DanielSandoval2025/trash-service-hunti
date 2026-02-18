# Trash Service - Prueba practica Spring Boot


## Descripcion del problema

El sistema de papelera actual está muy acoplado a otros servicios (Document y Folder Service) y tiene varios problemas, como:

- APIs confusas y difíciles de extender.
- Restauraciones complicadas y eliminación masiva poco clara.
- Conflictos de nombres y reglas de retencion.
- No maneja multi-tenant ni usuarios correctamente.
- No hay auditoría ni eventos claros.

El objetivo de este proyecto es hacer un servicio independiente que gestione recursos eliminados de manera simple, con operaciones masivas y una API documentada y testeadas.

## Decision de diseño
- Se utilizo una arquitectura hexagoonal para separar la logica de negocio (PapeleraService), se crearon controladores y repositorios para que sea mas facil de probar y extender.
- **DTOs y mapeo:** La clase PapeleraResponse y EnviarPapeleraRequest se crearon para no depender directamente de la base de datos.
- **Multi-tenant y usuarios:** Cada recurso tiene tenantId y usuarioId para filtrar segun contexto.
- **Operaciones masivas:** Los endpoints como restaurarBulk y eliminarBulk permiten restaurar o eliminar varios recursos a la vez.
- **Auditoria:** Se registran acciones importantes (ELIMINADO, RESTAURADO) en historial_papelera.
- **Retención y limpieza:** Se usa expiraEn para saber cuándo borrar recursos vencidos.
- **Documentación API:** Todos los endpoints están documentados con Swagger/OpenAPI.

## Capacidades implementadas
- Enviar un recurso a la papelera.
- Listar elementos eliminados por usuario, tipo y tenant.
- Ver detalle de un recurso en la papelera.
- Restaurar un recurso individual.
- Eliminar recursos de forma definitiva (individual como masiva).
- Restaurar varios recursos a la vez.
- Eliminar recursos expirados manualmente.
- Consultas de metricas por tipo de recurso.
- Registro de auditoria de acciones basicas.
- Documentacion Swagger de los endpoints principales.

## Capacidades solo diseñadas
- La resolucion de conflictos complejos al restaurar los FAIL, RENAME, OVERWRITE quedaron simplificadas.
- Integracion con eventos de otros servicios.
- Jobs automaticos para limpieza de recursos expirados.
- Manejo avanzado de conflictos de nombre o ubicación.
- Uso completo de metadatos JSONB en recursos.

## Suposiciones y trade-offs
- Ignore metadatos para simplificar la persistencia y las pruebas.
- La política RENAME tambien esta simplificada.
- Priorice claridad en los endpoints y pruebas unitarias por encima de las funcionalidades avanzadas.
- El servicio puede extenderse a otros tipos de recursos, pero por ahora maneja principalmente documentos.

## Evolucion del servicio en produccion
- Se pueden integrar eventos y colas para notificar a otros servicios.
- Realizar Jobs programados para realizar limpiezas automaticas de recursos expirados.
- Crear metodos de gestion avanzada de conflictos de nombre y ubicacion.
- Realizar soporte completo para metadatos JSON y validaciones avanzadas.
- Autenticacion y autorizacion por roles y tenant.
- Monitoreo en tiempo real con Spring Actuator y Prometheus.

Endpoints principales (Swagger)

| Metodo | Endpoint | Descripción                                |
|--------|---------|--------------------------------------------|
| POST   | /api/v1/papelera | Enviar recurso a la papelera               |
| GET    | /api/v1/papelera | Listar recursos por usuario, tipo y tenant |
| GET    | /api/v1/papelera/detalles/{id} | Ver detalle de un recurso                  |
| POST   | /api/v1/papelera/{id}/restaurar | Restaurar recurso individual               |
| DELETE | /api/v1/papelera/{id} | Eliminar recurso individual                |
| POST   | /api/v1/papelera/bulk/restaurar | Restaurar varios recursos                  |
| DELETE | /api/v1/papelera/bulk | Eliminar varios recursos                   |
| DELETE | /api/v1/papelera/expirados | Eliminar recursos expirados                |
| GET    | /api/v1/papelera/metricas | Obtener metricas de recursos por tipo      |


## Pruebas unitarias
- JUnit 5 y Mockito.
- Me enfoque en la cobertura de:
    - Envio a papelera.
    - Restauracion de recursos.
    - Eliminacion definitiva.
    - Reglas simples (expiracion, estados).

## Tecnologias usadas
- Java 17
- Spring Boot 3.2
- Spring Data JPA
- PostgreSQL
- Swagger/OpenAPI
- JUnit 5, Mockito
- Lombok
