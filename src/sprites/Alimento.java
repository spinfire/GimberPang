package sprites;

/**
 * Alimento bonus que cae 5 px por fotograma y se detiene en el suelo usando CaidaConParada.
 */
public class Alimento extends SpriteAnimat {

    public static final int AMPLE = 28;
    public static final int ALT = 28;
    public static final int VELOCITAT_Y = 5;

    public Alimento(int x, int y) {
        super(x, y, AMPLE, ALT, "ALIMENT", new CaidaConParada(VELOCITAT_Y));
    }
}
