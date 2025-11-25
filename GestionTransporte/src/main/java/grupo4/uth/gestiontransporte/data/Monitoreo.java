package grupo4.uth.gestiontransporte.data;

import java.io.Serializable;
import java.time.LocalDate;

public class Monitoreo implements Serializable{
    private Long id;
    private int entregaid; //FK Entregas
    private String latitud;
    private String longitud;
    private String velocidad;
    private LocalDate fecha_hora;

    public Monitoreo() {
        this.id = null;
        this.entregaid = 0;
        this.latitud = "";
        this.longitud = "";
        this.velocidad = "";
        this.fecha_hora = null; // campos de Hora

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getEntregaid() {
        return entregaid;
    }

    public void setEntregaid(int entregaid) {
        this.entregaid = entregaid;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public String getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(String velocidad) {
        this.velocidad = velocidad;
    }

    public LocalDate getFecha_hora() {
        return fecha_hora;
    }

    public void setFecha_hora(LocalDate fecha_hora) {
        this.fecha_hora = fecha_hora;
    }
}
