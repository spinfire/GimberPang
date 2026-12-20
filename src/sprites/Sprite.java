package sprites;

import java.awt.Graphics2D;
import java.awt.Rectangle;

import controlador.GestorDeDibuix;

/**
 * Superclase abstracta de la jerarquia polimorfica de sprites de GimberPang.
 * Encapsula posicion, dimension, estado vital, clave de imagen y composicion con
 * una {@link EstrategiaMoviment} (patron Strategy).
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public abstract class Sprite {

    private int x;
    private int y;
    private int ample;
    private int alt;
    private boolean viu;
    private String clauImatge;
    private EstrategiaMoviment estrategia;

    /**
     * Inicializa los atributos comunes de cualquier sprite de la escena.
     *
     * @param x          coordenada horizontal superior izquierda
     * @param y          coordenada vertical superior izquierda
     * @param ample      anchura del sprite en pixeles
     * @param alt        altura del sprite en pixeles
     * @param clauImatge clave de imagen en {@link GestorDeDibuix} (o {@code null} si pinta por codigo)
     * @param estrategia estrategia de movimiento asignada al sprite
     */
    protected Sprite(int x, int y, int ample, int alt, String clauImatge, EstrategiaMoviment estrategia) {
        this.x = x;
        this.y = y;
        this.ample = ample;
        this.alt = alt;
        this.viu = true;
        this.clauImatge = clauImatge;
        this.estrategia = estrategia;
    }

    /**
     * Devuelve la coordenada horizontal del sprite.
     *
     * @return coordenada {@code x} en pixeles
     */
    public int getX() {
        return x;
    }

    /**
     * Establece la coordenada horizontal del sprite.
     *
     * @param x nueva coordenada {@code x} en pixeles
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Devuelve la coordenada vertical del sprite.
     *
     * @return coordenada {@code y} en pixeles
     */
    public int getY() {
        return y;
    }

    /**
     * Establece la coordenada vertical del sprite.
     *
     * @param y nueva coordenada {@code y} en pixeles
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Devuelve la anchura del sprite.
     *
     * @return anchura en pixeles
     */
    public int getAmple() {
        return ample;
    }

    /**
     * Establece la anchura del sprite.
     *
     * @param ample nueva anchura en pixeles
     */
    public void setAmple(int ample) {
        this.ample = ample;
    }

    /**
     * Devuelve la altura del sprite.
     *
     * @return altura en pixeles
     */
    public int getAlt() {
        return alt;
    }

    /**
     * Establece la altura del sprite.
     *
     * @param alt nueva altura en pixeles
     */
    public void setAlt(int alt) {
        this.alt = alt;
    }

    /**
     * Indica si el sprite sigue activo en la escena.
     *
     * @return {@code true} si esta vivo; {@code false} si debe retirarse
     */
    public boolean isViu() {
        return viu;
    }

    /**
     * Establece manualmente el estado vital del sprite.
     *
     * @param viu nuevo estado vital
     */
    public void setViu(boolean viu) {
        this.viu = viu;
    }

    /** Marca el sprite como muerto para que el modelo lo retire en el siguiente ciclo. */
    public void matar() {
        this.viu = false;
    }

    /**
     * Devuelve la clave de imagen utilizada por {@link GestorDeDibuix}.
     *
     * @return clave de imagen, o {@code null} si no usa imagen registrada
     */
    public String getClauImatge() {
        return clauImatge;
    }

    /**
     * Cambia la clave de imagen del sprite (por ejemplo, al cambiar de animacion).
     *
     * @param clauImatge nueva clave de imagen
     */
    public void setClauImatge(String clauImatge) {
        this.clauImatge = clauImatge;
    }

    /**
     * Devuelve la estrategia de movimiento actual del sprite.
     *
     * @return estrategia de movimiento asignada
     */
    public EstrategiaMoviment getEstrategia() {
        return estrategia;
    }

    /**
     * Sustituye en tiempo de ejecucion la estrategia de movimiento del sprite (patron Strategy).
     *
     * @param estrategia nueva estrategia de movimiento
     */
    public void setEstrategia(EstrategiaMoviment estrategia) {
        this.estrategia = estrategia;
    }

    /**
     * Devuelve la caja envolvente rectangular del sprite para comprobaciones de colision.
     *
     * @return rectangulo {@code (x, y, ample, alt)} del sprite
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, ample, alt);
    }

    /** Actualiza el sprite en un fotograma delegando el desplazamiento en su estrategia. */
    public void animar() {
        if (!viu || estrategia == null) {
            return;
        }
        estrategia.moure(this);
    }

    /**
     * Dibuja el sprite delegando en {@link GestorDeDibuix} con su clave de imagen.
     *
     * @param g contexto grafico sobre el que se pinta
     */
    public void pintar(Graphics2D g) {
        if (!viu) {
            return;
        }
        if (clauImatge != null) {
            GestorDeDibuix.getInstancia().pintar(clauImatge, g, x, y, ample, alt);
        }
    }

    /**
     * Comprueba si la geometria de este sprite intersecta con un rectangulo dado.
     * Las subclases (como {@link Esfera}) pueden redefinirlo para aplicar colision circular.
     *
     * @param r rectangulo contra el que se comprueba el solapamiento
     * @return {@code true} si existe interseccion
     */
    protected boolean toca(Rectangle r) {
        return this.getBounds().intersects(r);
    }

    /**
     * Determina de forma simetrica si este sprite colisiona con otro sprite activo.
     *
     * @param s otro sprite con el que comprobar la colision
     * @return {@code true} si ambos estan vivos y sus formas se solapan
     */
    public boolean colision(Sprite s) {
        if (s == null || !this.viu || !s.viu) {
            return false;
        }
        return this.toca(s.getBounds()) && s.toca(this.getBounds());
    }
}
