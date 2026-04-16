package comportamiento;

import java.util.ArrayList;
import java.util.List;

public class Canal {

    private List<Observador> suscriptores = new ArrayList<>();

    public void suscribir(Observador o) {
        suscriptores.add(o);
    }

    public void notificar(String mensaje) {
        for (Observador o : suscriptores) {
            o.actualizar(mensaje);
        }
    }
}