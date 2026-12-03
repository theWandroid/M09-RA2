
public class Soci extends Thread {

    private final Compte compte;

    public Soci(String name) {
        super(name);
        compte = Compte.getInstance();

        
    } 
}
