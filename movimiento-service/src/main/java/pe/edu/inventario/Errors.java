package pe.edu.inventario;
@org.springframework.web.bind.annotation.RestControllerAdvice public class Errors {
 @org.springframework.web.bind.annotation.ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
 org.springframework.http.ResponseEntity<?> invalid(org.springframework.web.bind.MethodArgumentNotValidException e){return org.springframework.http.ResponseEntity.badRequest().body(java.util.Map.of("error","Datos inválidos","campos",e.getBindingResult().getFieldErrors().stream().map(f->f.getField()+": "+f.getDefaultMessage()).toList()));}
 @org.springframework.web.bind.annotation.ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
 org.springframework.http.ResponseEntity<?> conflict(){return org.springframework.http.ResponseEntity.status(409).body(java.util.Map.of("error","El registro infringe una restricción de integridad o unicidad"));}
}
