package grupo4.uth.gestiontransporte.vista;


import grupo4.uth.gestiontransporte.data.Conductor;

import java.util.List;

public interface ConductoresViewModel {
    void mostrarMensajeError(String mensaje);
    void mostrarMensajeExito(String mensaje);
    void mostrarConductores(List<Conductor> items);
}