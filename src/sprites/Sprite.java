package sprites;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import controlador.GestorDeDibuix;

/**
 * Superclase abstracta de todos los sprites del juego.
 */
public abstract class Sprite {

    private int x;
    private int y;
    private int ample;
    private int alt;
    private boolean viu;
    private String clauImatge;

    protected Sprite(int x, int y, int ample, int alt, String clauImatge) {
        this.x = x;
        this.y = y;
        this.ample = ample;
        this.alt = alt;
        this.viu = true;
        this.clauImatge = clauImatge;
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

    public Rectangle getBounds() {
        return new Rectangle(x, y, ample, alt);
    }

    public abstract void animar();

    public void pintar(Graphics2D g) {
        if (!viu) {
            return;
        }
        if (clauImatge != null) {
            GestorDeDibuix.getInstancia().pintar(clauImatge, g, x, y, ample, alt);
        }
    }

    public boolean colision(Sprite s) {
        if (s == null || !this.viu || !s.viu) {
            return false;
        }
        return this.getBounds().intersects(s.getBounds());
    }
}
//```[cite: 15, 20, 23]
//
//        #### 2. `src/sprites/SpriteAnimat.java`
//        ```java
package sprites;

/**
 * Clase intermedia abstracta para los sprites que se mueven.
 */
public abstract class SpriteAnimat extends Sprite {

    protected SpriteAnimat(int x, int y, int ample, int alt, String clauImatge) {
        super(x, y, ample, alt, clauImatge);
    }
}
//```[cite: 15, 23]
//
//        #### 3. `src/sprites/Fondo.java` y `src/sprites/Marcador.java` (no animados)
//        ```java
package sprites;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import model.ListModelDeJoc;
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
        }
    }

    @Override
    public boolean colision(Sprite s) {
        return false;
    }
}
//```[cite: 15, 23, 25]
//
//        ```java
package sprites;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import model.ListModelDeJoc;
import vista.ZonaDeJoc;

/**
 * Marcador superior con puntos, vidas y nivel consultados del modelo.
 */
public class Marcador extends Sprite {

    public Marcador() {
        super(0, 0, ZonaDeJoc.ANCHO, 36, null);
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
        ListModelDeJoc model = ListModelDeJoc.getInstancia();
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(20, 20, 30, 220));
        g2.fillRect(getX(), getY(), getAmple(), getAlt());
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 15));
        g2.drawString(
                "PUNTOS: " + model.getPunts()
                        + "   VIDAS: " + model.getVides()
                        + "   NIVEL: " + model.getNivell(),
                16,
                23
        );
        if (model.isGameOver()) {
            g2.setColor(Color.RED);
            g2.setFont(new Font("SansSerif", Font.BOLD, 28));
            g2.drawString("GAME OVER", ZonaDeJoc.ANCHO / 2 - 85, ZonaDeJoc.ALTO / 2);
        }
        g2.dispose();
    }

    @Override
    public boolean colision(Sprite s) {
        return false;
    }
}
//``` *(Nota: en `Marcador` referenciamos `getPunts()`, `getVides()`, `getNivell()` e `isGameOver()` sobre `ListModelDeJoc`, que añadiremos al implementar `ListModelDeJoc` en la Parte B/F.)*[cite: 17, 22]
//
//        #### 4. `src/sprites/GimberBoy.java` y `src/sprites/Arpon.java`
//        ```java
package sprites;

import vista.ZonaDeJoc;

/**
 * Heroe del juego: se mueve en horizontal pegado al suelo.
 */
public class GimberBoy extends SpriteAnimat {

    public static final int AMPLE = 40;
    public static final int ALT = 48;
    public static final int VELOCITAT_X = 8;

    private int direccioX; // -1 izquierda, 0 quieto, 1 derecha
    private int vides;
    private int ticksInvulnerable;

    public GimberBoy(int x, int y, int videsInicials) {
        super(x, y, AMPLE, ALT, "GIMBERBOY");
        this.vides = videsInicials;
        this.direccioX = 0;
        this.ticksInvulnerable = 0;
    }

    public int getDireccioX() {
        return direccioX;
    }

    public void setDireccioX(int direccioX) {
        this.direccioX = direccioX;
    }

    public int getVides() {
        return vides;
    }

    public boolean isInvulnerable() {
        return ticksInvulnerable > 0;
    }

    public void activarInvulnerabilitat(int ticks) {
        this.ticksInvulnerable = ticks;
    }

    public void perdreVida(int ticksInvulnerabilitat) {
        if (ticksInvulnerable > 0 || vides <= 0) {
            return;
        }
        vides--;
        ticksInvulnerable = ticksInvulnerabilitat;
        if (vides <= 0) {
            setClauImatge("GIMBERBOY_DEAD");
        }
    }

    @Override
    public void animar() {
        if (!isViu()) {
            return;
        }
        if (ticksInvulnerable > 0) {
            ticksInvulnerable--;
        }
        int nouX = getX() + direccioX * VELOCITAT_X;
        if (nouX < 0) {
            nouX = 0;
        }
        if (nouX + getAmple() > ZonaDeJoc.ANCHO) {
            nouX = ZonaDeJoc.ANCHO - getAmple();
        }
        setX(nouX);
        setY(ZonaDeJoc.SUELO - getAlt());

        if (vides <= 0) {
            setClauImatge("GIMBERBOY_DEAD");
        } else if (direccioX != 0) {
            setClauImatge("GIMBERBOY_RUN");
        } else {
            setClauImatge("GIMBERBOY");
        }
    }
}
```[cite: 15, 17, 25]

        ```java
package sprites;

import vista.ZonaDeJoc;

/**
 * Arpon disparado por el heroe: sube 15 px por fotograma y muere al salir por arriba.
 */
public class Arpon extends SpriteAnimat {

    public static final int AMPLE = 16;
    public static final int ALT = 48;
    public static final int VELOCITAT_Y = 15;

    public Arpon(int x, int y) {
        super(x, y, AMPLE, ALT, "ARPO");
    }

    @Override
    public void animar() {
        if (!isViu()) {
            return;
        }
        setY(getY() - VELOCITAT_Y);
        if (getY() + getAlt() < ZonaDeJoc.ALT_HUD) {
            matar();
        }
    }
}
//```[cite: 1, 15, 25]
//
//        #### 5. `src/sprites/Esfera.java`, `src/sprites/EsferaL.java` y `src/sprites/EsferaR.java` (Opción A)
//        ```java
package sprites;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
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
//```[cite: 1, 2, 3, 4, 6, 8, 9, 10]
//
//        ```java
package sprites;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import model.SpriteFactory;

/**
 * Esfera grande (64 px, 100 puntos): al ser alcanzada se divide en dos EsferaR.
 */
public class EsferaL extends Esfera {

    public static final int DIAMETRE = 64;
    public static final int VELOCITAT = 5;
    public static final int IMPULS = -24;
    public static final int PUNTS = 100;

    private static final Color COLOR_BASE = new Color(200, 30, 40);
    private static final Color COLOR_CLAR = new Color(255, 140, 130);
    private static final Color COLOR_FOSC = new Color(110, 10, 20);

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
        filles.add(factory.crear(SpriteFactory.ESFERA_R, getX(), yFilla));
        filles.add(factory.crear(SpriteFactory.ESFERA_R, getX() + getAmple() - EsferaR.DIAMETRE, yFilla));
        if (filles.size() >= 2 && filles.get(0) instanceof EsferaR && filles.get(1) instanceof EsferaR) {
            EsferaR e1 = (EsferaR) filles.get(0);
            EsferaR e2 = (EsferaR) filles.get(1);
            e1.setVx(-Math.abs(EsferaR.VELOCITAT));
            e1.setVy(-9);
            e2.setVx(Math.abs(EsferaR.VELOCITAT));
            e2.setVy(-9);
        }
        return filles;
    }
}
//```[cite: 1, 2, 4, 5, 6, 8, 10]
//
//        ```java
package sprites;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import model.SpriteFactory;

/**
 * Esfera pequena (32 px, 50 puntos): desaparece al ser alcanzada.
 */
public class EsferaR extends Esfera {

    public static final int DIAMETRE = 32;
    public static final int VELOCITAT = 3;
    public static final int IMPULS = -17;
    public static final int PUNTS = 50;

    private static final Color COLOR_BASE = new Color(30, 110, 210);
    private static final Color COLOR_CLAR = new Color(140, 200, 255);
    private static final Color COLOR_FOSC = new Color(15, 50, 120);

    public EsferaR(int x, int y, int velocitatX) {
        this(x, y, velocitatX, 0);
    }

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
//```[cite: 1, 2, 4, 5, 6, 8, 10]
//
//        #### 6. `src/sprites/NaveEspacial.java` y `src/sprites/Alimento.java`
//        ```java
package sprites;

import vista.ZonaDeJoc;

/**
 * Nave espacial que avanza en horizontal hacia la derecha (3 px por fotograma).
 */
public class NaveEspacial extends SpriteAnimat {

    public static final int AMPLE = 48;
    public static final int ALT = 28;
    public static final int VELOCITAT_X = 3;

    public NaveEspacial(int x, int y) {
        super(x, y, AMPLE, ALT, "NAU");
    }

    @Override
    public void animar() {
        if (!isViu()) {
            return;
        }
        setX(getX() + VELOCITAT_X);
        if (getX() > ZonaDeJoc.ANCHO) {
            matar();
        }
    }
}
```[cite: 15, 25]

        ```java
package sprites;

import vista.ZonaDeJoc;

/**
 * Alimento bonus que cae 5 px por fotograma y se detiene en el suelo.
 */
public class Alimento extends SpriteAnimat {

    public static final int AMPLE = 28;
    public static final int ALT = 28;
    public static final int VELOCITAT_Y = 5;

    public Alimento(int x, int y) {
        super(x, y, AMPLE, ALT, "ALIMENT");
    }

    @Override
    public void animar() {
        if (!isViu()) {
            return;
        }
        int nouY = getY() + VELOCITAT_Y;
        if (nouY + getAlt() >= ZonaDeJoc.SUELO) {
            nouY = ZonaDeJoc.SUELO - getAlt();
        }
        setY(nouY);
    }
}
//```[cite: 15, 25]
//
//        ---
//
//        ### ¿Qué pasamos al siguiente paso?
//Ya tenemos toda la **Parte A** montada con la **Opción A** para las esferas[cite: 8, 15]. Antes de pasar al **Paso 2 (Parte B y Parte C: Modelo Singleton + colección + Observer)**, dime si quieres que definamos en `ZonaDeJoc` las constantes `SUELO` y `ALT_HUD` (por ejemplo, `ALT_HUD = 36` y `SUELO = ALTO - 40`) y registremos alguna imagen de fondo/nave desde `recursos adicionales/` en `ZonaDeJoc`[cite: 15, 16, 18, 22, 25], o si avanzamos directamente con `ListModelDeJoc` y `Observador`.