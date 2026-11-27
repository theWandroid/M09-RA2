public class Treballador extends Thread {

    private float sou_anual_brut;
    private int edat_inici_treball;
    private int edat_fi_treball;
    private int edat_actual;
    private float cobrat = 0.0f;


    public Treballador(String name) {
        super(name);
        edat_inici_treball = 0;
    }
    
}
