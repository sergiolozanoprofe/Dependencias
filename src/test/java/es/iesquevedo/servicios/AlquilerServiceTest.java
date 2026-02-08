package es.iesquevedo.servicios;

import es.iesquevedo.dao.JsonAlquilerDao;
import es.iesquevedo.dao.JsonPeliculaDao;
import es.iesquevedo.dao.JsonSocioDao;
import es.iesquevedo.dao.AlquilerDao;
import es.iesquevedo.dao.PeliculaDao;
import es.iesquevedo.dao.SocioDao;
import es.iesquevedo.modelo.Alquiler;
import org.junit.jupiter.api.Test;

import java.net.URL;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AlquilerServiceTest {

    @Test
    public void listarAlquileres_debeDevolverAlquileresDesdeJsonDePrueba() throws Exception {
        URL pelUrl = getClass().getResource("/peliculas_test.json");
        URL socUrl = getClass().getResource("/socios_test.json");
        URL alqUrl = getClass().getResource("/alquileres_test.json");
        assertNotNull(pelUrl, "peliculas_test.json no encontrada en src/test/resources");
        assertNotNull(socUrl, "socios_test.json no encontrada en src/test/resources");
        assertNotNull(alqUrl, "alquileres_test.json no encontrada en src/test/resources");

        String pelPath = Paths.get(pelUrl.toURI()).toString();
        String socPath = Paths.get(socUrl.toURI()).toString();
        String alqPath = Paths.get(alqUrl.toURI()).toString();

        PeliculaDao peliculaDao = new JsonPeliculaDao(pelPath);
        SocioDao socioDao = new JsonSocioDao(socPath);
        AlquilerDao alquilerDao = new JsonAlquilerDao(alqPath);

        AlquilerService service = new AlquilerService(alquilerDao, peliculaDao, socioDao, 3);

        List<Alquiler> lista = service.listarAlquileres();
        assertNotNull(lista);
        assertEquals(1, lista.size(), "Debe devolver 1 alquiler (según alquileres_test.json)");
        Alquiler a = lista.get(0);
        assertNotNull(a.getSocio());
        assertNotNull(a.getPelicula());
        assertEquals("12345678A", a.getSocio().getDni());
    }
}
