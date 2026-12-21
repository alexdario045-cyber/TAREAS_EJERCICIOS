
package biblioteca.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class PrestamoService {
    private final PrestamoRepository prestamoRepository;
    private static final double TARIFA_MULTA_DIARIA = 0.50;
    private static final int MAX_PRESTAMOS_ACTIVOS = 3;

    public PrestamoService(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    public Prestamo registrarPrestamo(Estudiante estudiante, Libro libro, LocalDate fechaPrestamo, int diasPlazo) {
        long activos = prestamoRepository.contarActivosPorCedula(estudiante.getCedula());
        if (activos >= MAX_PRESTAMOS_ACTIVOS) {
            throw new IllegalStateException("El estudiante ya alcanzó el límite de " + MAX_PRESTAMOS_ACTIVOS + " préstamos activos.");
        }

        if (!libro.isDisponible()) {
            throw new IllegalStateException("El libro '" + libro.getTitulo() + "' no está disponible.");
        }

        int nuevoId = prestamoRepository.generarSiguienteId();
        Prestamo prestamo = new Prestamo(nuevoId, estudiante, libro, fechaPrestamo, diasPlazo);
        libro.setDisponible(false);
        prestamoRepository.guardar(prestamo);

        return prestamo;
    }

    public double calcularMulta(int idPrestamo, LocalDate fechaCalculo) {
        Prestamo prestamo = prestamoRepository.buscarPorId(idPrestamo)
                .orElseThrow(() -> new IllegalArgumentException("No se encontró el préstamo con ID: " + idPrestamo));

        LocalDate fechaEsperada = prestamo.getFechaDevolucionEsperada();
        if (fechaCalculo.isAfter(fechaEsperada)) {
            long diasAtraso = ChronoUnit.DAYS.between(fechaEsperada, fechaCalculo);
            return diasAtraso * TARIFA_MULTA_DIARIA;
        }
        return 0.0;
    }

    public List<Prestamo> consultarHistorialPorCedula(String cedula) {
        return prestamoRepository.buscarPorCedula(cedula);
    }

    public void registrarDevolucion(int idPrestamo, LocalDate fechaReal) {
        Prestamo prestamo = prestamoRepository.buscarPorId(idPrestamo)
                .orElseThrow(() -> new IllegalArgumentException("No se encontró el préstamo con ID: " + idPrestamo));

        if (!prestamo.isActivo()) {
            throw new IllegalStateException("El préstamo #" + idPrestamo + " ya fue devuelto.");
        }
        prestamo.marcarDevuelto(fechaReal);
    }
}
