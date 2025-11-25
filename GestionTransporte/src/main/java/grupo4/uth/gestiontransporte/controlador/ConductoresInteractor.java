package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.Conductor;

public interface ConductoresInteractor {
    void obtenerConductores();
    void crearConductor(Conductor nuevo);
    void actualizarConductor(Conductor  conductorSeleccionado);
    void eliminarConductor(Conductor conductorSeleccionado);
}
