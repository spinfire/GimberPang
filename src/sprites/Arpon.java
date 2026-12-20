package sprites;

/**
 * Arpon disparado por el heroe: sube 15 px por fotograma usando MovimentVerticalAscendent.
 */
public class Arpon extends SpriteAnimat {

    public static final int AMPLE = 16;
    public static final int ALT = 48;
    public static final int VELOCITAT_Y = 15;

    public Arpon(int x, int y) {
        super(x, y, AMPLE, ALT, "ARPO", new MovimentVerticalAscendent(VELOCITAT_Y));
    }
}
