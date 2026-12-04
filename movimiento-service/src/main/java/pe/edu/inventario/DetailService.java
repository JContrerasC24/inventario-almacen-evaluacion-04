package pe.edu.inventario;
@org.springframework.stereotype.Service public class DetailService {
 private final ProductClient client; public DetailService(ProductClient c){client=c;}
 @io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker(name="producto",fallbackMethod="fallback")
 public java.util.Map<String,Object> product(Long id){return java.util.Map.of("disponible",true,"datos",client.get(id));}
 public java.util.Map<String,Object> fallback(Long id,Throwable e){return java.util.Map.of("disponible",false,"productoId",id,"mensaje","Información del producto temporalmente no disponible");}
}
