package es.iesquevedo.dao.interfaces;
import es.iesquevedo.modelo.Pelicula;

import java.util.List;
import java.util.Optional;
public interface PeliculaDao {

    Pelicula save(Pelicula pelicula);

    Optional<Pelicula> findById(Long id);

    List<Pelicula> findAll();

    List<Pelicula> findAvailableByTitulo(String titulo);
}
