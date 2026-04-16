package creacion;

public class MainCreacion {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstancia();
        Singleton s2 = Singleton.getInstancia();

        s1.mostrarMensaje();
        System.out.println(s1 == s2);
    }
}