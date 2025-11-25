package grupo4.uth.gestiontransporte.data;

import java.util.ArrayList;
import java.util.List;

public class Entregas {
        private List<Entrega> entregas;
        private static Entregas instance;

        private Entregas() {
            this.entregas = new ArrayList<>();
        }

        public static Entregas getInstance() {
            if (instance == null) {
                synchronized (Entrega.class) {
                    if (instance == null) {
                        instance = new Entregas();
                    }
                }
            }
            return instance;
        }

        public List<Entrega> getEntregas() {
            return entregas;
        }
}
