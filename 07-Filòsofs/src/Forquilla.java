
public class Forquilla {

    private final int numero;
    private boolean enUs;

    public boolean isEnUs() {
        return enUs;
    }

    public void setEnUs(boolean enUs) {
        this.enUs = enUs;
    }

    public int getNumero() {
        return numero;
    }


    public Forquilla(int numero) {
        this.numero = numero;
        this.enUs = false;
    }

}
