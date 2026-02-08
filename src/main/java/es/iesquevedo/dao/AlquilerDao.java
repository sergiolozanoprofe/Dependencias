package es.iesquevedo.dao;

import es.iesquevedo.modelo.Alquiler;

import java.util.List;
import java.util.Optional;

public interface AlquilerDao {
        Alquiler save(Alquiler alquiler);
        List<Alquiler> findAll();
        Optional<Alquiler> findById(Long id);
        List<Alquiler> findByDniSocio(String dni);
        boolean deleteById(Long id);

        List<Alquiler> findBySocio(String dni);
}
