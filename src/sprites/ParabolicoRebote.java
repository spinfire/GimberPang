package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (Strategy) de movimiento parabolico con gravedad
 * y rebote de impulso fijo en el suelo, compartida por EsferaL y EsferaR.
 */
public class ParabolicoRebote implements EstrategiaMoviment {

    public static final int GRAVEDAD = 1;

    private int vx;
    private int vy;
    private final int impuls;

    public ParabolicoRebote(int velocitatHorizontal, int impuls, int vyInicial) {
        this.vx = velocitatHorizontal;
        this.impuls = impuls;
        this.vy = vyInicial;
    }

    public int getVx() {
        return vx;
    }

    public void setVx(int vx) {
        this.vx = vx;
    }

    public int getVy() {
        return vy;
    }

    public void setVy(int vy) {
        this.vy = vy;
    }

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
