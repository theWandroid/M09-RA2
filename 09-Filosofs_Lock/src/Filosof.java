import java.util.Random;

public class Filosof extends Thread {

    private final Forquilla forquillaEsquerra;
    private final Forquilla forquillaDreta;
    private final Random random = new Random();

    private long iniciGana;
    private long fiGana;
    private long gana;

    public Filosof(
            String nom,
            Forquilla forquillaEsquerra,
            Forquilla forquillaDreta) {

        super(nom);
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDreta = forquillaDreta;
    }

    private void resetGana() {
        iniciGana = System.nanoTime();
        gana = 0;
    }

    private long calcularGana() {
        fiGana = System.nanoTime();
        gana = (fiGana - iniciGana) / 1_000_000_000L;
        return gana;
    }

    private void pensar() throws InterruptedException {
        resetGana();

        System.out.println(getName() + " pensant");
        Thread.sleep(1000 + random.nextInt(1001));
    }

    private void agafarForquillaEsquerra()
            throws InterruptedException {

        forquillaEsquerra.agafar();
    }

    private void agafarForquillaDreta()
            throws InterruptedException {

        forquillaDreta.agafar();
    }

    private void agafarForquilles() throws InterruptedException {
        agafarForquillaEsquerra();

        try {
            agafarForquillaDreta();
        } catch (InterruptedException e) {
            // Si no arriba a tenir la dreta, allibera l'esquerra.
            forquillaEsquerra.deixar();
            throw e;
        }

        System.out.printf(
            "%s té forquilles esq(%d) dreta(%d)%n",
            getName(),
            forquillaEsquerra.getNum(),
            forquillaDreta.getNum()
        );
    }

    private void deixarForquilles() {
        // Ordre demanat: primer dreta, després esquerra.
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();

        System.out.println(getName() + " deixa les forquilles");
    }

    private void menjar() throws InterruptedException {
        agafarForquilles();

        try {
            System.out.println(
                getName() + " menja amb gana " + calcularGana()
            );

            Thread.sleep(1000 + random.nextInt(1001));

            System.out.println(getName() + " ha acabat de menjar");
            resetGana();
        } finally {
            deixarForquilles();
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