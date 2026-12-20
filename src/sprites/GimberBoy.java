package sprites;

/**
 * Heroe del juego: se mueve en horizontal pegado al suelo usando MovimentTeclat.
 */
public class GimberBoy extends SpriteAnimat {

    public static final int AMPLE = 40;
    public static final int ALT = 48;
    public static final int VELOCITAT_X = 8;

    private int direccioX; // -1 izquierda, 0 quieto, 1 derecha
    private int vides;
    private int ticksInvulnerable;

    public GimberBoy(int x, int y, int videsInicials) {
        super(x, y, AMPLE, ALT, "GIMBERBOY", new MovimentTeclat(VELOCITAT_X));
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
        super.animar();

        if (vides <= 0) {
            setClauImatge("GIMBERBOY_DEAD");
        } else if (direccioX != 0) {
            setClauImatge("GIMBERBOY_RUN");
        } else {
            setClauImatge("GIMBERBOY");
        }
    }
}
