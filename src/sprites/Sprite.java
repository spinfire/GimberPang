package sprites;

import java.awt.Graphics2D;
import java.awt.Rectangle;

import controlador.GestorDeDibuix;

/**
 * Superclase abstracta de todos los sprites del juego.
 * Mantiene posicion, dimension, estado vital y su estrategia de movimiento (Strategy).
 */
public abstract class Sprite {

    private int x;
    private int y;
    private int ample;
    private int alt;
    private boolean viu;
    private String clauImatge;
    private EstrategiaMoviment estrategia;

    protected Sprite(int x, int y, int ample, int alt, String clauImatge, EstrategiaMoviment estrategia) {
        this.x = x;
        this.y = y;
        this.ample = ample;
        this.alt = alt;
        this.viu = true;
        this.clauImatge = clauImatge;
        this.estrategia = estrategia;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getAmple() {
        return ample;
    }

    public void setAmple(int ample) {
        this.ample = ample;
    }

    public int getAlt() {
        return alt;
    }

    public void setAlt(int alt) {
        this.alt = alt;
    }

    public boolean isViu() {
        return viu;
    }

    public void setViu(boolean viu) {
        this.viu = viu;
    }

    public void matar() {
        this.viu = false;
    }

    public String getClauImatge() {
        return clauImatge;
    }

    public void setClauImatge(String clauImatge) {
        this.clauImatge = clauImatge;
    }

    public EstrategiaMoviment getEstrategia() {
        return estrategia;
    }

    public void setEstrategia(EstrategiaMoviment estrategia) {
        this.estrategia = estrategia;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, ample, alt);
    }

    /**
     * Actualiza el sprite en un fotograma delegando el movimiento en su estrategia.
     */
    public void animar() {
        if (!viu || estrategia == null) {
            return;
        }
        estrategia.moure(this);
    }

    public void pintar(Graphics2D g) {
        if (!viu) {
            return;
        }
        if (clauImatge != null) {
            GestorDeDibuix.getInstancia().pintar(clauImatge, g, x, y, ample, alt);
        }
    }

    protected boolean toca(Rectangle r) {
        return this.getBounds().intersects(r);
    }

    public boolean colision(Sprite s) {
        if (s == null || !this.viu || !s.viu) {
            return false;
        }
        return this.toca(s.getBounds()) && s.toca(this.getBounds());
    }
}
