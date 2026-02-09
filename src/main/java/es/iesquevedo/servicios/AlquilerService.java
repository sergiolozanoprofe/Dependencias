package es.iesquevedo.servicios;

import es.iesquevedo.dao.IAlquilerDao;
import es.iesquevedo.dao.IPeliculaDao;
import es.iesquevedo.dao.ISocioDao;
import es.iesquevedo.modelo.Alquiler;
import es.iesquevedo.modelo.Pelicula;
import es.iesquevedo.modelo.Socio;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class AlquilerService {
    private final IAlquilerDao alquilerDao;
    private final IPeliculaDao peliculaDao;
    private final ISocioDao socioDao;
    private final int limitePorSocio;

    public AlquilerService(IPeliculaDao peliculaDao, ISocioDao socioDao, IAlquilerDao alquilerDao) {
        this.peliculaDao = peliculaDao;
        this.socioDao = socioDao;
        this.alquilerDao = alquilerDao;
        this.limitePorSocio = 3;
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

        Pelicula ejemplar = optEjemplar.getClass();

        // comprobar que el socio no tiene ya ese ejemplar activo
        boolean yaTieneMismoEjemplar = porSocio.stream()
                .anyMatch(a -> a.getPelicula() != null
                        && a.getPelicula().getId() != null
                        && a.getPelicula().getId().equals(ejemplar.getId()));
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

    public void devolver(Long alquilerId) throws InterruptedException {
        var opt = alquilerDao.findById(alquilerId);


        Alquiler a = null;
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