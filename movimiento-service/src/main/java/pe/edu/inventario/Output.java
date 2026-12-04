package pe.edu.inventario;
public record Output(Long id,Long productoId,String tipo,Integer cantidad,String motivo) {static Output of(Entity e){return new Output(e.id,e.productoId,e.tipo,e.cantidad,e.motivo);}}
