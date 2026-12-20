package sprites;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import model.SpriteFactory;

/**
 * Esfera pequena (32 px, 50 puntos): rebota en parabola y desaparece al ser alcanzada
 * por un {@link Arpon} sin volver a dividirse.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class EsferaR extends Esfera {

    /** Diametro de la esfera pequena en pixeles. */
    public static final int DIAMETRE = 32;
    /** Velocidad horizontal base en pixeles por fotograma. */
    public static final int VELOCITAT = 3;
    /** Impulso vertical fijo al rebotar en el suelo (altura de bote: 136 px). */
    public static final int IMPULS = -17;
    /** Puntos concedidos al destruir una esfera pequena. */
    public static final int PUNTS = 50;

    private static final Color COLOR_BASE = new Color(30, 110, 210);
    private static final Color COLOR_CLAR = new Color(140, 200, 255);
    private static final Color COLOR_FOSC = new Color(15, 50, 120);

    /**
     * Crea una esfera pequena que comienza cayendo desde velocidad vertical cero.
     *
     * @param x          coordenada horizontal inicial
     * @param y          coordenada vertical inicial
     * @param velocitatX velocidad horizontal inicial (con signo de direccion)
     */
    public EsferaR(int x, int y, int velocitatX) {
        this(x, y, velocitatX, 0);
    }

    /**
     * Crea una esfera pequena con una velocidad vertical inicial explicita
     * (por ejemplo, {@code -9} al nacer de la division de una {@link EsferaL}).
     *
     * @param x          coordenada horizontal inicial
     * @param y          coordenada vertical inicial
     * @param velocitatX velocidad horizontal inicial (con signo de direccion)
     * @param vyInicial  velocidad vertical inicial
     */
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
