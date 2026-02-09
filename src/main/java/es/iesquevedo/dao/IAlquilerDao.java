package es.iesquevedo.dao;

import es.iesquevedo.modelo.Alquiler;

import java.util.List;

public interface IAlquilerDao {
    List<Alquiler> getAll();
    Alquiler getById(int id);
    Alquiler save(Alquiler alquiler);
    void update(Alquiler alquiler);
    void delete(int id);

    List<Alquiler> findBySocio(String dni);

    Object findById(Long alquilerId);

    List<Alquiler> findAll();
}