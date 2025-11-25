package grupo4.uth.gestiontransporte.data;

import java.util.ArrayList;
import java.util.List;

public class Rutas {

    private List<Ruta> rutas;
    private static Rutas instance;

    private Rutas() {
        this.rutas = new ArrayList<>();
    }

    public static Rutas getInstance() {
        if (instance == null) {
            synchronized (Rutas.class) {
                if (instance == null) {
                    instance = new Rutas();
                }
            }
        }
        return instance;
    }

    public List<Ruta> getRutas() {
        return rutas;
    }

}
