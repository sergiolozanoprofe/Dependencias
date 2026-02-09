package es.iesquevedo.servicios;

import es.iesquevedo.dao.interfaces.AlquilerDao;
import es.iesquevedo.dao.interfaces.PeliculaDao;
import es.iesquevedo.dao.interfaces.SocioDao;
import es.iesquevedo.dao.JsonAlquilerDao;
import es.iesquevedo.dao.JsonPeliculaDao;
import es.iesquevedo.dao.JsonSocioDao;
import es.iesquevedo.modelo.Alquiler;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlquilerServiceTest {

    @Test
    void testListarAlquileres() {
        // Ruta donde pusiste los JSON de prueba
        String basePath = "src/test/resources";

        // Creamos DAOs usando interfaces
        AlquilerDao alquilerDao = new JsonAlquilerDao(basePath + "/alquileres_test.json");
        PeliculaDao peliculaDao = new JsonPeliculaDao(basePath + "/peliculas_test.json");
        SocioDao socioDao = new JsonSocioDao(basePath + "/socios_test.json");

        // Creamos el service usando los DAOs de prueba
        AlquilerService service = new AlquilerService(alquilerDao, peliculaDao, socioDao, 3);

        // Llamamos al método que queremos probar
        List<Alquiler> alquileres = service.listarAlquileres();

        // Comprobaciones básicas
        assertNotNull(alquileres, "La lista no debe ser nula");
        assertFalse(alquileres.isEmpty(), "La lista no debe estar vacía");

        // Comprobamos el primer alquiler coincide con nuestro JSON de test
        Alquiler primerAlquiler = alquileres.get(0);
        assertEquals("12345678A", primerAlquiler.getSocio().getDni());
        assertEquals("Matrix", primerAlquiler.getPelicula().getTitulo());
    }
}


