package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.ResponseVehiculos;
import grupo4.uth.gestiontransporte.data.Vehiculo;
import grupo4.uth.gestiontransporte.modelo.DatabaseRepositoryImpl;
import grupo4.uth.gestiontransporte.vista.VehiculosViewModel;

public class VehiculosInteractorImpl implements VehiculosInteractor {

    private DatabaseRepositoryImpl modelo;
    private VehiculosViewModel vista;

    public VehiculosInteractorImpl(VehiculosViewModel vista) {
        this.vista = vista;
        this.modelo = DatabaseRepositoryImpl.getInstance("https://oracleapex.com", 20L);
    }

    @Override
    public void obtenerVehiculos() {
        try {
            ResponseVehiculos response = modelo.consultarVehiculos();
            if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
                vista.mostrarMensajeError("No se encontraron vehículos.");
            } else {
                vista.mostrarVehiculos(response.getItems());
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void crearVehiculo(Vehiculo nuevo) {
        try {
            boolean exito = modelo.crearVehiculo(nuevo);
            if (exito) {
                vista.mostrarMensajeExito("Vehículo registrado exitosamente!");
                this.obtenerVehiculos();
            } else {
                vista.mostrarMensajeError("No se pudo registrar el vehículo.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void actualizarVehiculo(Vehiculo modificar) {
        try {
            boolean exito = modelo.actualizarVehiculo(modificar);
            if (exito) {
                vista.mostrarMensajeExito("Vehículo modificado exitosamente!");
                this.obtenerVehiculos();
            } else {
                vista.mostrarMensajeError("Error: No se pudo modificado el vehículo.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarVehiculo(Vehiculo eliminar) {
        try {
            boolean exito = modelo.eliminarVehiculo(eliminar);
            if (exito) {
                vista.mostrarMensajeExito("Vehículo eliminado exitosamente!");
                this.obtenerVehiculos();
            } else {
                vista.mostrarMensajeError("Error: No se pudo eliminar el vehículo.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

}