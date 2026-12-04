package pe.edu.inventario;
public record Output(Long id,String sku,String nombre,java.math.BigDecimal precio,Long proveedorId) {static Output of(Entity e){return new Output(e.id,e.sku,e.nombre,e.precio,e.proveedorId);}}
