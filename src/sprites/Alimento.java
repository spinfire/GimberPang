package sprites;

import vista.ZonaDeJoc;

/**
 * Alimento bonus que cae 5 px por fotograma y se detiene en el suelo.
 */
public class Alimento extends SpriteAnimat {

    public static final int AMPLE = 28;
    public static final int ALT = 28;
    public static final int VELOCITAT_Y = 5;

    public Alimento(int x, int y) {
        super(x, y, AMPLE, ALT, "ALIMENT");
    }

    @Override
    public void animar() {
        if (!isViu()) {
            return;
        }
        int nouY = getY() + VELOCITAT_Y;
        if (nouY + getAlt() >= ZonaDeJoc.SUELO) {
            nouY = ZonaDeJoc.SUELO - getAlt();
        }
        setY(nouY);
    }
}
