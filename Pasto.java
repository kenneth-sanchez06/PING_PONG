import edu.epromero.util.LienzoStd;
/**
 *
 * @author kenne
 */
public class Pasto extends ElementoGrafico {
    Pasto()
    {      
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\FesPonga\\src\\pasto.png");
    }
    /**
     *
     */
    @Override
    public void inicia()
    {
        super.inicia();
        imgSprite.ponColorTransparente(LienzoStd.BLANCO);
    }
    
    @Override
    void Mueve(Entrada e)
    {
        
    }
    
}

