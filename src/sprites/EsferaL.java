package sprites;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import model.SpriteFactory;

/**
 * Esfera grande (64 px, 100 puntos): rebota en parabola y al ser alcanzada por un
 * {@link Arpon} se divide en dos {@link EsferaR} que salen en sentidos opuestos.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class EsferaL extends Esfera {

    /** Diametro de la esfera grande en pixeles. */
    public static final int DIAMETRE = 64;
    /** Velocidad horizontal base en pixeles por fotograma. */
    public static final int VELOCITAT = 5;
    /** Impulso vertical fijo al rebotar en el suelo (altura de bote: 276 px). */
    public static final int IMPULS = -24;
    /** Puntos concedidos al destruir una esfera grande. */
    public static final int PUNTS = 100;

    private static final Color COLOR_BASE = new Color(200, 30, 40);
    private static final Color COLOR_CLAR = new Color(255, 140, 130);
    private static final Color COLOR_FOSC = new Color(110, 10, 20);

    /**
     * Crea una esfera grande en la posicion y sentido horizontal indicados.
     *
     * @param x          coordenada horizontal inicial
     * @param y          coordenada vertical inicial
     * @param velocitatX velocidad horizontal inicial (con signo de direccion)
     */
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
        filles.add(factory.crear(SpriteFactory.ESFERA_R, getX(), yFilla, -EsferaR.VELOCITAT, -9));
        filles.add(factory.crear(SpriteFactory.ESFERA_R, getX() + getAmple() - EsferaR.DIAMETRE, yFilla, EsferaR.VELOCITAT, -9));
        return filles;
    }
}
