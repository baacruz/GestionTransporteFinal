package grupo4.uth.gestiontransporte.vista;

import grupo4.uth.gestiontransporte.data.Vehiculo;
import java.util.List;

public interface VehiculosViewModel {
    void mostrarMensajeError(String mensaje);
    void mostrarMensajeExito(String mensaje);
    void mostrarVehiculos(List<Vehiculo> items);
}


