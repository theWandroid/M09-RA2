
import java.util.Random;

public class Treballador extends Thread {

    private float sou_anual_brut;
    private int edat_inici_treball;
    private int edat_fi_treball;
    private int edat_actual;
    private float cobrat = 0.0f;
    private final Random random = new Random();

    public float getCobrat() {
        return cobrat;
    }

    public int getEdat() {
        return edat_actual;
    }

    public Treballador(String name, float sAB, int eIT, int eFT) {
        super(name);
        sou_anual_brut = sAB;
        edat_inici_treball = eIT;
        edat_fi_treball = eFT;
        edat_actual = 0;
    }

    public void cobra() {
        float souACobrar = 0.0f;
        souACobrar = sou_anual_brut / 12.0f;
        cobrat += souACobrar;
    }

    public void pagaImpostos() {
        float impost = 0.0f;
        impost = (sou_anual_brut / 12) * 0.24f;
        cobrat -= impost;
    }

    @Override
    public void run() {
        while (edat_actual < edat_fi_treball) {
            if (edat_actual >= edat_inici_treball) {
                for (int mes = 1; mes <= 12; mes++) {
                    cobra();
                    pagaImpostos();
                }
            }

            edat_actual++;
        }
    }
}
