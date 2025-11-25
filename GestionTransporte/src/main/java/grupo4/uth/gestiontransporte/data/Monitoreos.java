package grupo4.uth.gestiontransporte.data;

import java.util.ArrayList;
import java.util.List;

public class Monitoreos {

    private List<Monitoreo> monitoreos;
    private static Monitoreos instance;

    private Monitoreos() {
        this.monitoreos = new ArrayList<>();
    }

    public static Monitoreos getInstance() {
        if (instance == null) {
            synchronized (Monitoreos.class) {
                if (instance == null) {
                    instance = new Monitoreos();
                }
            }
        }
        return instance;
    }

    public List<Monitoreo> getMonitoreos() {
        return monitoreos;
    }
}
