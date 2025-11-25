package grupo4.uth.gestiontransporte.beans;

import grupo4.uth.gestiontransporte.controlador.MonitoreosInteractor;
import grupo4.uth.gestiontransporte.controlador.MonitoreosInteractorImpl;
import grupo4.uth.gestiontransporte.data.Monitoreo;
import grupo4.uth.gestiontransporte.vista.MonitoreosViewModel;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("MonitoreosBean")
@ViewScoped
public class MonitoreosBean implements Serializable, MonitoreosViewModel{
    private Monitoreo monitoreo;
    private List<Monitoreo> items;
    private MonitoreosInteractor controlador;
    private Monitoreo monitoreoSeleccionado;

    public MonitoreosBean() {
        this.monitoreo = new Monitoreo();
        this.monitoreoSeleccionado = new Monitoreo();
        this.items = new ArrayList<>();

        this.controlador = new MonitoreosInteractorImpl(this);
        this.controlador.obtenerMonitoreos();
    }

    public void registrarMonitoreo() {
        controlador.crearMonitoreo(monitoreo);
        monitoreo = new Monitoreo();

    }

    public List<Monitoreo> obtenerMonitoreos() {
        return items;
    }

    // ViewModel methods
    @Override
    public void mostrarMensajeError(String mensaje) {
        showError("Error",mensaje);
    }

    @Override
    public void mostrarMensajeExito(String mensaje) {
        showInfo("Éxito", mensaje);
    }

    @Override
    public void mostrarMonitoreos(List<Monitoreo> items) {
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

    public Monitoreo getMonitoreo() {
        return monitoreo;
    }

    public void setMonitoreo(Monitoreo monitoreo) {
        this.monitoreo = monitoreo;
    }

    public Monitoreo getMonitoreoSeleccionado() {
        return monitoreoSeleccionado;
    }

    public void setMonitoreoSeleccionado(Monitoreo monitoreoSeleccionado) {
        this.monitoreoSeleccionado = monitoreoSeleccionado;
    }

    public void guardarCambios() {
        if (this.monitoreoSeleccionado.getId() == null) {
            mostrarMensajeError("Debes seleccionar un monitoreo");
        } else {
            this.controlador.actualizarMonitoreo(this.monitoreoSeleccionado);
        }
        PrimeFaces.current().executeScript("PF('manageDialog').hide()");
        PrimeFaces.current().ajax().update("formVehiculos:growl", "formVehiculos:vehiculosTable"); //Modificar segun xhtml
    }

    public void eliminarMonitoreo() {
        if (this.monitoreoSeleccionado.getId() == null) {
            mostrarMensajeError("Debes seleccionar un monitoreo");
        } else {
            this.controlador.eliminarMonitoreo(this.monitoreoSeleccionado);
        }
        PrimeFaces.current().executeScript("PF('manageDialog').hide()");
        PrimeFaces.current().ajax().update("formVehiculos:growl", "formVehiculos:vehiculosTable"); //xhtml
    }



}
