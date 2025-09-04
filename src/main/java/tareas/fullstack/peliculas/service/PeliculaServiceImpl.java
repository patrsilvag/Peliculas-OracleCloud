package tareas.fullstack.peliculas.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tareas.fullstack.peliculas.model.Pelicula;
import tareas.fullstack.peliculas.repository.PeliculaRepository;

import java.util.List;
import java.util.Optional;

@Service                   // <-- NECESARIO para que Spring lo registre como bean
@Transactional(readOnly = true)
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository repository;

    public PeliculaServiceImpl(PeliculaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Pelicula> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Pelicula> listarTodas() {
        return repository.findAll();
    }
}
