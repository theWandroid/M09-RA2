
import java.util.Random;

public class Assistent extends Thread {

    private final Esdeveniment esdeveniment;
    private final Random random = new Random();

    public Assistent(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.esdeveniment = esdeveniment;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                if (random.nextBoolean()) {
                //if (random.nextInt(100) < 70) {
                //if (random.nextInt(100) < 30) {
                    esdeveniment.ferReserva(this);
                } else {
                    esdeveniment.cancelaReserva(this);
                }

                Thread.sleep(random.nextInt(1001));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
