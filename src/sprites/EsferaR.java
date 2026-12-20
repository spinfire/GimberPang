package sprites;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import model.SpriteFactory;

/**
 * Esfera pequena (32 px, 50 puntos): desaparece al ser alcanzada.
 */
public class EsferaR extends Esfera {

    public static final int DIAMETRE = 32;
    public static final int VELOCITAT = 3;
    public static final int IMPULS = -17;
    public static final int PUNTS = 50;

    private static final Color COLOR_BASE = new Color(30, 110, 210);
    private static final Color COLOR_CLAR = new Color(140, 200, 255);
    private static final Color COLOR_FOSC = new Color(15, 50, 120);

    public EsferaR(int x, int y, int velocitatX) {
        this(x, y, velocitatX, 0);
    }

    public EsferaR(int x, int y, int velocitatX, int vyInicial) {
        super(x, y, DIAMETRE, velocitatX, IMPULS, vyInicial);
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
        return new ArrayList<>();
    }
}
