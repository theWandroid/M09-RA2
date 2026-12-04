
public class Compte {
    // S'executa una vegada quan s'inicialitza la classe.

    private static final Compte instancia = new Compte();

    private float saldo;

    private Compte() {
        saldo = 0.0f;
    }

    public static Compte getInstance() {
        // Retorna la referència guardada, sense crear cap objecte.
        return instancia;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

}
