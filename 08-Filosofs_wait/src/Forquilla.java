public class Forquilla {

    public static final int LLIURE = -1;

    private final int numero;
    private int propietari;

    public Forquilla(int numero) {
        this.numero = numero;
        this.propietari = LLIURE;
    }

    public int getNumero() {
        return numero;
    }

    public int getPropietari() {
        return propietari;
    }

    public void setPropietari(int propietari) {
        this.propietari = propietari;
    }

    public synchronized void agafar(int numeroFilosof)throws InterruptedException{
        while(propietari != LLIURE){
            wait();
        }
        propietari = numeroFilosof;
    }

    public synchronized void deixar(int numeroFilosof){
        if(propietari != numeroFilosof){
            throw new IllegalStateException("El filòsof no és propietari d'aquesta forquilla");
        }
        propietari = LLIURE;
        notifyAll();
    }
}