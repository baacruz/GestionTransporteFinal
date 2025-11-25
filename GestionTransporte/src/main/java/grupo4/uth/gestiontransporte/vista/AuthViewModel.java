package grupo4.uth.gestiontransporte.vista;
import grupo4.uth.gestiontransporte.modelo.Usuario;

public interface AuthViewModel {
        void onLoginExitoso(Usuario usuario);
        void onLoginError(String mensaje);
        void onRegistroAccesoCompleto(boolean exito);

}