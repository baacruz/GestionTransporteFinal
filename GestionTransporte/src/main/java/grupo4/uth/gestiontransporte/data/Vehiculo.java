package grupo4.uth.gestiontransporte.data; import java.io.Serializable;


public class Vehiculo implements Serializable {
    private Long id;
    private String placa;
    private String color;
    private int capacidad_max;
    private int capacidad_actual;
    private String marca;
    private String modelo;
    private String tipo;
    private String estado;
    private int conductorid; //int

    public Vehiculo() {
        this.id = 0L;
        this.placa = "";
        this.color = "";
        this.capacidad_max = 0;
        this.capacidad_actual = 0;
        this.marca = "";
        this.modelo = "";
        this.tipo = "";
        this.estado = "";
        this.conductorid = 0;
    }
    public Vehiculo(Long id) {
        this.id = id;
        this.placa = "";
        this.color = "";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getCapacidad_actual() {
        return capacidad_actual;
    }

    public void setCapacidad_actual(int capacidad_actual) {
        this.capacidad_actual = capacidad_actual;
    }

    public int getCapacidad_max() {
        return capacidad_max;
    }

    public void setCapacidad_max(int capacidad_max) {
        this.capacidad_max = capacidad_max;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getConductorid() {
        return conductorid;
    }

    public void setConductorid(int conductorid) {
        this.conductorid = conductorid;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}





