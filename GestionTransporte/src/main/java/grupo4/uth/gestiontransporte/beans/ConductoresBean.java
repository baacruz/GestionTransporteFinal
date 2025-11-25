package grupo4.uth.gestiontransporte.beans;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;
import grupo4.uth.gestiontransporte.controlador.ConductoresInteractor;
import grupo4.uth.gestiontransporte.controlador.ConductoresInteractorImpl;
import grupo4.uth.gestiontransporte.data.Conductor;
import grupo4.uth.gestiontransporte.vista.ConductoresViewModel;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Named("ConductoresBean")
@ViewScoped
public class ConductoresBean implements Serializable, ConductoresViewModel {

    private Conductor conductor;
    private List<Conductor> items;
    private ConductoresInteractor controlador;
    private Conductor conductorSeleccionado;

    public ConductoresBean() {
        this.conductor = new Conductor();
        this.conductorSeleccionado = new Conductor();
        this.items = new ArrayList<>();

        this.controlador = new ConductoresInteractorImpl(this);
        this.controlador.obtenerConductores();
    }

    public void registrarConductor() {
        if (!validarConductor(conductor)) {
            return;
        }
        controlador.crearConductor(conductor);
        conductor = new Conductor();
    }

    public List<Conductor> obtenerConductores() {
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
    public void mostrarConductores(List<Conductor> items) {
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

    public Conductor getConductor() {
        return conductor;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }

    public Conductor getConductorSeleccionado() {
        return conductorSeleccionado;
    }

    public void setConductorSeleccionado(Conductor conductorSeleccionado) {
        this.conductorSeleccionado = conductorSeleccionado;
    }

    public void guardarCambios() {
        if (this.conductorSeleccionado.getId() == null) {
            mostrarMensajeError("Debes seleccionar un conductor");
            return;
        }
        if (!validarConductor(conductorSeleccionado)) {
            return;
        }
        this.controlador.actualizarConductor(this.conductorSeleccionado);
        PrimeFaces.current().executeScript("PF('manageDialog').hide()");
        PrimeFaces.current().ajax().update("formConductores:growl", "formConductores:conductoresTable");
    }

/*
    public void guardarCambios() {
        if (this.conductorSeleccionado.getId() == null) {
            mostrarMensajeError("Debes seleccionar un conductor");
        } else {
            this.controlador.actualizarConductor(this.conductorSeleccionado);
        }
        PrimeFaces.current().executeScript("PF('manageDialog').hide()");
        PrimeFaces.current().ajax().update("formConductores:growl", "formConductores:conductoresTable");
    }

 */

    public void eliminarConductor() {
        if (this.conductorSeleccionado.getId() == null) {
            mostrarMensajeError("Debes seleccionar un conductor");
        } else {
            this.controlador.eliminarConductor(this.conductorSeleccionado);
        }
        PrimeFaces.current().executeScript("PF('manageDialog').hide()");
        PrimeFaces.current().ajax().update("formConductores:growl", "formConductores:conductoresTable");
    }

    private boolean validarConductor(Conductor c) {
        if (c.getDni() == null || !c.getDni().trim().matches("\\d{13}")) {
            showError("DNI inválido", "Debe tener 13 números, sin espacios");
            return false;
        }
        if (c.getNombreCompleto() == null || c.getNombreCompleto().trim().length() < 3) {
            showError("Nombre inválido", "Debe contener un nombre válido");
            return false;
        }
        if (c.getTelefono() == null || !c.getTelefono().trim().matches("\\d{8}")) {
            showError("Teléfono inválido", "Debe tener 8 dígitos, sin espacios ni guion");
            return false;
        }
        if (c.getCorreo() == null || !c.getCorreo().trim().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            showError("Correo inválido", "El correo no es válido");
            return false;
        }
        if (c.getFechaVencimiento() == null || c.getFechaVencimiento().isBefore(LocalDate.now())) {
            showError("Fecha inválida", "La fecha de vencimiento no puede ser pasada");
            return false;
        }
        return true;
    }
}

