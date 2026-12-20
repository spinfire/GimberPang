package sprites;

import vista.ZonaDeJoc;

/**
 * Arpon disparado por el heroe: sube 15 px por fotograma y muere al salir por arriba.
 */
public class Arpon extends SpriteAnimat {

    public static final int AMPLE = 16;
    public static final int ALT = 48;
    public static final int VELOCITAT_Y = 15;

    public Arpon(int x, int y) {
        super(x, y, AMPLE, ALT, "ARPO");
    }

    @Override
    public void animar() {
        if (!isViu()) {
            return;
        }
        setY(getY() - VELOCITAT_Y);
        if (getY() + getAlt() < ZonaDeJoc.ALT_HUD) {
            matar();
        }
    }
}
