package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (patron Strategy) de movimiento parabolico con gravedad
 * y rebote de impulso fijo en el suelo, compartida por {@link EsferaL} y {@link EsferaR}.
 * Cada esfera posee su propia instancia porque esta estrategia guarda estado ({@code vx}, {@code vy}).
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class ParabolicoRebote implements EstrategiaMoviment {

    /** Aceleracion gravitatoria aplicada en cada fotograma (px/fotograma^2). */
    public static final int GRAVEDAD = 1;

    private int vx;
    private int vy;
    private final int impuls;

    /**
     * Crea una estrategia parabolica con velocidad horizontal, impulso fijo de rebote
     * y velocidad vertical inicial.
     *
     * @param velocitatHorizontal velocidad horizontal constante (el signo marca la direccion)
     * @param impuls              velocidad vertical negativa aplicada al tocar el suelo
     * @param vyInicial           velocidad vertical inicial (0 al caer, negativa al dividirse)
     */
    public ParabolicoRebote(int velocitatHorizontal, int impuls, int vyInicial) {
        this.vx = velocitatHorizontal;
        this.impuls = impuls;
        this.vy = vyInicial;
    }

    /**
     * Devuelve la velocidad horizontal actual.
     *
     * @return velocidad horizontal en pixeles por fotograma
     */
    public int getVx() {
        return vx;
    }

    /**
     * Modifica la velocidad horizontal actual.
     *
     * @param vx nueva velocidad horizontal con signo de direccion
     */
    public void setVx(int vx) {
        this.vx = vx;
    }

    /**
     * Devuelve la velocidad vertical actual.
     *
     * @return velocidad vertical en pixeles por fotograma
     */
    public int getVy() {
        return vy;
    }

    /**
     * Modifica la velocidad vertical actual.
     *
     * @param vy nueva velocidad vertical
     */
    public void setVy(int vy) {
        this.vy = vy;
    }

    /**
     * Devuelve el impulso fijo aplicado al rebotar en el suelo.
     *
     * @return impulso vertical negativo
     */
    public int getImpuls() {
        return impuls;
    }

    @Override
    public void moure(Sprite s) {
        // 1) Gravedad y avance
        vy = vy + GRAVEDAD;
        s.setX(s.getX() + vx);
        s.setY(s.getY() + vy);

        // 2) Paredes: recolocar dentro y fijar sentido
        if (s.getX() < 0) {
            s.setX(0);
            vx = Math.abs(vx);
        }
        if (s.getX() + s.getAmple() > ZonaDeJoc.ANCHO) {
            s.setX(ZonaDeJoc.ANCHO - s.getAmple());
            vx = -Math.abs(vx);
        }

        // 3) Suelo: impulso fijo (bote siempre a la misma altura)
        if (s.getY() + s.getAlt() >= ZonaDeJoc.SUELO) {
            s.setY(ZonaDeJoc.SUELO - s.getAlt());
            vy = impuls;
        }

        // 4) Techo (debajo del marcador): deja de subir
        if (s.getY() < ZonaDeJoc.ALT_HUD) {
            s.setY(ZonaDeJoc.ALT_HUD);
            vy = Math.max(vy, 0);
        }
    }
}
