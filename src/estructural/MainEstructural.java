package estructural;

public class MainEstructural {

    public static void main(String[] args) {

        EnchufeAmericano americano = new EnchufeAmericano();

        EnchufeEuropeo adaptador = new Adaptador(americano);

        adaptador.conectar();
    }
}