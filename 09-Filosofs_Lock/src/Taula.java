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

        // Crear totes les forquilles.
        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }

        // Crear els filòsofs i assignar les forquilles.
        for (int i = 0; i < numFilosofs; i++) {
            comensals[i] = new Filosof(
                "Fil" + i,
                forquilles[i],
                forquilles[(i + 1) % numFilosofs]
            );
        }
    }

    public void showTaula() {
        for (int i = 0; i < comensals.length; i++) {
            System.out.printf(
                "Comensal:%s esq:%d dret:%d%n",
                comensals[i].getName(),
                forquilles[i].getNum(),
                forquilles[(i + 1) % forquilles.length].getNum()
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