
public class Asociacio {

    private final Compte compte;
    private final int numSocis = 1000;
    private final Soci[] socis = new Soci[numSocis];

    public Asociacio() {
        compte = Compte.getInstance();
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci("Soci-" + i);
        }
    }

    public void iniciaCompteTempsSocis() {
        for (Soci soci : socis) {
            soci.start();
        }
    }

    public void esperaPeriodeSocis() throws InterruptedException {
        for (Soci soci : socis) {
            soci.join();
        }
    }

    public void mostraBalancComptes() {
        System.out.printf("Saldo: %.2f%n", compte.getSaldo());
    }

    public static void main(String[] args) {
        Asociacio associacio = new Asociacio();

        associacio.iniciaCompteTempsSocis();

        try {
            associacio.esperaPeriodeSocis();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        associacio.mostraBalancComptes();
    }

}
