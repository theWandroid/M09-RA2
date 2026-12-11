public class Taula {

    private final Filosof[] comensals;
    private final Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        if (numFilosofs < 2) {
            throw new IllegalArgumentException(
                "Calen almenys dos filòsofs"
            );
        }

        comensals = new Filosof[numFilosofs];
        forquilles = new Forquilla[numFilosofs];

        // Crear tots els filòsofs i les forquilles.
        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
            comensals[i] = new Filosof("fil" + i);
        }

        // Assignar les forquilles compartides.
        for (int i = 0; i < numFilosofs; i++) {
            comensals[i].setForquillaEsquerra(forquilles[i]);
            comensals[i].setForquillaDreta(
                forquilles[(i + 1) % numFilosofs]
            );
        }
    }

    public void showTaula() {
        for (int i = 0; i < comensals.length; i++) {
            System.out.printf(
                "Comensal:%s esq:%d dret:%d%n",
                comensals[i].getName(),
                forquilles[i].getNumero(),
                forquilles[(i + 1) % forquilles.length].getNumero()
            );
        }
    }

    public void cridarATaula() {
        for (Filosof filosof : comensals) {
            filosof.start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);

        taula.showTaula();
        taula.cridarATaula();
    }
}