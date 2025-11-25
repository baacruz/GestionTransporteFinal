package grupo4.uth.gestiontransporte.modelo;

import com.google.gson.annotations.SerializedName;

public class Usuario {

    @SerializedName("usuarioid")
    private int usuarioId;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("contraseña")
    private String contrasena;

    @SerializedName("activo")
    private String activo;

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }
}
