

/**
 *
 * @author kenne
 */
import edu.epromero.util.*;
import static java.lang.Thread.sleep;
import java.util.logging.Level;
import java.util.logging.Logger;
import static java.lang.Thread.sleep;
import static java.lang.Thread.sleep;
import static java.lang.Thread.sleep;

public class FesPonga {

    static Juego torneo;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int i;
        String s;
        torneo = new Juego();

        try {
            while (torneo.getYo().getVidas() > 0) {

                
                torneo.Mueve();
                torneo.Pinta();
                
                LienzoStd.mostrar(0);
                sleep(50);
                LienzoStd.mostrar(0);
                torneo.Borra();
            }
        } catch (InterruptedException ex) {
            StdOut.print("No se durmio");
            Logger.getLogger(FesPonga.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
