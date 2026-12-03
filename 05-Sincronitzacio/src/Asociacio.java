public class Asociacio {
    
    private final Compte compte;

    public Asociacio() {
        compte = Compte.getInstance();
    }

    public void afegirSoci(String name) {
        Soci soci = new Soci(name);
        soci.start();
    }
    
}
