package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.Vehiculo;

public interface VehiculosInteractor {
    void obtenerVehiculos();
    void crearVehiculo(Vehiculo nuevo);
    void actualizarVehiculo(Vehiculo vehiculoSeleccionado);
    void eliminarVehiculo(Vehiculo vehiculoSeleccionado);
}


