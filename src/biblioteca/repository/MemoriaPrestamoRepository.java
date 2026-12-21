package biblioteca.repository;

import biblioteca.service.Prestamo;
import biblioteca.service.PrestamoRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MemoriaPrestamoRepository implements PrestamoRepository {

    private final List<Prestamo> prestamos;
    private int secuenciaId;

    public MemoriaPrestamoRepository() {
        this.prestamos = new ArrayList<>();
        this.secuenciaId = 1;
    }

    @Override
    public int generarSiguienteId() {
        return secuenciaId++;
    }

    @Override
    public void guardar(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    @Override
    public List<Prestamo> buscarPorCedula(String cedula) {
        return prestamos.stream()
                .filter(p -> p.getEstudiante().getCedula().equals(cedula))
                .toList();
    }

    @Override
    public long contarActivosPorCedula(String cedula) {
        return prestamos.stream()
                .filter(p -> p.getEstudiante().getCedula().equals(cedula) && p.isActivo())
                .count();
    }

    @Override
    public Optional<Prestamo> buscarPorId(int id) {
        return prestamos.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }
}
