package sprites;

import java.awt.Color;
import java.awt.Graphics2D;

import vista.ZonaDeJoc;

/**
 * Fondo estatico de la escena del juego (sprite no animado y no colisionable).
 * Ocupa siempre la primera posicion de la lista de entidades del modelo.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class Fondo extends Sprite {

    /**
     * Crea el fondo cubriendo toda la escena con estrategia estatica.
     *
     * @param clauImatge clave de imagen registrada en {@code GestorDeDibuix}, o {@code null} para fondo solido
     */
    public Fondo(String clauImatge) {
        super(0, 0, ZonaDeJoc.ANCHO, ZonaDeJoc.ALTO, clauImatge, new MovimentEstatic());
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
