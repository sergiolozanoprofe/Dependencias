package es.iesquevedo.servicios;

import es.iesquevedo.dao.interfaces.AlquilerDao;
import es.iesquevedo.dao.interfaces.PeliculaDao;
import es.iesquevedo.dao.interfaces.SocioDao;
import es.iesquevedo.dao.JsonAlquilerDao;
import es.iesquevedo.dao.JsonPeliculaDao;
import es.iesquevedo.dao.JsonSocioDao;
import es.iesquevedo.modelo.Alquiler;
import es.iesquevedo.modelo.Pelicula;
import es.iesquevedo.modelo.Socio;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class AlquilerService {

    private final AlquilerDao alquilerDao;
    private final PeliculaDao peliculaDao;
    private final SocioDao socioDao;
    private final int limitePorSocio;

    // Constructor principal inyectable
    public AlquilerService(AlquilerDao alquilerDao,
                           PeliculaDao peliculaDao,
                           SocioDao socioDao,
                           int limitePorSocio) {
        this.alquilerDao = alquilerDao;
        this.peliculaDao = peliculaDao;
        this.socioDao = socioDao;
        this.limitePorSocio = limitePorSocio;
    }

    // Constructor de conveniencia usando rutas
    public AlquilerService(String basePath) {
        this(new JsonAlquilerDao(basePath + "/alquileres.json"),
                new JsonPeliculaDao(basePath + "/peliculas.json"),
                new JsonSocioDao(basePath + "/socios.json"),
                3);
    }

    public Alquiler alquilar(Socio socio, Pelicula pelicula) {
        if (socio == null) throw new RuntimeException("Socio nulo");
        if (pelicula == null) throw new RuntimeException("Pelicula nula");

        // asegurar que socio existe
        if (socioDao.findByDni(socio.getDni()).isEmpty()) {
            socioDao.save(socio);
        }

        // comprobar limite de socio
        List<Alquiler> porSocio = alquilerDao.findBySocio(socio.getDni()).stream()
                .filter(a -> !a.isDevuelto())
                .collect(Collectors.toList());
        if (porSocio.size() >= limitePorSocio) {
            throw new RuntimeException("El socio ha alcanzado el límite de alquileres activos: " + limitePorSocio);
        }

        // buscar un ejemplar disponible de la pelicula
        var optEjemplar = peliculaDao.findAvailableByTitulo(pelicula.getTitulo());
        if (optEjemplar.isEmpty()) {
            throw new RuntimeException("No hay ejemplares disponibles para: " + pelicula.getTitulo());
        }
        Pelicula ejemplar = optEjemplar.get();

        // comprobar que el socio no tiene ya ese ejemplar activo
        boolean yaTieneMismoEjemplar = porSocio.stream()
                .anyMatch(a -> a.getPelicula() != null && a.getPelicula().getId() != null &&
                        a.getPelicula().getId().equals(ejemplar.getId()));
        if (yaTieneMismoEjemplar) {
            throw new RuntimeException("El socio ya tiene alquilado ese ejemplar (id=" + ejemplar.getId() + ")");
        }

        // marcar no disponible
        ejemplar.setDisponible(false);
        peliculaDao.save(ejemplar);

        // crear alquiler apuntando al ejemplar
        Alquiler alquiler = new Alquiler(socio, ejemplar, LocalDate.now());
        return alquilerDao.save(alquiler);
    }

    public void devolver(Long alquilerId) {
        var opt = alquilerDao.findById(alquilerId);
        if (opt.isEmpty()) throw new RuntimeException("Alquiler no encontrado: " + alquilerId);
        Alquiler a = opt.get();
        if (a.isDevuelto()) throw new RuntimeException("Alquiler ya devuelto: " + alquilerId);
        a.setFechaDevolucion(LocalDate.now());
        alquilerDao.save(a);

        // marcar ejemplar disponible otra vez
        Pelicula ejemplar = a.getPelicula();
        if (ejemplar != null && ejemplar.getId() != null) {
            ejemplar.setDisponible(true);
            peliculaDao.save(ejemplar);
        }
    }

    public List<Alquiler> listarAlquileres() {
        return alquilerDao.findAll();
    }

    public List<Alquiler> listarPorSocio(String dni) {
        return alquilerDao.findBySocio(dni);
    }
}

