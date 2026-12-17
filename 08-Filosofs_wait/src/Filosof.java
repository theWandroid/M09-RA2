
import java.util.Random;

public class Filosof extends Thread {

    private final int numero;
    private final Forquilla forquillaEsquerra;
    private final Forquilla forquillaDreta;
    private final Random random = new Random();

    public Filosof(int numero, Forquilla forquillaEsquerra, Forquilla forquillaDreta) {
        super("fil" + numero);
        this.numero = numero;
        this.forquillaDreta = forquillaDreta;
        this.forquillaEsquerra = forquillaEsquerra;
    }

    private void pensar() throws InterruptedException {
        System.out.println(getName() + " està pensant");
        Thread.sleep(1000 + random.nextInt(1001));
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                pensar();
                menjar();
            }

        } catch (InterruptedException e) {
            interrupt();
        }
    }

    private void menjar() throws InterruptedException{
        Forquilla primera = forquillaEsquerra;
        Forquilla segona = forquillaDreta;
        //Tothom agafa primer la forquilla amb el número més baix.
        if(primera.getNumero()> segona.getNumero()){
            primera = forquillaDreta;
            segona = forquillaEsquerra;
        }

        primera.agafar(numero);
        try{
            segona.agafar(numero);
            try {
                System.out.println(getName()+ " menja");
                Thread.sleep(1000 + random.nextInt(1001));
                System.out.println(getName() + " ha acabat de menjar");
            } finally {
                segona.deixar(numero);
            }
        }finally{
            primera.deixar(numero);
        }
    }
}
