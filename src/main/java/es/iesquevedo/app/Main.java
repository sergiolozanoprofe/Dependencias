package es.iesquevedo.app;

import es.iesquevedo.dao.*;
import es.iesquevedo.dao.AlquilerDao;
import es.iesquevedo.servicios.AlquilerService;
import java.util.Scanner;
import es.iesquevedo.dao.PeliculaDao;
import es.iesquevedo.dao.SocioDao;

public class Main {
    public static void main(String[] args) {

        String base = System.getProperty("user.dir");

        AlquilerDao alquilerDao = new JsonAlquilerDao(base + "/alquileres.json");
        PeliculaDao peliculaDao = new JsonPeliculaDao(base + "/peliculas.json");
        SocioDao socioDao = new JsonSocioDao(base + "/socios.json");

        AlquilerService service =
                new AlquilerService(alquilerDao, peliculaDao, socioDao);

        ConsoleApp app = new ConsoleApp(peliculaDao, socioDao, service); // ← importante

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                System.out.print("Elige una opción: ");
                String opt = scanner.nextLine().trim();
                switch (opt) {
                    case "1" -> app.crearPelicula(scanner);
                    case "2" -> app.listarPeliculas();
                    case "3" -> app.crearSocio(scanner);
                    case "4" -> app.listarSocios();
                    case "5" -> app.alquilar(scanner);
                    case "6" -> app.listarAlquileres();
                    case "7" -> app.listarAlquileresPorSocio(scanner);
                    case "8" -> app.devolver(scanner);
                    case "0" -> {
                        running = false;
                        System.out.println("Saliendo...");
                    }
                    default -> System.out.println("Opción no válida");
                }
                System.out.println();
            }
        }
    }
    private static void printMenu() {
        System.out.println("""
            
            ==== VIDEOCLUB ====
            1. Crear película
            2. Listar películas
            3. Crear socio
            4. Listar socios
            5. Alquilar
            6. Listar alquileres
            7. Listar alquileres por socio
            8. Devolver
            0. Salir
            """);
    }
}
