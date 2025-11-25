package grupo4.uth.gestiontransporte.data;

import java.io.Serializable;
import java.time.LocalDate;

public class Conductor implements Serializable {

    private Long id;
    private String dni;
    private String nombrecompleto;
    private String sexo;
    private String direccion;
    private String telefono;
    private String correo;
    private String licencia;
    private LocalDate fechavencimiento;
    private String observaciones;

    public Conductor() {
        this.id = null;
        this.dni = "";
        this.nombrecompleto = "";
        this.sexo = "";
        this.direccion = "";
        this.telefono = "";
        this.correo = "";
        this.licencia = "";
        this.fechavencimiento = null;
        this.observaciones = "";
    }

    public String getNombrecompleto() {
        return nombrecompleto;
    }

    public void setNombrecompleto(String nombrecompleto) {
        this.nombrecompleto = nombrecompleto;
    }

    public LocalDate getFechavencimiento() {
        return fechavencimiento;
    }

    public void setFechavencimiento(LocalDate fechavencimiento) {
        this.fechavencimiento = fechavencimiento;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombreCompleto() { return nombrecompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombrecompleto = nombreCompleto; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getLicencia() { return licencia; }
    public void setLicencia(String licencia) { this.licencia = licencia; }

    public LocalDate getFechaVencimiento() { return fechavencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechavencimiento = fechaVencimiento; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
   /*
    @Override
    public String toString() {
        return nombrecompleto + " (DNI: " + dni + ")";
    }

    */
}