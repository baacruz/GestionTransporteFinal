package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.Conductor;
import grupo4.uth.gestiontransporte.data.ResponseConductores;
import grupo4.uth.gestiontransporte.modelo.DatabaseRepositoryImpl;
import grupo4.uth.gestiontransporte.vista.ConductoresViewModel;

public class ConductoresInteractorImpl implements ConductoresInteractor {

    private DatabaseRepositoryImpl modelo;
    private ConductoresViewModel vista;

    public ConductoresInteractorImpl(ConductoresViewModel vista) {
        this.vista = vista;
        this.modelo = DatabaseRepositoryImpl.getInstance("https://oracleapex.com", 20L);
    }

    @Override
    public void obtenerConductores() {
        try {
            ResponseConductores response = modelo.consultarConductores();
            if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
                vista.mostrarMensajeError("No se encontraron conductores.");
            } else {
                vista.mostrarConductores(response.getItems());
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void crearConductor(Conductor nuevo) {
        try {
            boolean exito = modelo.crearConductor(nuevo);
            if (exito) {
                vista.mostrarMensajeExito("Conductor registrado exitosamente!");
                this.obtenerConductores();
            } else {
                vista.mostrarMensajeError("No se pudo registrar el conductor.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void actualizarConductor(Conductor modificar) {
        try {
            boolean exito = modelo.actualizarConductor(modificar);
            if (exito) {
                vista.mostrarMensajeExito("Conductor modificado exitosamente!");
                this.obtenerConductores();
            } else {
                vista.mostrarMensajeError("No se pudo modificar el conductor.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarConductor(Conductor eliminar) {
        try {
            boolean exito = modelo.eliminarConductor(eliminar);
            if (exito) {
                vista.mostrarMensajeExito("Conductor eliminado exitosamente!");
                this.obtenerConductores();
            } else {
                vista.mostrarMensajeError("Error: No se pudo eliminar el conductor.");
            }
            // NO retornes ningún valor aquí
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }
}