package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.UsuariosResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Headers;

public interface AuthRepository {

    @Headers({
            "Accept: application/json",
            "User-Agent: Quiniela-JSF-PrimeFaces"
    })
    @GET("ords/web2/app.gestion/Usuarios")
    Call<UsuariosResponse> getUsuarios();
}