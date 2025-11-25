package grupo4.uth.gestiontransporte.vista;

import grupo4.uth.gestiontransporte.data.Monitoreo;

import java.util.List;

public interface MonitoreosViewModel {
    void mostrarMensajeError(String mensaje);
    void mostrarMensajeExito(String mensaje);
    void mostrarMonitoreos(List<Monitoreo> items);
}
