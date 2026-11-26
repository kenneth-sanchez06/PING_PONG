
/**
 *
 * @author kenne
 */
import edu.epromero.util.LienzoStd;

public class RaquetaIA extends RaquetaSinI 
{
   

   public RaquetaIA() 
   {
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\FesPonga\\src\\raqueta.png");
        inicia();   
        setVidas(3);
   }
   

   public void inicia() 
   {
       super.inicia();
        setColumna(LienzoStd.pideLimiteXMax()-1);
        setRenglon(LienzoStd.pideLimiteYMax()/2);   
        //imgSprite.ponColorTransparente(LienzoStd.BLANCO);    
   }
   

   void Mueve(Entrada e) 
   {
        setRenglon(e.getBola().getRenglon());    
   }
}

