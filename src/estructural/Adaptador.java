package estructural;

public class Adaptador implements EnchufeEuropeo {

    private EnchufeAmericano enchufe;

    public Adaptador(EnchufeAmericano enchufe) {
        this.enchufe = enchufe;
    }

    @Override
    public void conectar() {
        enchufe.conectarAmericano();
    }
}
