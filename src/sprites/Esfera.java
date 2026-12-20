package sprites;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.util.List;

import model.SpriteFactory;

/**
 * Clase abstracta intermedia para las esferas del juego ({@link EsferaL} y {@link EsferaR}).
 * Centraliza la composicion con {@link ParabolicoRebote}, el dibujado esferico con
 * degradado radial y la deteccion de colision circular frente a rectangulos.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public abstract class Esfera extends SpriteAnimat {

    /**
     * Crea una esfera asignandole una instancia propia de {@link ParabolicoRebote}.
     *
     * @param x         coordenada horizontal inicial
     * @param y         coordenada vertical inicial
     * @param diametre  diametro de la esfera en pixeles
     * @param vx        velocidad horizontal inicial (con signo de direccion)
     * @param impuls    impulso vertical fijo al rebotar en el suelo
     * @param vyInicial velocidad vertical inicial
     */
    protected Esfera(int x, int y, int diametre, int vx, int impuls, int vyInicial) {
        super(x, y, diametre, diametre, null, new ParabolicoRebote(vx, impuls, vyInicial));
    }

    /**
     * Dibuja la esfera con degradado radial, contorno arcade y brillo especular.
     *
     * @param g    contexto grafico sobre el que se dibuja
     * @param base color principal de la esfera
     * @param clar color iluminado en el foco de luz
     * @param fosc color oscuro en el borde opuesto
     */
    protected void pintarBola(Graphics2D g, Color base, Color clar, Color fosc) {
        if (!isViu()) {
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int d = getAmple();
        int xPos = getX();
        int yPos = getY();

        Point2D llum = new Point2D.Float(xPos + d * 0.35f, yPos + d * 0.30f);
        g2.setPaint(new RadialGradientPaint(
                llum,
                d * 0.75f,
                new float[] { 0f, 0.55f, 1f },
                new Color[] { clar, base, fosc }
        ));
        g2.fill(new Ellipse2D.Float(xPos, yPos, d, d));

        g2.setStroke(new BasicStroke(Math.max(1.5f, d / 24f)));
        g2.setColor(fosc.darker());
        g2.draw(new Ellipse2D.Float(xPos, yPos, d, d));

        g2.setColor(new Color(255, 255, 255, 190));
        g2.fill(new Ellipse2D.Float(xPos + d * 0.20f, yPos + d * 0.14f, d * 0.26f, d * 0.17f));
        g2.dispose();
    }

    @Override
    protected boolean toca(Rectangle r) {
        double radi = getAmple() / 2.0;
        double cx = getX() + radi;
        double cy = getY() + radi;
        double px = Math.max(r.x, Math.min(cx, r.x + r.width));
        double py = Math.max(r.y, Math.min(cy, r.y + r.height));
        double dx = cx - px;
        double dy = cy - py;
        return dx * dx + dy * dy <= radi * radi;
    }

    /**
     * Devuelve la puntuacion otorgada al jugador al destruir esta esfera.
     *
     * @return puntos concedidos al impactar con el arpon
     */
    public abstract int getPunts();

    /**
     * Genera las esferas hijas resultantes al ser alcanzada por un arpon, usando la fabrica.
     *
     * @param factory fabrica de sprites dinamicos para instanciar las hijas
     * @return lista de esferas hijas (vacia si es una esfera pequena)
     */
    public abstract List<Sprite> dividir(SpriteFactory factory);
}
