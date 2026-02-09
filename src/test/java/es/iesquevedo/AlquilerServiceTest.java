package es.iesquevedo;

import es.iesquevedo.dao.JsonAlquilerDao;
import es.iesquevedo.dao.JsonPeliculaDao;
import es.iesquevedo.dao.JsonSocioDao;
import es.iesquevedo.interfaces.AlquilerDao;
import es.iesquevedo.interfaces.PeliculaDao;
import es.iesquevedo.interfaces.SocioDao;
import es.iesquevedo.modelo.Alquiler;
import es.iesquevedo.servicios.AlquilerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlquilerServiceTest {

    private AlquilerService service;
    private AlquilerDao alquilerDao;
    private PeliculaDao peliculaDao;
    private SocioDao socioDao;

    @BeforeEach
    void setUp() {
        // Usar archivos _test para las pruebas
        String basePath = System.getProperty("user.dir");

        // Crear los DAOs con archivos de test
        alquilerDao = new JsonAlquilerDao(basePath + "/alquileres_test.json");
        peliculaDao = new JsonPeliculaDao(basePath + "/peliculas_test.json");
        socioDao = new JsonSocioDao(basePath + "/socios_test.json");

        // Inyectar dependencias en el servicio
        service = new AlquilerService(alquilerDao, peliculaDao, socioDao);
    }

    @Test
    void testListarAlquileresDevuelveLista() {
        // Ejecutar
        List<Alquiler> alquileres = service.listarAlquileres();

        // Verificar
        assertNotNull(alquileres, "La lista de alquileres no debe ser null");
        assertEquals(2, alquileres.size(), "Debe haber 2 alquileres en el archivo de test");
    }

    @Test
    void testListarAlquileresContieneAlquilerActivo() {
        // Ejecutar
        List<Alquiler> alquileres = service.listarAlquileres();

        // Buscar el alquiler activo (id=1, sin fecha de devolución)
        Alquiler alquilerActivo = alquileres.stream()
                .filter(a -> a.getId() != null && a.getId().equals(1L))
                .findFirst()
                .orElse(null);

        // Verificar
        assertNotNull(alquilerActivo, "Debe existir el alquiler con id=1");
        assertEquals("11111111A", alquilerActivo.getSocio().getDni(), "El DNI del socio debe ser 11111111A");
        assertEquals("Inception", alquilerActivo.getPelicula().getTitulo(), "La película debe ser Inception");
        assertNull(alquilerActivo.getFechaDevolucion(), "El alquiler debe estar activo (sin fecha de devolución)");
        assertFalse(alquilerActivo.isDevuelto(), "El alquiler no debe estar devuelto");
    }

    @Test
    void testListarAlquileresContieneAlquilerDevuelto() {
        // Ejecutar
        List<Alquiler> alquileres = service.listarAlquileres();

        // Buscar el alquiler devuelto (id=2, con fecha de devolución)
        Alquiler alquilerDevuelto = alquileres.stream()
                .filter(a -> a.getId() != null && a.getId().equals(2L))
                .findFirst()
                .orElse(null);

        // Verificar
        assertNotNull(alquilerDevuelto, "Debe existir el alquiler con id=2");
        assertEquals("22222222B", alquilerDevuelto.getSocio().getDni(), "El DNI del socio debe ser 22222222B");
        assertEquals("Interstellar", alquilerDevuelto.getPelicula().getTitulo(), "La película debe ser Interstellar");
        assertNotNull(alquilerDevuelto.getFechaDevolucion(), "El alquiler debe tener fecha de devolución");
        assertTrue(alquilerDevuelto.isDevuelto(), "El alquiler debe estar devuelto");
    }

    @Test
    void testListarPorSocioDevuelveAlquileresCorrectos() {
        // Ejecutar
        List<Alquiler> alquileresSocio = service.listarPorSocio("11111111A");

        // Verificar
        assertNotNull(alquileresSocio, "La lista no debe ser null");
        assertEquals(1, alquileresSocio.size(), "El socio 11111111A debe tener 1 alquiler");
        assertEquals("Inception", alquileresSocio.get(0).getPelicula().getTitulo());
    }

    @Test
    void testListarPorSocioInexistenteDevuelveListaVacia() {
        // Ejecutar
        List<Alquiler> alquileres = service.listarPorSocio("99999999Z");

        // Verificar
        assertNotNull(alquileres, "La lista no debe ser null");
        assertTrue(alquileres.isEmpty(), "La lista debe estar vacía para un socio inexistente");
    }
}