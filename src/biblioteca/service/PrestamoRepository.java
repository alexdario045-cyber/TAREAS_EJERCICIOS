
package biblioteca.service;

import java.util.List;
import java.util.Optional;


public interface PrestamoRepository {
    int generarSiguienteId();
    void guardar(Prestamo prestamo);
    List<Prestamo> buscarPorCedula(String cedula);
    long contarActivosPorCedula(String cedula);
    Optional<Prestamo> buscarPorId(int id);
}
