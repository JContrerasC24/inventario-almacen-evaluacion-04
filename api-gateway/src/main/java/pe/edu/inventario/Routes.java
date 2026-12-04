package pe.edu.inventario;
@org.springframework.context.annotation.Configuration
public class Routes {
 @org.springframework.context.annotation.Bean
 org.springframework.cloud.gateway.route.RouteLocator inventoryRoutes(org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder b){return b.routes().route("productos",r->r.path("/api/productos/**").uri("lb://producto-service")).route("proveedores",r->r.path("/api/proveedores/**").uri("lb://proveedor-service")).route("movimientos",r->r.path("/api/movimientos/**").uri("lb://movimiento-service")).build();}
}
