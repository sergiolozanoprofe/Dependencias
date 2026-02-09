package es.iesquevedo.servicios;

import es.iesquevedo.dao.AlquilerDao;
import es.iesquevedo.dao.JsonAlquilerDao;
import es.iesquevedo.dao.JsonPeliculaDao;
import es.iesquevedo.dao.JsonSocioDao;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlquilerServiceTest {

    @Test
    void listarAlquileres_conJsonTest_devuelveDatosCorrectos() {

        String basePath = "src/test/resources";

        AlquilerDao alquilerDao = new JsonAlquilerDao(basePath + "/alquileres_test.json");
        var peliculaDao = new JsonPeliculaDao(basePath + "/peliculas_test.json");
        var socioDao = new JsonSocioDao(basePath + "/socios_test.json");

        AlquilerService service = new AlquilerService(alquilerDao, peliculaDao, socioDao, 3);

        var alquileres = service.listarAlquileres();

        assertNotNull(alquileres);
        assertEquals(3, alquileres.size());

        // comprobar datos del primer alquiler
        var primer = alquileres.get(0);
        assertEquals(1L, primer.getId());
        assertEquals("12345678A", primer.getSocio().getDni());
        assertEquals("Matrix", primer.getPelicula().getTitulo());
    }
}
