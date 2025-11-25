package grupo4.uth.gestiontransporte.data;

import java.io.Serializable;
import java.time.LocalDate;

public class Entrega implements Serializable {
        private Long id;
        private int clienteid;         // FK -> ClienteID (NOT NULL)
        private int rutaid;            // FK -> RutaID (NOT NULL)
        private int vehiculoid;        // FK -> VehiculoID (NOT NULL)
        private LocalDate fechaProgramada;
        private LocalDate fechaInicio;
        private LocalDate fechaFinal;
        private String estado;          // default: Pendiente, En transito, Entregado

        public Entrega() {
            this.id = 0L;
            this.clienteid = 0;
            this.rutaid = 0;
            this.vehiculoid = 0;
            this.fechaProgramada = null;
            this.fechaInicio = null;
            this.fechaFinal = null;
            this.estado = "";
        }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getClienteid() {
        return clienteid;
    }

    public void setClienteid(int clienteid) {
        this.clienteid = clienteid;
    }

    public int getRutaid() {
        return rutaid;
    }

    public void setRutaid(int rutaid) {
        this.rutaid = rutaid;
    }

    public int getVehiculoid() {
        return vehiculoid;
    }

    public void setVehiculoid(int vehiculoid) {
        this.vehiculoid = vehiculoid;
    }

    public LocalDate getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(LocalDate fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(LocalDate fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
