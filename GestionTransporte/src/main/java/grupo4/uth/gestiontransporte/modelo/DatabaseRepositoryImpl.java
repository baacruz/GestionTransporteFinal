package grupo4.uth.gestiontransporte.modelo;

import grupo4.uth.gestiontransporte.data.*;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;

public class DatabaseRepositoryImpl {
    private static DatabaseRepositoryImpl instance;
    private grupo4.uth.gestiontransporte.modelo.DatabaseClient client;

    private DatabaseRepositoryImpl(String url, Long timeout) {
        client = new DatabaseClient(url, timeout);
    }

    public static DatabaseRepositoryImpl getInstance(String url, Long timeout) {
        if (instance == null) {
            synchronized (DatabaseRepositoryImpl.class) {
                if (instance == null) {
                    instance = new DatabaseRepositoryImpl(url, timeout);
                }
            }
        }
        return instance;
    }

    public ResponseVehiculos consultarVehiculos() throws IOException {
        Call<ResponseVehiculos> call = client.getInstance().consultarVehiculos();
        Response<ResponseVehiculos> response = call.execute();
        return response.isSuccessful() ? response.body() : null;
    }

    public boolean crearVehiculo(Vehiculo nuevo) throws IOException {
        Call<ResponseBody> call = client.getInstance().crearVehiculo(nuevo);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean actualizarVehiculo(Vehiculo modificar) throws IOException {
        Call<ResponseBody>call = client.getInstance().actulizarVehiculo(modificar);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean eliminarVehiculo(Vehiculo eliminar) throws IOException {
        Call<ResponseBody> call = client.getInstance().eliminarVehiculo(eliminar.getId());
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }


    public ResponseConductores consultarConductores() throws IOException {
        Call<ResponseConductores> call = client.getInstance().consultarConductores();
        Response<ResponseConductores> response = call.execute();
        return response.isSuccessful() ? response.body() : null;
    }

    public boolean crearConductor(Conductor nuevo) throws IOException {
        Call<ResponseBody> call = client.getInstance().crearConductor(nuevo);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean actualizarConductor(Conductor modificar) throws IOException {
        Call<ResponseBody>call = client.getInstance().actulizarConductor(modificar);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean eliminarConductor(Conductor eliminar) throws IOException {
        Call<ResponseBody> call = client.getInstance().eliminarConductor(eliminar.getId());
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    //Monitoreo

    public ResponseMonitoreos consultarMonitoreos() throws IOException {
        Call<ResponseMonitoreos> call = client.getInstance().consultarMonitoreos();
        Response<ResponseMonitoreos> response = call.execute();
        return response.isSuccessful() ? response.body() : null;
    }

    public boolean crearMonitoreo(Monitoreo nuevo) throws IOException {
        Call<ResponseBody> call = client.getInstance().crearMonitoreo(nuevo);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean actualizarMonitoreo(Monitoreo modificar) throws IOException {
        Call<ResponseBody>call = client.getInstance().actulizarMonitoreo(modificar);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean eliminarMonitoreo(Monitoreo eliminar) throws IOException {
        Call<ResponseBody> call = client.getInstance().eliminarMonitoreo(eliminar.getId());
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    //Ruta
    public ResponseRutas consultarRutas() throws IOException {
        Call<ResponseRutas> call = client.getInstance().consultarRutas();
        Response<ResponseRutas> response = call.execute();
        return response.isSuccessful() ? response.body() : null;
    }

    public boolean crearRuta(Ruta nueva) throws IOException {//Revisar
        Call<ResponseBody> call = client.getInstance().crearRuta(nueva);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean actualizarRuta(Ruta modificar) throws IOException {
        Call<ResponseBody> call = client.getInstance().actualizarRuta(modificar);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean eliminarRuta(Ruta eliminar) throws IOException {
        Call<ResponseBody> call = client.getInstance().eliminarRuta(eliminar.getId());
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }


}
