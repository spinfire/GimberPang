package sprites;

import java.awt.Color;
import java.awt.Graphics2D;

import vista.ZonaDeJoc;

/**
 * Fondo estatico de la escena (no animado).
 */
public class Fondo extends Sprite {

    public Fondo(String clauImatge) {
        super(0, 0, ZonaDeJoc.ANCHO, ZonaDeJoc.ALTO, clauImatge);
    }

    @Override
    public void animar() {
        // Sin movimiento
    }

    @Override
    public void pintar(Graphics2D g) {
        if (!isViu()) {
            return;
        }
        if (getClauImatge() != null) {
            super.pintar(g);
        } else {
            g.setColor(Color.DARK_GRAY);
            g.fillRect(getX(), getY(), getAmple(), getAlt());
            g.setColor(new Color(70, 55, 45));
            g.fillRect(0, ZonaDeJoc.SUELO, ZonaDeJoc.ANCHO, ZonaDeJoc.ALTO - ZonaDeJoc.SUELO);
        }
    }

    @Override
    public boolean colision(Sprite s) {
        return false;
    }
}
