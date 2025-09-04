// src/main/java/tareas/fullstack/peliculas/exception/GlobalExceptionHandler.java
package tareas.fullstack.peliculas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import tareas.fullstack.peliculas.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ... tus otros @ExceptionHandler (ResponseStatusException, ConstraintViolationException, etc.)

    @ExceptionHandler(NoResourceFoundException.class) // recursos estáticos / rutas “resource chain”
    public ResponseEntity<ErrorResponse> handleNoResource(NoResourceFoundException ex) {
        var error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.toString(),
                ex.getMessage() != null ? ex.getMessage() : "Recurso no encontrado"
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NoHandlerFoundException.class) // no existe ningún @RequestMapping
    public ResponseEntity<ErrorResponse> handleNoHandler(NoHandlerFoundException ex) {
        String msg = "No se encontró endpoint para %s %s".formatted(ex.getHttpMethod(), ex.getRequestURL());
        var error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.toString(),
                msg
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ErrorResponseException.class) // excepciones que ya traen status
    public ResponseEntity<ErrorResponse> handleErrorResponseException(ErrorResponseException ex) {
        var status = HttpStatus.valueOf(ex.getStatusCode().value());
        var error = new ErrorResponse(
                status.value(),
                status.toString(),
                ex.getBody() != null && ex.getBody().getDetail() != null ? ex.getBody().getDetail() : ex.getMessage()
        );
        return new ResponseEntity<>(error, status);
    }

    @ExceptionHandler(Exception.class) // deja este al final
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex) {
        var error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.toString(),
                ex.getMessage() != null ? ex.getMessage() : "Error interno"
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
