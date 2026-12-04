# Conclusiones

1. La implementación de microservicios permitió separar las responsabilidades de productos, proveedores y movimientos, facilitando el mantenimiento del sistema y demostrando una organización modular con bases de datos independientes y operaciones REST verificadas durante las pruebas.

2. Eureka permitió registrar y descubrir automáticamente los servicios disponibles, mientras que el API Gateway centralizó las solicitudes del sistema, simplificando el acceso a las funcionalidades y evitando depender directamente de los puertos internos de ejecución.

3. La comunicación mediante OpenFeign permitió consultar información del producto desde el microservicio de movimientos, integrando datos distribuidos en una respuesta conjunta y comprobando que los servicios pueden colaborar manteniendo separadas sus responsabilidades y estructuras internas.

4. La incorporación de Resilience4j permitió mantener disponible la consulta de movimientos cuando Producto dejó de responder. El mecanismo Circuit Breaker y la respuesta alternativa controlaron el fallo, permitiendo recuperar posteriormente la comunicación normal entre servicios.

5. Las pruebas realizadas con Postman verificaron las operaciones CRUD, las validaciones y el manejo de errores. Aunque el funcionamiento local quedó comprobado, el despliegue público permanece pendiente y requiere nuevas pruebas en la plataforma seleccionada.
