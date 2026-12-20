package sprites;

/**
 * Nave espacial que avanza en horizontal hacia la derecha usando MovimentLineal.
 * Su estrategia puede cambiarse en caliente mediante setEstrategia(...).
 */
public class NaveEspacial extends SpriteAnimat {

    public static final int AMPLE = 48;
    public static final int ALT = 28;
    public static final int VELOCITAT_X = 3;

    public NaveEspacial(int x, int y) {
        super(x, y, AMPLE, ALT, "NAU", new MovimentLineal(VELOCITAT_X));
    }
}
