package grupo4.uth.gestiontransporte.beans;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;
import grupo4.uth.gestiontransporte.controlador.VehiculosInteractor;
import grupo4.uth.gestiontransporte.controlador.VehiculosInteractorImpl;
import grupo4.uth.gestiontransporte.data.Conductor;
import grupo4.uth.gestiontransporte.data.ResponseConductores;
import grupo4.uth.gestiontransporte.data.Vehiculo;
import grupo4.uth.gestiontransporte.modelo.DatabaseRepositoryImpl;
import grupo4.uth.gestiontransporte.vista.VehiculosViewModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("VehiculosBean")
@ViewScoped
public class VehiculosBean implements Serializable, VehiculosViewModel {

    private Vehiculo vehiculo;
    private List<Vehiculo> items;
    private VehiculosInteractor controlador;
    private Vehiculo vehiculoSeleccionado;
    private List<Conductor> listaConductores;

    public VehiculosBean() {
        this.vehiculo = new Vehiculo();
        this.vehiculoSeleccionado = new Vehiculo();
        this.items = new ArrayList<>();
        this.listaConductores = new ArrayList<>();
        this.controlador = new VehiculosInteractorImpl(this);
        this.controlador.obtenerVehiculos();
        this.cargarConductores();
    }

    public void cargarConductores() {
        try {
            ResponseConductores response = DatabaseRepositoryImpl
                    .getInstance("https://oracleapex.com", 20L)
                    .consultarConductores();

            if (response != null && response.getItems() != null) {
                this.listaConductores = response.getItems();
            } else {
                this.listaConductores = new ArrayList<>();
                mostrarMensajeError("No se encontraron conductores.");
            }
        } catch (Exception e) {
            mostrarMensajeError("Error cargando conductores: " + e.getMessage());
            this.listaConductores = new ArrayList<>();
        }
    }

    public void registrarVehiculo(){
        if (!validarFormulario()) return;
        controlador.crearVehiculo(vehiculo);
        vehiculo = new Vehiculo();
    }

    public List<Vehiculo> obtenerVehiculos() {
        return items;
    }

    public List<Conductor> getListaConductores() {
        return listaConductores;
    }

    @Override
    public void mostrarMensajeError(String mensaje) {
        showError("Error",mensaje);
    }

    @Override
    public void mostrarMensajeExito(String mensaje) {
        showInfo("Éxito", mensaje);
    }

    @Override
    public void mostrarVehiculos(List<Vehiculo> items) {
        this.items = items;
    }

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

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Vehiculo getVehiculoSeleccionado() {
        return vehiculoSeleccionado;
    }

    public void setVehiculoSeleccionado(Vehiculo vehiculoSeleccionado) {
        this.vehiculoSeleccionado = vehiculoSeleccionado;
    }

    public void guardarCambios() {
        if (!validarFormularioEdicion()) return;

        if (this.vehiculoSeleccionado.getId() == null) {
            mostrarMensajeError("Debes seleccionar un vehículo");
        } else {
            this.controlador.actualizarVehiculo(this.vehiculoSeleccionado);
            mostrarMensajeExito("Vehículo actualizado correctamente");
        }

        PrimeFaces.current().executeScript("PF('manageDialog').hide()");
        PrimeFaces.current().ajax().update(":formVehiculos:growl", ":formVehiculos:vehiculosTable");
    }

    public void eliminarVehiculo() {
        if (this.vehiculoSeleccionado.getId() == null) {
            mostrarMensajeError("Debes seleccionar un vehículo");
        } else {
            this.controlador.eliminarVehiculo(this.vehiculoSeleccionado);
        }
        PrimeFaces.current().executeScript("PF('manageDialog').hide()");
        PrimeFaces.current().ajax().update("formVehiculos:growl", "formVehiculos:vehiculosTable");
    }

    private boolean validarFormulario() {
        String placa = vehiculo.getPlaca().trim().toUpperCase();
        if (placa.isEmpty()) {
            showError("Placa requerida", "Debes ingresar la placa del vehículo");
            return false;
        }
        if (!placa.matches("^[A-Z]{3}\\d{4}$")) {
            showError("Formato de placa inválido",
                    "La placa debe tener exactamente 3 letras seguidas de 4 números. Ejemplo válido: HBC5678");
            return false;
        }

        placa = placa.replaceAll("[^A-Z0-9]", ""); // solo letras y números
        vehiculo.setPlaca(placa);
        // 2. Tipo de vehículo
        if (vehiculo.getTipo() == null || vehiculo.getTipo().isEmpty()) {
            showError("Tipo requerido", "Debes seleccionar un tipo de vehículo");
            return false;
        }

        String marca = vehiculo.getMarca().trim();
        String modelo = vehiculo.getModelo().trim();
        if (marca.length() < 2 || marca.length() > 30) {
            showError("Marca inválida", "La marca debe tener entre 2 y 30 caracteres");
            return false;
        }
        if (modelo.length() < 2 || modelo.length() > 50) {
            showError("Modelo inválido", "El modelo debe tener entre 2 y 50 caracteres");
            return false;
        }
        if (!marca.matches("^[A-Za-z0-9\\s.&-]+$") || !modelo.matches("^[A-Za-z0-9\\s.&-]+$")) {
            showError("Formato inválido", "Marca y modelo solo letras, números, espacios y caracteres básicos");
            return false;
        }

        String color = vehiculo.getColor().trim();
        if (color.isEmpty()) {
            showError("Color requerido", "Debes ingresar el color del vehículo");
            return false;
        }
        if (!color.matches("^[A-Za-z\\sáéíóúÁÉÍÓÚñÑ]+$")) {
            showError("Color inválido", "El color solo debe contener letras y espacios");
            return false;
        }

        int capMax = vehiculo.getCapacidad_max();
        if (capMax <= 0 || capMax > 5000) {
            showError("Capacidad máxima inválida", "Debe ser un valor entre 1 y 5000 litros");
            return false;
        }

        switch (vehiculo.getTipo()) {
            case "Motocicleta":
                if (capMax > 30) {
                    showError("Capacidad excesiva", "Una motocicleta no puede tener más de 30 litros");
                    return false;
                }
                break;
            case "Automóvil":
            case "Camioneta":
                if (capMax > 100) {
                    showError("Capacidad excesiva", vehiculo.getTipo() + " no puede exceder 100 litros");
                    return false;
                }
                break;
            case "Camión with":
                if (capMax < 200) {
                    showError("Capacidad insuficiente", "Un camión debe tener al menos 200 litros");
                    return false;
                }
                break;
        }

        int capActual = vehiculo.getCapacidad_actual();
        if (capActual < 0 || capActual > capMax) {
            showError("Combustible actual inválido", "Debe estar entre 0 y " + capMax + " litros");
            return false;
        }

        if (vehiculo.getEstado() == null || vehiculo.getEstado().isEmpty()) {
            showError("Estado requerido", "Debes seleccionar un estado");
            return false;
        }

        if (vehiculo.getConductorid() > 0) {
            boolean existe = listaConductores.stream()
                    .anyMatch(c -> c.getId() != null
                            && c.getId() == vehiculo.getConductorid());
            if (!existe) {
                showError("Conductor inválido", "El conductor seleccionado no existe");
                return false;
            }
        }
        return true;
    }

    private boolean validarFormularioEdicion() {
        String placaLimpia = vehiculoSeleccionado.getPlaca().trim().toUpperCase().replaceAll("[^A-Z0-9]", "");
        boolean placaDuplicada = items.stream()
                .anyMatch(v -> !v.getId().equals(vehiculoSeleccionado.getId()) &&
                        v.getPlaca().replaceAll("[^A-Z0-9]", "").toUpperCase().equals(placaLimpia));
        if (placaDuplicada) {
            showError("Placa duplicada", "Ya existe otro vehículo con esta placa");
            return false;
        }
        Vehiculo respaldo = this.vehiculo;
        this.vehiculo = new Vehiculo();
        this.vehiculo.setPlaca(vehiculoSeleccionado.getPlaca());
        this.vehiculo.setMarca(vehiculoSeleccionado.getMarca());
        this.vehiculo.setModelo(vehiculoSeleccionado.getModelo());
        this.vehiculo.setColor(vehiculoSeleccionado.getColor());
        this.vehiculo.setTipo(vehiculoSeleccionado.getTipo());
        this.vehiculo.setCapacidad_max(vehiculoSeleccionado.getCapacidad_max());
        this.vehiculo.setCapacidad_actual(vehiculoSeleccionado.getCapacidad_actual());
        this.vehiculo.setEstado(vehiculoSeleccionado.getEstado());
        this.vehiculo.setConductorid(vehiculoSeleccionado.getConductorid());
        boolean resultado = validarFormulario();
        this.vehiculo = respaldo;
        return resultado;
    }

}
