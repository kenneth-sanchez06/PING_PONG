
/**
 *
 * @author kenne
 */
import edu.epromero.util.LienzoStd;
import edu.epromero.util.FabricaAudio;
public class RaquetaSinI extends ElementoGrafico{
     
    private int vidas;
    FabricaAudio miAudio;
    public RaquetaSinI() {
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\FesPonga\\src\\raqueta.png");
        inicia();

    }

    @Override
    public void inicia()
            
            
    {
        super.inicia();
        setColumna(LienzoStd.pideLimiteXMin()+1);
        setRenglon(LienzoStd.pideLimiteYMax()/2);
        setVidas(3);
       
        imgSprite.ponColorTransparente(LienzoStd.BLANCO);
    }
    
    @Override
    void Mueve(Entrada e)
    {
        if (e.getTecla() == 1)
            if (renglon +15 < LienzoStd.pideLimiteYMax())
            renglon = renglon+15;
        if (e.getTecla() == -1)
            if (renglon -15 > LienzoStd.pideLimiteYMin())
            renglon -= 15;
//        if (HayColision(e))
//            vidas--;
        
    }
    public boolean HayColision(Entrada e)
    {
        boolean hayColision=false;
        
//        System.out.print("hayColision "+e.getBola().getComponenteX()+","+e.getBola().getComponenteY()+","+
//                e.getBola().getColumna()+","+e.getBola().getRenglon()+","+
//                (getColumna()-imgSprite.ancho())+","+(getColumna()+imgSprite.ancho())+","+
//                (getRenglon()-imgSprite.alto())+","+(getRenglon()+imgSprite.alto())+","+
//                        ElementoGrafico.IZQUIERDA
//                );
        if (e.getBola().getComponenteX()==ElementoGrafico.IZQUIERDA)
            if (e.getBola().getColumna() <= getColumna()+imgSprite.ancho()/2 
                &&  e.getBola().getColumna() >= getColumna()-imgSprite.ancho()/2   )
                if (e.getBola().getRenglon() <= getRenglon()+imgSprite.alto()/2
                    && e.getBola().getRenglon() >= getRenglon()-imgSprite.alto()/2)
                   hayColision=true ;
//        System.out.println(","+hayColision);
        if (hayColision)
        {

            miAudio= new FabricaAudio();
            miAudio.reproducir("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\FesPonga\\src\\poc.wav");

        }
        
        return hayColision;
        
    }
    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }
}
