# Inventario de almacén — Evaluación 04

**Estudiante:** CONTRERAS CABRERA, JOSE ABRAHAM. Caso 6.

## Arquitectura

Navegador / Postman → API Gateway (8080) → Eureka (8761) → Producto (8081), Proveedor (8082), Movimiento (8083).
Cada servicio de negocio tiene una base MySQL separada: producto_db, proveedor_db y movimiento_db. No se realizan joins ni claves foráneas entre bases. Movimiento consulta Producto por OpenFeign usando el nombre producto-service registrado en Eureka. Resilience4j protege esta consulta y devuelve el movimiento con producto.disponible=false si falla el servicio remoto.

## Requisitos y versiones

Java 17, Maven 3.9, MySQL 8.4. Alternativa: Docker Engine y Docker Compose.
Spring Boot 3.5.3 y Spring Cloud 2025.0.0, familia compatible según https://spring.io/projects/spring-cloud/ . Resilience4j 2.2.0 (alineado con el BOM).

## Instalación local

1. Crear las bases y tablas ejecutando sql/01-schema.sql con una cuenta administradora de MySQL. El script es idempotente y no elimina datos.
2. `mvn clean package` desde esta carpeta.
3. Iniciar eureka-server, los tres microservicios y api-gateway, cada uno en una terminal, usando `java -jar MODULO/target/MODULO-1.0.0.jar`.
4. La configuración dev usa MySQL localhost:3307, usuario inventario y contraseña inventario_local. Si MySQL usa otro puerto, definir DB_URL para cada servicio (ejemplo: jdbc:mysql://localhost:3306/producto_db). DB_USER y DB_PASSWORD también son configurables.
5. Esperar aproximadamente 60–90 segundos al registro y propagación de Eureka.
6. Abrir http://localhost:8761 para comprobar los servicios y http://localhost:8080 para la interfaz.

## Despliegue reproducible con Docker Compose

```powershell
$env:MYSQL_ROOT_PASSWORD = 'definir-una-clave-local'
docker compose up --build -d
```

Compose inicia MySQL 8.4, crea las tres bases mediante el SQL de inicialización y conserva los datos en un volumen. Solo se publican Gateway y Eureka. Los servicios acceden a MySQL y Eureka por la red interna. El SQL inicial solo se ejecuta al crear un volumen vacío; para un volumen existente ejecutar el script explícitamente. `docker compose down` conserva el volumen. No usar `down -v` si se deben conservar los datos.

## Despliegue en un servidor o proveedor cloud

Se requiere una cuenta y recursos que ejecuten Java o contenedores y MySQL. Este proyecto no puede desplegarse como una página estática.

Opción servidor: copiar el repositorio a un servidor con Docker y ejecutar el comando anterior. Configurar HTTPS en un proxy y restringir Eureka a la red administrativa. El servicio de evaluación no incluye autenticación; el despliegue de demostración debe tener acceso restringido.

Opción servicios separados: construir cada módulo con Dockerfile y argumento MODULE; configurar SPRING_PROFILES_ACTIVE=prod, PORT, EUREKA_URL, DB_URL, DB_USER y DB_PASSWORD. EUREKA_URL debe resolver a la dirección interna del servidor Eureka y terminar en /eureka/. Cada servicio debe registrar una dirección alcanzable desde los demás contenedores; usar EUREKA_INSTANCE_HOSTNAME y EUREKA_INSTANCE_PREFER_IP_ADDRESS=false cuando el proveedor use DNS interno. Crear el esquema SQL antes de iniciar las aplicaciones: prod usa ddl-auto=validate y no crea tablas.

El despliegue público requiere una cuenta del titular. La existencia de Dockerfile y compose.yaml no constituye evidencia de despliegue público. Consultar evidencias/ESTADO.md para conocer las verificaciones realmente realizadas.

## API REST

| Recurso | Base |
|---|---|
| Producto | /api/productos |
| Proveedor | /api/proveedores |
| Movimiento | /api/movimientos |

Cada base admite GET (lista) y POST (alta). `/{id}` admite GET, PUT y DELETE. POST devuelve 201 y Location; GET/PUT 200; DELETE 204; validación 400; ID inexistente 404; SKU o RUC duplicado 409. Todos los ejemplos deben usar el puerto 8080 del Gateway.

Producto: sku obligatorio y único (40), nombre (120), precio no negativo, proveedorId positivo.
Proveedor: ruc único de 11 dígitos, nombre (120), email válido (150).
Movimiento: productoId positivo, tipo ENTRADA o SALIDA, cantidad positiva, motivo (200).

Las relaciones se guardan por ID. Los CRUD no comprueban la existencia remota de IDs; la consulta de detalle demuestra la integración. Los movimientos registran operaciones; no existe un saldo materializado ni bloqueo de salidas por saldo. El alcance de esta entrega es el CRUD y la integración solicitados en la guía.

`GET /api/movimientos/{id}/detalle` devuelve movimiento y producto. En funcionamiento normal, producto contiene disponible=true y datos. Ante fallo remoto, contiene disponible=false, productoId y mensaje; HTTP 200 conserva la información local sin inventar datos del producto.

## Pruebas de Postman

Importar postman/inventario.postman_collection.json. baseUrl por defecto es http://localhost:8080; para cloud cambiarlo por la URL HTTPS del Gateway. Ejecutar la colección completa, en orden. Genera identificadores únicos, crea datos, comprueba lectura y actualización, valida errores y elimina sus registros al terminar.

Para tolerancia a fallos: crear un producto y movimiento, consultar el detalle, detener solo producto-service, consultar el detalle al menos cuatro veces, revisar `/actuator/circuitbreakers` y `/actuator/circuitbreakerevents` en Movimiento, reiniciar Producto, esperar el registro y repetir tras 10 segundos. El circuito usa ventana de 4 llamadas, mínimo 2, umbral predeterminado 50%, espera abierta 10 segundos y una llamada en HALF_OPEN. El método fallback conserva la disponibilidad del movimiento.

## Entregables

- Cinco módulos Maven con fuentes y configuración dev/prod.
- sql/01-schema.sql: bases y tablas.
- postman/: colección reproducible con aserciones.
- Dockerfile y compose.yaml: empaquetado para despliegue.
- Interfaz CRUD servida por el Gateway.
- evidencias/: resultados y capturas reales, con limitaciones expresas.

## Sustentación

Eureka descubre instancias; Gateway centraliza rutas con lb://; OpenFeign consulta por nombre lógico; Circuit Breaker evita repetir llamadas a un servicio que está fallando; fallback ofrece una respuesta parcial explícita; JPA administra la persistencia en cada base independiente. Ninguna base de datos de negocio se comparte entre entidades de servicios diferentes.

## Informe y evidencias para revisión

- [Informe completo en Google Docs](https://docs.google.com/document/d/133oZcOR7bMjJ3xEKYDHFEwYsfS8nGmlRGS0RaHRaZIk/edit).
- [Copia del informe en PDF](evidencias/Evaluacion-04-evidencias.pdf).
- [Estado de las verificaciones y pendientes](evidencias/ESTADO.md).
- [Resultados de Postman](evidencias/postman-cli.txt): 24 solicitudes y 37 aserciones sin fallos.

![Interfaz de productos](evidencias/03-productos.jpg)

El despliegue público está pendiente. Las evidencias corresponden a la ejecución local documentada.
