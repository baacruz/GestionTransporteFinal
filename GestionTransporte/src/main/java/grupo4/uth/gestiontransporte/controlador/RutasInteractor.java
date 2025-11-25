package grupo4.uth.gestiontransporte.controlador;

import grupo4.uth.gestiontransporte.data.Ruta;

public interface RutasInteractor {
    void obtenerRutas();
    void crearRuta(Ruta nueva);
    void actualizarRuta(Ruta rutaSeleccionada);
    void eliminarRuta(Ruta rutaSeleccionada);
}
