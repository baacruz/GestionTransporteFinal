package grupo4.uth.gestiontransporte.modelo;

import grupo4.uth.gestiontransporte.data.*;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.*;

public interface DatabaseRepository {
    //Opreaciones de Vehiculos
    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @GET("/ords/web2/app.gestion/Vehiculos")
    Call<ResponseVehiculos> consultarVehiculos();

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @POST("/ords/web2/app.gestion/Vehiculos")
    Call<ResponseBody> crearVehiculo(@Body Vehiculo nuevo);

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @PUT("/ords/web2/app.gestion/Vehiculos")
    Call<ResponseBody> actulizarVehiculo(@Body Vehiculo modificar);

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @DELETE("/ords/web2/app.gestion/Vehiculos")
    Call<ResponseBody> eliminarVehiculo(@Query("id") Long id);


    //Opreaciones de Conductores

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @GET("/ords/web2/app.gestion/Conductores")
    Call<ResponseConductores> consultarConductores();


    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @POST("/ords/web2/app.gestion/Conductores")
    Call<ResponseBody> crearConductor(@Body Conductor nuevo);

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @PUT("/ords/web2/app.gestion/Conductores")
    Call<ResponseBody> actulizarConductor(@Body Conductor modificar);

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @DELETE("/ords/web2/app.gestion/Conductores")
    Call<ResponseBody> eliminarConductor(@Query("id") Long id);

    //Monitoreo
    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @GET("/ords/web2/app.gestion/Monitoreo")
    Call<ResponseMonitoreos> consultarMonitoreos();

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @POST("/ords/web2/app.gestion/Monitoreo")
    Call<ResponseBody> crearMonitoreo(@Body Monitoreo nuevo);

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @PUT("/ords/web2/app.gestion/Monitoreo")
    Call<ResponseBody> actulizarMonitoreo(@Body Monitoreo modificar);

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @DELETE("/ords/web2/app.gestion/Monitoreo")
    Call<ResponseBody> eliminarMonitoreo(@Query("id") Long id);

    //Ruta
    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @GET("/ords/web2/app.gestion/Rutas")
    Call<ResponseRutas> consultarRutas();

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @POST("/ords/web2/app.gestion/Rutas")
    Call<ResponseBody> crearRuta(@Body Ruta nueva);

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @PUT("/ords/web2/app.gestion/Rutas")
    Call<ResponseBody> actualizarRuta(@Body Ruta modificar);

    @Headers({
            "Accept: application/json",
            "User-Agent: Retrofit-Sample-App"
    })
    @DELETE("/ords/web2/app.gestion/Rutas")
    Call<ResponseBody> eliminarRuta(@Query("id") Long id);

    //Entrega
        @Headers({
                "Accept: application/json",
                "User-Agent: Retrofit-Sample-App"
        })
        @GET("/ords/web2/app.gestion/Entregas")
        Call<ResponseEntregas> consultarEntregas();

        @Headers({
                "Accept: application/json",
                "User-Agent: Retrofit-Sample-App"
        })
        @POST("/ords/web2/app.gestion/Entregas")
        Call<ResponseBody> programarEntrega(@Body Entrega nueva);

        @Headers({
                "Accept: application/json",
                "User-Agent: Retrofit-Sample-App"
        })
        @PUT("/ords/web2/app.gestion/Entregas")
        Call<ResponseBody> actualizarEntrega(@Body Entrega modificar);

        @Headers({
                "Accept: application/json",
                "User-Agent: Retrofit-Sample-App"
        })
        @DELETE("/ords/web2/app.gestion/Entregas")
        Call<ResponseBody> eliminarEntrega(@Query("id") Long id);
}