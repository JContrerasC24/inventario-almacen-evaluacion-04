package pe.edu.inventario;
public record Output(Long id,String ruc,String nombre,String email) {static Output of(Entity e){return new Output(e.id,e.ruc,e.nombre,e.email);}}
