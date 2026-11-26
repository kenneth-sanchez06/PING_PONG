import edu.epromero.util.LienzoStd;
import edu.epromero.util.Imagen;
/**
 *
 * @author kenne
 */
abstract public class ElementoGrafico {
    
    //Variables comunes
    protected double columna; //Columna del elemento
    protected double renglon; //Renglon del elemento
    protected String sprite; //El nombre del archivo que contiene el sprite
    protected Imagen imgSprite;

 
    
    public static final int DERECHA = 1;
    public static final int IZQUIERDA = -1;
    public static final int ARRIBA = 1;
    public static final int ABAJO = -1;
    /**
     * Este es el constructor
     */
    public ElementoGrafico() {
        setColumna(0);
        setRenglon(0);
        setSprite("");
     
    }
    /**
     * Este es el constructor
     * @param col la columna en la que se establece la imagen
     * @param ren el renglon en la que se establece la imagen
     */
    public ElementoGrafico(double col, double ren) {
        setColumna(col);
        setRenglon(ren);
        setSprite("");
     
    }
    
    public Imagen getImgSprite() {
        return imgSprite;
    }

    public void setImgSprite(Imagen imgSprite) {
        this.imgSprite = imgSprite;
    }
    public void inicia()
    {
        imgSprite = new Imagen(sprite);
    }
    public void Pinta()
    {
        LienzoStd.dibujo(getColumna(), getRenglon(), imgSprite);        
    }
    

    public double getColumna() {
        return columna;
    }

    public void setColumna(double columna) {
        this.columna = columna;
    }

    public double getRenglon() {
        return renglon;
    }

    public void setRenglon(double renglon) {
        this.renglon = renglon;
    }

    public String getSprite() {
        return sprite;
    }

    public void setSprite(String sprite) {
        this.sprite = sprite;
    }    
    abstract void Mueve(Entrada e);
            
}

