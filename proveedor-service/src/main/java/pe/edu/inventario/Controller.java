package pe.edu.inventario;
import org.springframework.web.bind.annotation.*;import org.springframework.http.*;
@RestController @RequestMapping("/api/proveedores")
public class Controller {
 private final Repo repo; public Controller(Repo repo){this.repo=repo;}
 @GetMapping public java.util.List<Output> list(){return repo.findAll().stream().map(Output::of).toList();}
 Entity find(Long id){return repo.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND,"Registro no encontrado"));}
 @GetMapping("/{id}") public Output get(@PathVariable Long id){return Output.of(find(id));}
 @PostMapping public ResponseEntity<Output> create(@jakarta.validation.Valid @RequestBody Input d){Entity e=new Entity();e.apply(d); e=repo.saveAndFlush(e);return ResponseEntity.created(java.net.URI.create("/api/proveedores/"+e.id)).body(Output.of(e));}
 @PutMapping("/{id}") public Output update(@PathVariable Long id,@jakarta.validation.Valid @RequestBody Input d){Entity e=find(id);e.apply(d);return Output.of(repo.saveAndFlush(e));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.delete(find(id));}
}
