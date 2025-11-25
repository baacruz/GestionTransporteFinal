package grupo4.uth.gestiontransporte.data;
import java.io.Serializable;
import java.time.LocalDate;

public class Ruta implements Serializable {
    private Long id;
    private double origenLat;
    private double origenLng;
    private double destinoLat;
    private double destinoLng;
    private String nombre;
    private String color;
    private LocalDate fecha;


    public Ruta() {
        this.id = null;
        this.origenLat = 0.0;
        this.origenLng = 0.0;
        this.destinoLat = 0.0;
        this.destinoLng = 0.0;
        this.nombre = "";
        this.color = "";
        this.fecha = null;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getOrigenLat() {
        return origenLat;
    }

    public void setOrigenLat(double origenLat) {
        this.origenLat = origenLat;
    }

    public double getOrigenLng() {
        return origenLng;
    }

    public void setOrigenLng(double origenLng) {
        this.origenLng = origenLng;
    }

    public double getDestinoLat() {
        return destinoLat;
    }

    public void setDestinoLat(double destinoLat) {
        this.destinoLat = destinoLat;
    }

    public double getDestinoLng() {
        return destinoLng;
    }

    public void setDestinoLng(double destinoLng) {
        this.destinoLng = destinoLng;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}


