package biblioteca.service;

import java.time.LocalDate;

public class Prestamo {

    private final int id;
    private final Estudiante estudiante;
    private final Libro libro;
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal;
    private boolean activo;

    public Prestamo(int id, Estudiante estudiante, Libro libro, LocalDate fechaPrestamo, int diasPlazo) {
        this.id = id;
        this.estudiante = estudiante;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionEsperada = fechaPrestamo.plusDays(diasPlazo);
        this.fechaDevolucionReal = null;
        this.activo = true;
    }

    public int getId() {
        return id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Libro getLibro() {
        return libro;
    }

    public LocalDate getFechaDevolucionEsperada() {
        return fechaDevolucionEsperada;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    public boolean isActivo() {
        return activo;
    }

    public void marcarDevuelto(LocalDate fechaReal) {
        this.fechaDevolucionReal = fechaReal;
        this.activo = false;
        this.libro.setDisponible(true);
    }

    @Override
    public String toString() {
        String estado = activo
                ? "ACTIVO (Devolución esperada: " + fechaDevolucionEsperada + ")"
                : "DEVUELTO (Fecha real: " + fechaDevolucionReal + ")";

        return String.format("ID #%d | Libro: %s | Estudiante: %s | Préstamo: %s | Estado: %s",
                id, libro.getTitulo(), estudiante.getNombreCompleto(), fechaPrestamo, estado);
    }
}
