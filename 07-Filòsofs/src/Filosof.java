import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana = 0;

    private final Random random = new Random();

    public Filosof(String nom) {
        super(nom);
    }

    public void setForquillaEsquerra(Forquilla forquilla) {
        this.forquillaEsquerra = forquilla;
    }

    public void setForquillaDreta(Forquilla forquilla) {
        this.forquillaDreta = forquilla;
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " està pensant");
        Thread.sleep(1000 + random.nextInt(1001));
    }

    public void menjar() throws InterruptedException {
        boolean haMenjat = false;

        while (!haMenjat) {
            // Primer intenta agafar l'esquerra.
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);

                System.out.println(
                    getName() + " agafa la forquilla esquerra "
                    + forquillaEsquerra.getNumero()
                );

                // Si té l'esquerra, intenta agafar la dreta.
                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);

                    System.out.println(
                        getName() + " agafa la forquilla dreta "
                        + forquillaDreta.getNumero()
                    );

                    try {
                        System.out.println(getName() + " menja");
                        Thread.sleep(1000 + random.nextInt(1001));

                        System.out.println(
                            getName() + " ha acabat de menjar"
                        );

                        gana = 0;
                        haMenjat = true;
                    } finally {
                        // Deixa les dues forquilles.
                        forquillaEsquerra.setEnUs(false);
                        forquillaDreta.setEnUs(false);
                    }
                } else {
                    // Si no pot agafar la dreta, deixa l'esquerra.
                    forquillaEsquerra.setEnUs(false);

                    System.out.println(
                        getName() + " deixa l'esquerra ("
                        + forquillaEsquerra.getNumero()
                        + ") i espera (dreta ocupada)"
                    );
                }
            }

            // Si no ha menjat, espera abans de tornar-ho a intentar.
            if (!haMenjat) {
                gana++;
                System.out.println(getName() + " gana=" + gana);
                Thread.sleep(500 + random.nextInt(501));
            }
        }
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                pensar();
                menjar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}