
import static java.awt.event.KeyEvent.*;
import edu.epromero.util.*;
import edu.epromero.util.Imagen;
import java.awt.Color;
import java.awt.Font;
/**
 *
 * @author kenne
 */
public class Juego {
    private Bola  pelota;
    private RaquetaIA master;
    private RaquetaSinI yo;
    private Entrada e;
    private ElementoGrafico elemento[];
    Juego ()
    {
        pelota = new Bola();
        master = new RaquetaIA();
        yo= new RaquetaSinI();
        inicia();
        e = new Entrada();
        
    }
    /** 
     * Inicia. Da valores iniciales a los objetos del juego
     */
    void inicia()
    {
       /* Establece la escala*/
       LienzoStd.ponTamanioLienzo(1200, 600);
       LienzoStd.ponEscalaX(0, 1200);
       LienzoStd.ponEscalaY(0, 600);
       pelota.inicia();
       master.inicia();
       yo.inicia();
       
       elemento = new ElementoGrafico[3];
       elemento[0]=pelota;
       elemento[1]=master;
       elemento[2]=yo;
       
    }
    void Mueve()
    {
        double x,y;
        //int i;
        int tecla=0;
        // Que esta haciendo el usuario con el teclado o el raton?
        x=LienzoStd.ratonX();
        y=LienzoStd.ratonY();
        
        if (LienzoStd.fuePulsadaTecla(VK_UP))
        {
            tecla=ElementoGrafico.ARRIBA ;
            //LienzoStd.texto(x, y, "arriba");
        }
        else
        if (LienzoStd.fuePulsadaTecla(VK_DOWN))
        {
            tecla=ElementoGrafico.ABAJO;
            //LienzoStd.texto(x, y, "abajo");
        }
        
        e.setBola(pelota);
        e.setTecla(tecla);
        
        for (int i=0; i<elemento.length; i++)
        {
            elemento[i].Mueve(e);
        }
        //Si se encuentra en el espacio en donde se mueve la pelota y no hay colision
        //QUita la vida
        master.HayColision(e);
        if (yo.HayColision(e))
            pelota.Rebota();
        else
            
        if (e.getBola().getComponenteX()==ElementoGrafico.IZQUIERDA)
            if (e.getBola().getColumna() <LienzoStd.pideLimiteXMin() )
            {
                
                   yo.setVidas(yo.getVidas()-1); 
                    
            }

               
    }   
    void Pinta()
    {
        Imagen imgFondo = new Imagen("C:\\Users\\kenne\\OneDrive\\Escritorio\\PROGRAMACION ORIENTADA A OBJETOS\\FesPonga\\src\\pasto.png");

        for (int i=0; i<10; i++)
            for (int j=0; j<10;j++) 
                LienzoStd.dibujo(i*140, j*100, imgFondo);
        for (int i=0; i<elemento.length; i++)
        {
            elemento[i].Pinta();
        }
        Font fuente=new Font("Monospaced", Font.BOLD, 36);
        LienzoStd.ponFuente(fuente);
        LienzoStd.ponColorLapiz(Color.YELLOW);
        LienzoStd.texto(LienzoStd.pideLimiteXMax()/5, (4*LienzoStd.pideLimiteYMax())/5, "TU "+yo.getVidas());
        LienzoStd.texto((4*LienzoStd.pideLimiteXMax())/5, (4*LienzoStd.pideLimiteYMax())/5, "IA "+master.getVidas());
    }
    void Borra()
    {
        
        LienzoStd.limpia();
    }

    public Bola getPelota() {
        return pelota;
    }

    public void setPelota(Bola pelota) {
        this.pelota = pelota;
    }

    public RaquetaIA getMaster() {
        return master;
    }

    public void setMaster(RaquetaIA master) {
        this.master = master;
    }

    public RaquetaSinI getYo() {
        return yo;
    }

    public void setYo(RaquetaSinI yo) {
        this.yo = yo;
    }
    
}
