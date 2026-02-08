package es.iesquevedo.dao;

import es.iesquevedo.modelo.Socio;

import java.util.List;
import java.util.Optional;

public interface SocioDao {
    Socio save(Socio socio);
    List<Socio> findAll();
    Optional<Socio> findByDni(String dni);
    boolean deleteByDni(String dni);

}
