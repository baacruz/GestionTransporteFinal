package grupo4.uth.gestiontransporte.beans;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;
import grupo4.uth.gestiontransporte.controlador.AuthInteractor;
import grupo4.uth.gestiontransporte.controlador.AuthInteractorImpl;
import grupo4.uth.gestiontransporte.modelo.Usuario;
import grupo4.uth.gestiontransporte.vista.AuthViewModel;

import java.io.Serializable;
//AGG

@Named("loginBean")
@SessionScoped
public class LoginBean implements Serializable, AuthViewModel {

    private String nombreUsuario;
    private String contrasena;
    private Usuario usuarioActual;
    private final AuthInteractor controlador;

    public LoginBean() {
        this.controlador = new AuthInteractorImpl(this);
    }

    public String verificarLogin() {
        FacesContext context = FacesContext.getCurrentInstance();
        PrimeFaces pf = PrimeFaces.current();

        if (this.nombreUsuario == null || this.nombreUsuario.isEmpty()
                || this.contrasena == null || this.contrasena.isEmpty()) {

            if (context != null) {
                context.addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "Error de Validación",
                                "Debes ingresar usuario y contraseña"));
            }

            if (pf != null) {
                pf.ajax().update("loginForm:msg");
                pf.ajax().addCallbackParam("loggedIn", false);
            }
            return null;
        }
        this.controlador.autenticarUsuario(this.nombreUsuario, this.contrasena);
        return null;
    }

    @Override
    public void onLoginExitoso(Usuario usuario) {
        this.usuarioActual = usuario;

        addMessage(FacesMessage.SEVERITY_INFO,
                "¡Acceso exitoso!",
                "Bienvenido/a, " + usuario.getNombre() + ".");

        FacesContext ctx = FacesContext.getCurrentInstance();
        PrimeFaces pf = PrimeFaces.current();

        if (ctx != null && pf != null) {
            pf.ajax().update("loginForm:msg");
            pf.ajax().addCallbackParam("loggedIn", true);
        }
    }

    @Override
    public void onLoginError(String mensaje) {
        addMessage(FacesMessage.SEVERITY_ERROR,
                "Error de Acceso",
                mensaje);

        FacesContext ctx = FacesContext.getCurrentInstance();
        PrimeFaces pf = PrimeFaces.current();

        if (ctx != null && pf != null) {
            pf.ajax().update("loginForm:msg");
            pf.ajax().addCallbackParam("loggedIn", false);
        }
    }

    @Override
    public void onRegistroAccesoCompleto(boolean exito) {
        if (exito) {
            addMessage(FacesMessage.SEVERITY_INFO,
                    "Registro de Acceso",
                    "Marca de acceso guardada.");
        } else {
            addMessage(FacesMessage.SEVERITY_ERROR,
                    "Registro de Acceso",
                    "Fallo al guardar la marca de acceso.");
        }

    }

    private void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext context = FacesContext.getCurrentInstance();
        if (context != null) {
            context.addMessage(null, new FacesMessage(severity, summary, detail));
        }
    }


    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        this.usuarioActual = null;
        this.nombreUsuario = null;
        this.contrasena = null;
        return "/index.xhtml?faces-redirect=true";
    }

    //AGG

    public String cerrarSesion() {
            FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
            return "/index.xhtml?faces-redirect=true";
    }


    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }


}
