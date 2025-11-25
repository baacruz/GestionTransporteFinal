package grupo4.uth.gestiontransporte.data;

import java.util.ArrayList;
import java.util.List;

public class Conductores {

    private List<Conductor> conductores;
    private static Conductores instance;

    private Conductores() {
        this.conductores = new ArrayList<>();
    }

    public static Conductores getInstance() {
        if (instance == null) {
            synchronized (Conductores.class) {
                if (instance == null) {
                    instance = new Conductores();
                }
            }
        }
        return instance;
    }

    public List<Conductor> getConductores() {
        return conductores;
    }
}
