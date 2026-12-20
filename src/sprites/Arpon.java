package sprites;

/**
 * Arpon disparado por {@link GimberBoy}: asciende verticalmente mediante
 * {@link MovimentVerticalAscendent} y desaparece al alcanzar el techo o una esfera.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class Arpon extends SpriteAnimat {

    /** Anchura del arpon en pixeles. */
    public static final int AMPLE = 16;
    /** Altura del arpon en pixeles. */
    public static final int ALT = 48;
    /** Velocidad ascendente en pixeles por fotograma. */
    public static final int VELOCITAT_Y = 15;

    /**
     * Crea un arpon en la posicion inicial indicada sobre el heroe.
     *
     * @param x coordenada horizontal inicial
     * @param y coordenada vertical inicial
     */
    public Arpon(int x, int y) {
        super(x, y, AMPLE, ALT, "ARPO", new MovimentVerticalAscendent(VELOCITAT_Y));
    }
}
