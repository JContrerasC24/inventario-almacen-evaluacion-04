package pe.edu.inventario;
@org.springframework.web.bind.annotation.RestController public class DetailController {
 private final Repo repo;private final DetailService detail;
 public DetailController(Repo r,DetailService d){repo=r;detail=d;}
 @org.springframework.web.bind.annotation.GetMapping("/api/movimientos/{id}/detalle")
 public java.util.Map<String,Object> get(@org.springframework.web.bind.annotation.PathVariable Long id){Entity e=repo.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND));return java.util.Map.of("movimiento",Output.of(e),"producto",detail.product(e.productoId));}
}
