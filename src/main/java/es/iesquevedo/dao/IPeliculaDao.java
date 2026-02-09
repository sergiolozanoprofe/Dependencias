package es.iesquevedo.dao;

import es.iesquevedo.modelo.Pelicula;
import java.util.List;

public interface IPeliculaDao {
    List<Pelicula> getAll();
    Pelicula getById(int id);
    void save(Pelicula pelicula);
    void update(Pelicula pelicula);
    void delete(int id);

    Object findAvailableByTitulo(String titulo);

}