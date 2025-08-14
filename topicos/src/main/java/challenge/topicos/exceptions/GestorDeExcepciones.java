package challenge.topicos.exceptions;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GestorDeExcepciones {

    // Maneja la excepción cuando no se encuentra una entidad (404)
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity gestionarError404NOTFOUND() {
        return ResponseEntity.notFound().build();
    }

    // Maneja la excepción de errores de validación en los argumentos del método (400)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity gestionarError400(MethodArgumentNotValidException ex) {
        var errores = ex.getFieldErrors();
        return ResponseEntity.badRequest().body(errores.stream().map(DatosErrorValidacionDTO::new).toList());
    }

    // Maneja cualquier otra excepción no esperada (500)
    @ExceptionHandler(Exception.class)
    public ResponseEntity gestionarError500(Exception ex) {
        return ResponseEntity.status(500).body("Error interno del servidor");
    }

    // DTO para representar errores de validación en el cuerpo de la respuesta
    public record DatosErrorValidacionDTO(String campo, String mensaje){
        public DatosErrorValidacionDTO (FieldError error){
            this(error.getField(), error.getDefaultMessage());
        }
    }
}
