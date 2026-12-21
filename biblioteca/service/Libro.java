package biblioteca.service;

public class Libro {

    private final String codigo;
    private final String titulo;
    private boolean disponible;

    public Libro(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponible = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + titulo + (disponible ? " - Disponible" : " - Prestado");
    }
}
