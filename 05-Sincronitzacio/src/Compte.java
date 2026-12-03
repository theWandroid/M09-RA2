
public class Compte {
    // S'executa una vegada quan s'inicialitza la classe.

    private static final Compte instancia = new Compte();

    private Compte() {
        

    }

    public static Compte getInstance() {
        // Retorna la referència guardada, sense crear cap objecte.
        return instancia;
    }

}
