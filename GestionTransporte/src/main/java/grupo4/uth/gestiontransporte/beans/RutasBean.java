package grupo4.uth.gestiontransporte.beans;

import grupo4.uth.gestiontransporte.controlador.RutasInteractor;
import grupo4.uth.gestiontransporte.controlador.RutasInteractorImpl;
import grupo4.uth.gestiontransporte.data.Ruta;
import grupo4.uth.gestiontransporte.data.Rutas;
import grupo4.uth.gestiontransporte.vista.RutasViewModel;
import grupo4.uth.gestiontransporte.vista.VehiculosViewModel;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("RutasBean")
@ViewScoped
public class RutasBean implements Serializable, RutasViewModel {

    private Ruta ruta;
    private List<Ruta> items;
    private RutasInteractor controlador;
    private Ruta rutaSeleccionada;


    public RutasBean() {
        this.ruta = new Ruta();
        this.rutaSeleccionada = new Ruta();
        this.items = new ArrayList<>();

        this.controlador = new RutasInteractorImpl(this);
        this.controlador.obtenerRutas();
    }

    public void registrarRuta() {
        controlador.crearRuta(ruta);
        ruta = new Ruta();
    }

    public List<Ruta> obtenerRutas() {
        return items;
    }

    // ViewModel methods
    @Override
    public void mostrarMensajeError(String mensaje) {
        showError("Error", mensaje);
    }

    @Override
    public void mostrarMensajeExito(String mensaje) {
        showInfo("Éxito", mensaje);
    }

    @Override
    public void mostrarRutas(List<Ruta> items) {
        this.items = items;
    }

    // Growls
    public void showInfo(String title, String detail) {
        addMessage(FacesMessage.SEVERITY_INFO, title, detail);
    }

    public void showError(String title, String detail) {
        addMessage(FacesMessage.SEVERITY_ERROR, title, detail);
    }

    public void addMessage(FacesMessage.Severity severity, String title, String detail) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(severity, title, detail));
    }

    public Ruta getRuta() {
        return ruta;
    }

    public void setRuta(Ruta ruta) {
        this.ruta = ruta;
    }

    public Ruta getRutaSeleccionada() {
        return rutaSeleccionada;
    }

    public void setRutaSeleccionada(Ruta rutaSeleccionada) {
        this.rutaSeleccionada = rutaSeleccionada;
    }

    public void guardarCambios() {
        if (this.rutaSeleccionada.getId() == null) {
            mostrarMensajeError("Debes seleccionar una ruta");
        } else {
            this.controlador.actualizarRuta(this.rutaSeleccionada);
        }
        PrimeFaces.current().executeScript("PF('manageDialog').hide()");
        PrimeFaces.current().ajax().update("formRutas:growl", "formRutas:rutasTable");
    }

    public void eliminarRuta() {
        if (this.rutaSeleccionada.getId() == null) {
            mostrarMensajeError("Debes seleccionar una ruta");
        } else {
            this.controlador.eliminarRuta(this.rutaSeleccionada);
        }
        PrimeFaces.current().executeScript("PF('manageDialog').hide()");
        PrimeFaces.current().ajax().update("formRutas:growl", "formRutas:rutasTable");
    }

}
