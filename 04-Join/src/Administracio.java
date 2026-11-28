
public class Administracio {

    private final int num_poblacio_activa = 50;

    private final Treballador[] poblacio_activa = new Treballador[num_poblacio_activa];

    public Administracio() {
        for (int i = 0; i < num_poblacio_activa; i++) {
            poblacio_activa[i] = new Treballador("Ciutadà-" + i, 25000f, 20, 65);
        }
    }

    public static void main(String[] args) {
        Administracio administracio = new Administracio();

        // 1. Iniciem tots els fils.
        for (Treballador treballador : administracio.poblacio_activa) {
            treballador.start();
        }

        // 2. Esperem que tots acabin.
        try {
            for (Treballador treballador : administracio.poblacio_activa) {
                treballador.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        // 3. Mostrem els resultats.
        for (Treballador treballador : administracio.poblacio_activa) {
            System.out.printf(
                    "%s -> edat: %d / total: %.2f%n",
                    treballador.getName(),
                    treballador.getEdat(),
                    treballador.getCobrat()
            );
        }
    }
}
