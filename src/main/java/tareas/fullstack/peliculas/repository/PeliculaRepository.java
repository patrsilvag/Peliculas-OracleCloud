package tareas.fullstack.peliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tareas.fullstack.peliculas.model.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> { }
