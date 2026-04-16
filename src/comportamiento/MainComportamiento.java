package comportamiento;

public class MainComportamiento {

    public static void main(String[] args) {

        Canal canal = new Canal();

        Usuario u1 = new Usuario("Ana");
        Usuario u2 = new Usuario("Luis");

        canal.suscribir(u1);
        canal.suscribir(u2);

        canal.notificar("Nuevo video!");
    }
}