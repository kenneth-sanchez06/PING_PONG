

/**
 *
 * @author kenne
 */
import edu.epromero.util.LienzoStd;

public class Bola extends ElementoGrafico {
    
    private double componenteY;
    private double componenteX;

    public Bola() {
      
        setSprite(".//src//pelota.png");
        setComponenteX(DERECHA);
        setComponenteY(ARRIBA);
    }
    public void inicia()
    {
        super.inicia();
        imgSprite.ponColorTransparente(LienzoStd.BLANCO);
        
    }
    public Bola(double col, double ren) {
        setColumna(col);
        setRenglon(ren);
        setSprite("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\FesPonga\\src\\pelota.png");
        setComponenteX(DERECHA);
        setComponenteY(ARRIBA);
    } 

   
    public double getComponenteY() {
        return componenteY;
    }

    public void setComponenteY(double componenteY) {
        this.componenteY = componenteY;
    }

    public double getComponenteX() {
        return componenteX;
    }

    public void setComponenteX(double cx) {
        this.componenteX = cx;
    }
    
    void Mueve(Entrada e)
    {
        //Averiguar si se sale por la derecha
        if (columna > LienzoStd.pideLimiteXMax() )
            //cambiar el sentido
            setComponenteX(IZQUIERDA);
        //Averiguar si se sale por la izq
        if (columna < LienzoStd.pideLimiteXMin())
            setComponenteX(DERECHA);
        if (renglon > LienzoStd.pideLimiteYMax())
            setComponenteY(ABAJO);
        if (renglon < LienzoStd.pideLimiteYMin())
            setComponenteY(ARRIBA);
        
        //calculamos la posicion
        columna = columna + componenteX*25;
        renglon = renglon + componenteY*25;
        //System.out.println("x :"+columna+" y: "+renglon+" cx: "+componenteX+ " cy: "+componenteY);
    }
    void Rebota()
    {
        //La bola ha rebotado con la raqueta, debe moverse a la izquierda
        setComponenteX(DERECHA);       
    }
}

