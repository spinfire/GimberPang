package sprites;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import model.SpriteFactory;

/**
 * Esfera grande (64 px, 100 puntos): al ser alcanzada se divide en dos EsferaR.
 */
public class EsferaL extends Esfera {

    public static final int DIAMETRE = 64;
    public static final int VELOCITAT = 5;
    public static final int IMPULS = -24;
    public static final int PUNTS = 100;

    private static final Color COLOR_BASE = new Color(200, 30, 40);
    private static final Color COLOR_CLAR = new Color(255, 140, 130);
    private static final Color COLOR_FOSC = new Color(110, 10, 20);

    public EsferaL(int x, int y, int velocitatX) {
        super(x, y, DIAMETRE, velocitatX, IMPULS, 0);
    }

    @Override
    public void pintar(Graphics2D g) {
        pintarBola(g, COLOR_BASE, COLOR_CLAR, COLOR_FOSC);
    }

    @Override
    public int getPunts() {
        return PUNTS;
    }

    @Override
    public List<Sprite> dividir(SpriteFactory factory) {
        List<Sprite> filles = new ArrayList<>();
        if (factory == null) {
            return filles;
        }
        int yFilla = getY() + getAmple() / 4;
        filles.add(factory.crear(SpriteFactory.ESFERA_R, getX(), yFilla));
        filles.add(factory.crear(SpriteFactory.ESFERA_R, getX() + getAmple() - EsferaR.DIAMETRE, yFilla));
        if (filles.size() >= 2 && filles.get(0) instanceof EsferaR && filles.get(1) instanceof EsferaR) {
            EsferaR e1 = (EsferaR) filles.get(0);
            EsferaR e2 = (EsferaR) filles.get(1);
            e1.setVx(-Math.abs(EsferaR.VELOCITAT));
            e1.setVy(-9);
            e2.setVx(Math.abs(EsferaR.VELOCITAT));
            e2.setVy(-9);
        }
        return filles;
    }
}
