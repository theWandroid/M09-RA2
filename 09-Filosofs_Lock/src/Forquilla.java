
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Forquilla {

    private static final int LLIURE = -1;

    private final int numero;
    private int propietari;

    private final Lock pany = new ReentrantLock();

    private final Condition disponible = pany.newCondition();

    public Forquilla(int numero) {
        this.numero = numero;
        this.propietari = LLIURE;

    }

    public int getNumero() {
        return numero;
    }

    public void agafar(int numeroFilosof) throws InterruptedException {
        pany.lockInterruptibly();
        try {
            while (propietari != LLIURE) {
                disponible.await();
            }
            propietari = numeroFilosof;
        } finally {
            pany.unlock();
        }
    }

}
