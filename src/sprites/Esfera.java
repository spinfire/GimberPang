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
import vista.ZonaDeJoc;

/**
 * Clase abstracta intermedia para las esferas con fisica parabolica y rebote.
 */
public abstract class Esfera extends SpriteAnimat {

    public static final int GRAVEDAD = 1;

    private int vx;
    private int vy;
    private final int impuls;

    protected Esfera(int x, int y, int diametre, int vx, int impuls, int vyInicial) {
        super(x, y, diametre, diametre, null);
        this.vx = vx;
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
    public void animar() {
        if (!isViu()) {
            return;
        }
        vy = vy + GRAVEDAD;
        setX(getX() + vx);
        setY(getY() + vy);

        if (getX() < 0) {
            setX(0);
            vx = Math.abs(vx);
        }
        if (getX() + getAmple() > ZonaDeJoc.ANCHO) {
            setX(ZonaDeJoc.ANCHO - getAmple());
            vx = -Math.abs(vx);
        }
        if (getY() + getAlt() >= ZonaDeJoc.SUELO) {
            setY(ZonaDeJoc.SUELO - getAlt());
            vy = impuls;
        }
        if (getY() < ZonaDeJoc.ALT_HUD) {
            setY(ZonaDeJoc.ALT_HUD);
            vy = Math.max(vy, 0);
        }
    }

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

    @Override
    public boolean colision(Sprite s) {
        if (s == null || !isViu() || !s.isViu()) {
            return false;
        }
        return toca(s.getBounds());
    }

    public abstract int getPunts();

    public abstract List<Sprite> dividir(SpriteFactory factory);
}
