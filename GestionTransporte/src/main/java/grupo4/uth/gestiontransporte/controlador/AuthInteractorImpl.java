package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.UsuariosResponse;
import grupo4.uth.gestiontransporte.modelo.Usuario;
import grupo4.uth.gestiontransporte.vista.AuthViewModel;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.io.IOException;
import java.util.List;

public class AuthInteractorImpl implements AuthInteractor {

    private final AuthViewModel viewModel;
    private final AuthRepository authRepository;
    private static final String BASE_URL = "https://oracleapex.com/";

    public AuthInteractorImpl(AuthViewModel viewModel) {
        this.viewModel = viewModel;

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        this.authRepository = retrofit.create(AuthRepository.class);
    }

    @Override
    public void autenticarUsuario(String nombreUsuario, String contrasenaIngresada) {

        Call<UsuariosResponse> call = authRepository.getUsuarios();
        try {
            Response<UsuariosResponse> response = call.execute();

            if (!response.isSuccessful() || response.body() == null) {
                viewModel.onLoginError("Error de comunicación con el servidor (" + response.code() + ").");
                return;
            }

            List<Usuario> usuarios = response.body().getItems();
            if (usuarios == null || usuarios.isEmpty()) {
                viewModel.onLoginError("No hay usuarios registrados en el sistema.");
                return;
            }

            Usuario usuarioEncontrado = null;
            for (Usuario u : usuarios) {
                // Aquí decides cómo validar: por "nombre" (JM, LN) y contraseña
                if (u.getNombre() != null
                        && u.getNombre().equalsIgnoreCase(nombreUsuario)
                        && u.getContrasena() != null
                        && u.getContrasena().equals(contrasenaIngresada)
                        && "A".equalsIgnoreCase(u.getActivo())) {

                    usuarioEncontrado = u;
                    break;
                }
            }
            if (usuarioEncontrado != null) {
                viewModel.onLoginExitoso(usuarioEncontrado);
            } else {
                viewModel.onLoginError("Usuario o contraseña incorrectos, o usuario inactivo.");
            }

        } catch (IOException e) {
            e.printStackTrace();
            viewModel.onLoginError("Error de red: No se pudo conectar al servidor.");
        } catch (Exception e) {
            e.printStackTrace();
            viewModel.onLoginError("Error de procesamiento interno de datos.");
        }
    }
}
