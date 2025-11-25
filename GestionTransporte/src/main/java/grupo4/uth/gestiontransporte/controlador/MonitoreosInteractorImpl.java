package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.*;
import grupo4.uth.gestiontransporte.modelo.DatabaseRepositoryImpl;
import grupo4.uth.gestiontransporte.vista.MonitoreosViewModel;


public class MonitoreosInteractorImpl implements MonitoreosInteractor{

    private DatabaseRepositoryImpl modelo;
    private MonitoreosViewModel vista;

    public MonitoreosInteractorImpl(MonitoreosViewModel vista) {
        this.vista = vista;
        this.modelo = DatabaseRepositoryImpl.getInstance("https://oracleapex.com", 20L);
    }

    @Override
    public void obtenerMonitoreos() {
        try {
            ResponseMonitoreos response = modelo.consultarMonitoreos();
            if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
                vista.mostrarMensajeError("No se encontraron monitoreos.");
            } else {
                vista.mostrarMonitoreos(response.getItems());
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void crearMonitoreo(Monitoreo nuevo) {
        try {
            boolean exito = modelo.crearMonitoreo(nuevo);
            if (exito) {
                vista.mostrarMensajeExito("Monitoreo registrado exitosamente!");
                this.obtenerMonitoreos();
            } else {
                vista.mostrarMensajeError("No se pudo registrar el monitoreo.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void actualizarMonitoreo(Monitoreo modificar) {
        try {
            boolean exito = modelo.actualizarMonitoreo(modificar);
            if (exito) {
                vista.mostrarMensajeExito("Monitoreo modificado exitosamente!");
                this.obtenerMonitoreos();
            } else {
                vista.mostrarMensajeError("Error: No se pudo modificado el monitoreo.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarMonitoreo(Monitoreo eliminar) {
        try {
            boolean exito = modelo.eliminarMonitoreo(eliminar);
            if (exito) {
                vista.mostrarMensajeExito("Monitoreo eliminado exitosamente!");
                this.obtenerMonitoreos();
            } else {
                vista.mostrarMensajeError("Error: No se pudo eliminar el monitoreo.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }
}
