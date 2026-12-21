package biblioteca.service;

public class Estudiante {

    private final String cedula;
    private final String nombreCompleto;

    public Estudiante(String cedula, String nombreCompleto) {
        this.cedula = cedula;
        this.nombreCompleto = nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    @Override
    public String toString() {
        return nombreCompleto + " (C.I.: " + cedula + ")";
    }
}
