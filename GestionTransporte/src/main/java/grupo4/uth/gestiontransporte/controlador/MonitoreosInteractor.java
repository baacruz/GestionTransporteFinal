package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.Monitoreo;

public interface MonitoreosInteractor {
    void obtenerMonitoreos();
    void crearMonitoreo(Monitoreo nuevo);
    void actualizarMonitoreo(Monitoreo monitoreoSeleccionado);
    void eliminarMonitoreo(Monitoreo monitoreoSeleccionado);
}
