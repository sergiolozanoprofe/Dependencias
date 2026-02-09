package es.iesquevedo.servicios;

import es.iesquevedo.dao.*;
import es.iesquevedo.modelo.Alquiler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlquilerServiceTest {

    private AlquilerService service;

    @BeforeEach
    void setUp() {
        // Usar archivos de prueba
        String base = System.getProperty("user.dir");
        JsonPeliculaDao peliculaDao = new JsonPeliculaDao(base + "/peliculas_test.json");
        ISocioDao socioDao = new JsonSocioDao(base + "/socios_test.json");
        IAlquilerDao alquilerDao = new JsonAlquilerDao(base + "/alquileres_test.json");

        // Inyectar dependencias de prueba
        service = new AlquilerService((IPeliculaDao) peliculaDao, socioDao, alquilerDao);
    }

    @Test
    void testListarAlquileres() {
        // Act
        List<Alquiler> alquileres = service.listarAlquileres();

        // Assert
        assertNotNull(alquileres, "La lista de alquileres no debe ser null");
        assertEquals(2, alquileres.size(), "Debe haber 2 alquileres en el archivo de prueba");

        // Verificar datos específicos del primer alquiler
        Alquiler primero = alquileres.get(0);
        assertNotNull(primero, "El primer alquiler no debe ser null");
        assertEquals(1L, primero.getId(), "El ID del primer alquiler debe ser 1");

        System.out.println("✅ Test pasado correctamente");
        System.out.println("Alquileres encontrados: " + alquileres.size());
    }
}