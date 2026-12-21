
package biblioteca.ui;

import biblioteca.repository.MemoriaPrestamoRepository;
import biblioteca.service.PrestamoRepository;
import biblioteca.service.PrestamoService;

public class Main {
     public static void main(String[] args) {
        PrestamoRepository repository = new MemoriaPrestamoRepository();
        PrestamoService service = new PrestamoService(repository);
        ConsolaBibliotecaUI ui = new ConsolaBibliotecaUI(service);
        ui.iniciar();
    }
}
