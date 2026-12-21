package biblioteca.ui;

import biblioteca.service.Estudiante;
import biblioteca.service.Libro;
import biblioteca.service.Prestamo;
import biblioteca.service.PrestamoService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsolaBibliotecaUI {

    private final PrestamoService prestamoService;
    private final Scanner scanner;
    private final Map<String, Libro> catalogoLibros;

    public ConsolaBibliotecaUI(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
        this.scanner = new Scanner(System.in);
        this.catalogoLibros = new HashMap<>();
        inicializarCatalogo();

    }

    private void inicializarCatalogo() {
        catalogoLibros.put("LIB-01", new Libro("LIB-01", "Clean Code"));
        catalogoLibros.put("LIB-02", new Libro("LIB-02", "Estructuras de Datos en Java"));
        catalogoLibros.put("LIB-03", new Libro("LIB-03", "Ingeniería de Software"));
        catalogoLibros.put("LIB-04", new Libro("LIB-04", "Redes de Computadoras"));
    }

    public void iniciar() {
        int opcion = 0;
        do {
            System.out.println("\n=== GESTION DE PRESTAMOS - BIBLIOTECA ===");
            System.out.println("1. Registrar prestamo");
            System.out.println("2. Calcular multa por retraso (y devolver libro)");
            System.out.println("3. Consultar historial por cedula");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
                switch (opcion) {
                    case 1 ->
                        opcionRegistrarPrestamo();
                    case 2 ->
                        opcionCalcularMulta();
                    case 3 ->
                        opcionConsultarHistorial();
                    case 4 ->
                        System.out.println("Cerrando sistema...");
                    default ->
                        System.out.println("Opcion invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número valido.");
            } catch (IllegalArgumentException | IllegalStateException | DateTimeParseException e) {
                System.out.println("Aviso: " + e.getMessage());
            }
        } while (opcion != 4);
    }

    private void opcionRegistrarPrestamo() {
        System.out.println("\nLibros en catalogo:");
        catalogoLibros.values().forEach(System.out::println);

        System.out.print("\nCedula del estudiante: ");
        String cedula = scanner.nextLine().trim();

        System.out.print("Nombre completo del estudiante: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Codigo del libro (ej. LIB-01): ");
        String codigo = scanner.nextLine().trim().toUpperCase();

        Libro libro = catalogoLibros.get(codigo);
        if (libro == null) {
            System.out.println("Error: Codigo de libro no encontrado.");
            return;
        }

        System.out.print("Fecha de prestamo (AAAA-MM-DD) [Enter para hoy]: ");
        String fechaInput = scanner.nextLine().trim();
        LocalDate fechaPrestamo = fechaInput.isEmpty() ? LocalDate.now() : LocalDate.parse(fechaInput);

        System.out.print("Días de plazo (ej. 7): ");
        int diasPlazo = Integer.parseInt(scanner.nextLine().trim());

        Estudiante estudiante = new Estudiante(cedula, nombre);
        Prestamo prestamo = prestamoService.registrarPrestamo(estudiante, libro, fechaPrestamo, diasPlazo);
        System.out.println("Préstamo registrado con exito:\n" + prestamo);
    }

    private void opcionCalcularMulta() {
        System.out.print("\nIngrese el ID del prestamo: ");
        int idPrestamo = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Fecha de calculo/devolucion (AAAA-MM-DD) [Enter para hoy]: ");
        String fechaInput = scanner.nextLine().trim();
        LocalDate fechaCalculo = fechaInput.isEmpty() ? LocalDate.now() : LocalDate.parse(fechaInput);

        double multa = prestamoService.calcularMulta(idPrestamo, fechaCalculo);
        System.out.printf("Multa calculada: $%.2f USD%n", multa);

        System.out.print("¿Desea marcar el libro como devuelto en esta fecha? (S/N): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("S")) {
            prestamoService.registrarDevolucion(idPrestamo, fechaCalculo);
            System.out.println("Libro marcado como devuelto.");
        }
    }

    private void opcionConsultarHistorial() {
        System.out.print("\nIngrese el número de cedula a consultar: ");
        String cedula = scanner.nextLine().trim();

        List<Prestamo> historial = prestamoService.consultarHistorialPorCedula(cedula);
        if (historial.isEmpty()) {
            System.out.println("No existen prestamos registrados para la cedula " + cedula);
        } else {
            System.out.println("\n--- Historial de Prestamos (" + cedula + ") ---");
            historial.forEach(System.out::println);
        }
    }
}
