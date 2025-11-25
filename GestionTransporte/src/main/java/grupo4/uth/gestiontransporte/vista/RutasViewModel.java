package grupo4.uth.gestiontransporte.vista;

import grupo4.uth.gestiontransporte.data.Ruta;
import java.util.List;

public interface RutasViewModel {
    void mostrarMensajeError(String mensaje);
    void mostrarMensajeExito(String mensaje);
    void mostrarRutas(List<Ruta> items);
}
