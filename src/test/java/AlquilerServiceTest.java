import es.iesquevedo.dao.*;
import es.iesquevedo.modelo.Alquiler;
import es.iesquevedo.modelo.Pelicula;
import es.iesquevedo.modelo.Socio;
import es.iesquevedo.servicios.AlquilerService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class AlquilerServiceTest {

    @Test
    void listarAlquileres_funciona_con_datos_test() {

        AlquilerDao alquilerDao = new JsonAlquilerDao("alquileres_test.json");
        PeliculaDao peliculaDao = new JsonPeliculaDao("peliculas_test.json");
        SocioDao socioDao = new JsonSocioDao("socios_test.json");

        AlquilerService service =
                new AlquilerService(alquilerDao, peliculaDao, socioDao);


        Socio socio = new Socio("123A", "Marcco Jimenez");
        Pelicula peli = new Pelicula("Scott Pilgrim vs the world", 2010, BigDecimal.TEN);

        socioDao.save(socio);
        peliculaDao.save(peli);


        Pelicula peliPersistida = peliculaDao.findAvailableByTitulo("Matrix").orElseThrow();

        service.alquilar(socio, peliPersistida);


        List<Alquiler> resultado = service.listarAlquileres();

        assertNotNull(resultado);
        assertFalse(resultado.isEmpty());
    }

}
