
public class Organitzador {

    public static void main(String[] args) {
        Esdeveniment esdeveniment = new Esdeveniment(5);
        Assistent[] assistents = new Assistent[10];

        for (int i = 0; i < assistents.length; i++) {
            assistents[i]
                    = new Assistent("Assistent-" + i, esdeveniment);

            assistents[i].start();
        }

        try {
            while (true) {
                Thread.sleep(500);

                boolean totsEsperant = true;

                for (Assistent assistent : assistents) {
                    if (assistent.getState() != Thread.State.WAITING) {
                        totsEsperant = false;
                        break;
                    }
                }

                if (totsEsperant) {
                    System.out.println(
                            "Tots els assistents esperen per reservar i no queden places."
                            + " Finalitzem el programa."
                    );

                    for (Assistent assistent : assistents) {
                        assistent.interrupt();
                    }

                    for (Assistent assistent : assistents) {
                        assistent.join();
                    }

                    break;
                }
            }
        } catch (InterruptedException e) {
            for (Assistent assistent : assistents) {
                assistent.interrupt();
            }

            Thread.currentThread().interrupt();
        }
    }
}
