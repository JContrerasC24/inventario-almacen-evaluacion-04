package pe.edu.inventario;
@org.springframework.cloud.openfeign.FeignClient(name="producto-service")
public interface ProductClient {@org.springframework.web.bind.annotation.GetMapping("/api/productos/{id}") java.util.Map<String,Object> get(@org.springframework.web.bind.annotation.PathVariable("id") Long id);}
