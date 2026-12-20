package sprites;

import vista.ZonaDeJoc;

/**
 * Nave espacial que avanza en horizontal hacia la derecha (3 px por fotograma).
 */
public class NaveEspacial extends SpriteAnimat {

    public static final int AMPLE = 48;
    public static final int ALT = 28;
    public static final int VELOCITAT_X = 3;

    public NaveEspacial(int x, int y) {
        super(x, y, AMPLE, ALT, "NAU");
    }

    @Override
    public void animar() {
        if (!isViu()) {
            return;
        }
        setX(getX() + VELOCITAT_X);
        if (getX() > ZonaDeJoc.ANCHO) {
            matar();
        }
    }
}
