package tareas.fullstack.peliculas.controller;

import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tareas.fullstack.peliculas.model.Pelicula;
import tareas.fullstack.peliculas.service.PeliculaService;

import java.util.List;

@RestController
@RequestMapping("/api")   // <-- prefijo de toda la API
@Validated
public class PeliculaController {

    private final PeliculaService service; // 👉 Inyectamos la interfaz, no la clase concreta

    public PeliculaController(PeliculaService service) {
        this.service = service;  // Spring inyecta PeliculaServiceImpl
    }

    // GET /peliculas/{id}
    @GetMapping("/peliculas/{id}")
    public ResponseEntity<Pelicula> getById(@PathVariable @Min(1) Long id) {
        Pelicula peli = service.obtenerPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Película no encontrada"));
        return ResponseEntity.ok(peli);
    }

    
    // GET /peliculas
    @GetMapping("/peliculas")
    public ResponseEntity<List<Pelicula>> getAll() {
        return ResponseEntity.ok(service.listarTodas());
    }
}
