package sprites;

import controlador.GestorDeDibuix;

import java.awt.*;

/**
 * [Parte A] Superclase abstracta de todos los sprites del juego.
 *
 * TODO [Parte A]: disenyad aqui la jerarquia completa.
 *  - Atributos comunes (encapsulados): coordenadas x, y; dimension
 *    (ample, alt); estado viu/mort; ... los que decidais.
 *  - Constructor parametrizado (las subclases usaran super(...)).
 *  - Comportamientos:
 *      animar()                  -> actualiza la posicion segun el movimiento
 *      pintar(Graphics2D g)      -> se dibuja a si mismo via GestorDeDibuix
 *      colision(Sprite s)        -> true si los rectangulos se solapan
 *                                   (false siempre en los no animados)
 *  - Decidid razonadamente si conviene una clase intermedia para los
 *    animados y justificadlo en la memoria.
 *
 * Las claves de imagen disponibles las registra ZonaDeJoc en el
 * GestorDeDibuix (GIMBERBOY, ARPO, ALIMENT, ...).
 */
public abstract class Sprite {
    protected int x;
    protected int y;
    protected int ample;
    protected int alt;
    protected boolean viu;
    protected String clauImatge;
    protected EstrategiaMoviment estrategia;


public Sprite(int x, int y, int ample, int alt, String clauImatge, EstrategiaMoviment estrategia){
  this.x = x;
  this.y = y;
  this.ample = ample;
  this.alt = alt;
  this.clauImatge = clauImatge;
  this.estrategia = estrategia;
  this.viu = true;
}

public void animar (){
    if (estrategia != null){
        estrategia.moure(this);
    }
}

public void pintar (Graphics2D g){
    GestorDeDibuix.getInstancia().pintar(clauImatge, g, x, y, ample, alt);
}
    // Los sprites que no esten animados no tendran colision
public boolean colision(Sprite s){
    if (!this.esAnimat() || !s.esAnimat() || !this.viu || !s.isViu()) {
        return false;
    }
    Rectangle r1 = new Rectangle(this.x, this.y, this.ample, this.alt);
    Rectangle r2 = new Rectangle(s.x, s.y, s.ample, s.alt);
    return r1.intersects(r2);

}
// metodo abstracto para diferenciar que esta animado y que es estatico
public abstract boolean esAnimat();

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    public int getAmple() { return ample; }
    public int getAlt() { return alt; }
    public boolean isViu() { return viu; }
    public void setViu(boolean viu) { this.viu = viu; }
    public void setEstrategia(EstrategiaMoviment estrategia) { this.estrategia = estrategia; }
    // TODO [Parte A]

}
