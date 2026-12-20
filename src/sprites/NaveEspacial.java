package sprites;

/**
 * Nave espacial bonus que recorre la parte superior de la escena hacia la derecha
 * mediante {@link MovimentLineal}. Su estrategia puede cambiarse en caliente con
 * {@link #setEstrategia(EstrategiaMoviment)} al recoger un {@link Alimento}.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class NaveEspacial extends SpriteAnimat {

    /** Anchura de la nave en pixeles. */
    public static final int AMPLE = 48;
    /** Altura de la nave en pixeles. */
    public static final int ALT = 28;
    /** Velocidad horizontal lineal en pixeles por fotograma. */
    public static final int VELOCITAT_X = 3;

    /**
     * Crea una nave espacial en la posicion inicial con movimiento lineal a la derecha.
     *
     * @param x coordenada horizontal inicial
     * @param y coordenada vertical inicial
     */
    public NaveEspacial(int x, int y) {
        super(x, y, AMPLE, ALT, "NAU", new MovimentLineal(VELOCITAT_X));
    }
}
