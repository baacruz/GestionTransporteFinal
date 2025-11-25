package grupo4.uth.gestiontransporte.data;

import java.util.ArrayList;
import java.util.List;

public class Vehiculos {

    private List<Vehiculo> vehiculos;
    private static Vehiculos instance;

    private Vehiculos() {
        this.vehiculos = new ArrayList<>();
    }

    public static Vehiculos getInstance() {
        if (instance == null) {
            synchronized (Vehiculos.class) {
                if (instance == null) {
                    instance = new Vehiculos();
                }
            }
        }
        return instance;
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }
}
