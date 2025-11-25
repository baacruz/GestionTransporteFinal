package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.ResponseRutas;
import grupo4.uth.gestiontransporte.data.Ruta;
import grupo4.uth.gestiontransporte.modelo.DatabaseRepositoryImpl;
import grupo4.uth.gestiontransporte.vista.RutasViewModel;

public class RutasInteractorImpl implements RutasInteractor{

    private DatabaseRepositoryImpl modelo;
    private RutasViewModel vista;

    public RutasInteractorImpl(RutasViewModel vista) {
        this.vista = vista;
        this.modelo = DatabaseRepositoryImpl.getInstance("https://oracleapex.com", 20L);
    }

    @Override
    public void obtenerRutas() {
        try {
            ResponseRutas response = modelo.consultarRutas();
            if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
                vista.mostrarMensajeError("No se encontraron rutas.");
            } else {
                vista.mostrarRutas(response.getItems());
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void crearRuta(Ruta nueva) {
        try {
            boolean exito = modelo.crearRuta(nueva);
            if (exito) {
                vista.mostrarMensajeExito("Ruta registrada exitosamente!");
                this.obtenerRutas();
            } else {
                vista.mostrarMensajeError("No se pudo registrar la ruta.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void actualizarRuta(Ruta modificar) {
        try {
            boolean exito = modelo.actualizarRuta(modificar);
            if (exito) {
                vista.mostrarMensajeExito("Ruta modificada exitosamente!");
                this.obtenerRutas();
            } else {
                vista.mostrarMensajeError("Error: No se pudo modificar la ruta.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void eliminarRuta(Ruta eliminar) {
        try {
            boolean exito = modelo.eliminarRuta(eliminar);
            if (exito) {
                vista.mostrarMensajeExito("Ruta eliminada exitosamente!");
                this.obtenerRutas();
            } else {
                vista.mostrarMensajeError("Error: No se pudo eliminar la ruta.");
            }
        } catch (Exception e) {
            vista.mostrarMensajeError(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }



}
