package es.iesquevedo.dao;

import es.iesquevedo.modelo.Socio;

import java.util.Collection;
import java.util.List;

public interface ISocioDao {
    List<Socio> getAll();
    Socio getById(int id);
    Socio save(Socio socio);
    void update(Socio socio);
    void delete(int id);

    Collection<Object> findByDni(String dni);
}

