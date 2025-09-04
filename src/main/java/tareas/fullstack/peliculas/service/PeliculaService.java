package tareas.fullstack.peliculas.service;

import tareas.fullstack.peliculas.model.Pelicula;
import java.util.List;
import java.util.Optional;

public interface PeliculaService {
    Optional<Pelicula> obtenerPorId(Long id);
    List<Pelicula> listarTodas();
}
