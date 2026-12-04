# Estado verificado — 4 de diciembre de 2026

## Completado localmente

- Cinco módulos compilados con Java 17 y Maven (BUILD SUCCESS).
- MySQL 8.4.13 real, tres bases independientes, JPA y esquema validado.
- Eureka: tres microservicios y Gateway registrados.
- Postman CLI 1.97.2: 24 solicitudes, 37 aserciones, cero fallos, salida 0.
- CRUD por Gateway, validación 400, no encontrado 404, duplicado 409.
- OpenFeign: detalle con producto disponible.
- Caída real de Producto: fallback HTTP 200 sin perder el movimiento.
- Circuit Breaker OPEN: 2 fallos y 2 llamadas rechazadas; recuperación CLOSED.
- Persistencia tras reiniciar Producto.
- Ocho capturas reales: Eureka, interfaz y Postman.

## Pendiente

- Despliegue público y pruebas sobre URL pública: no hay cuenta/proveedor disponible.
- Ejecución de Docker Compose: Docker no está instalado; configuración preparada, no ejecutada.

## Entorno de la evidencia

Gateway 8080, Eureka 8761, Producto 18081, Proveedor 18082, Movimiento 8083 y MySQL 33317. Producto y Proveedor usaron prod; los demás usaron dev. Los puertos alternativos evitaron interferir con procesos existentes.

La carpeta postman contiene la ejecución inicial fallida durante el arranque; postman-final contiene la ejecución satisfactoria. El README documenta el alcance y las limitaciones del dominio. No se atribuyen pruebas unitarias ni despliegue cloud a estas evidencias.

Las capturas originales de Postman se guardan completas. Ninguna respuesta o captura fue simulada.
