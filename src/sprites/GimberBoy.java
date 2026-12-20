package sprites;

/**
 * Heroe controlado por el jugador: recorre el suelo horizontalmente mediante
 * {@link MovimentTeclat}, gestiona sus vidas y dispone de invulnerabilidad temporal
 * tras recibir un impacto.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class GimberBoy extends SpriteAnimat {

    /** Anchura del heroe en pixeles. */
    public static final int AMPLE = 40;
    /** Altura del heroe en pixeles. */
    public static final int ALT = 48;
    /** Velocidad de desplazamiento horizontal en pixeles por fotograma. */
    public static final int VELOCITAT_X = 8;

    private int direccioX; // -1 izquierda, 0 quieto, 1 derecha
    private int vides;
    private int ticksInvulnerable;
    private int ticksDispar;

    /**
     * Crea al heroe en la posicion inicial sobre el suelo con el numero de vidas indicado.
     *
     * @param x             coordenada horizontal inicial
     * @param y             coordenada vertical inicial
     * @param videsInicials cantidad inicial de vidas del heroe
     */
    public GimberBoy(int x, int y, int videsInicials) {
        super(x, y, AMPLE, ALT, "GIMBERBOY", new MovimentTeclat(VELOCITAT_X));
        this.vides = videsInicials;
        this.direccioX = 0;
        this.ticksInvulnerable = 0;
        this.ticksDispar = 0;
    }

    /**
     * Devuelve la direccion horizontal actual ({@code -1} izquierda, {@code 0} quieto, {@code +1} derecha).
     *
     * @return sentido horizontal del heroe
     */
    public int getDireccioX() {
        return direccioX;
    }

    /**
     * Fija la direccion horizontal del heroe a partir del teclado.
     *
     * @param direccioX direccion horizontal ({@code -1}, {@code 0} o {@code +1})
     */
    public void setDireccioX(int direccioX) {
        this.direccioX = direccioX;
    }

    /**
     * Devuelve las vidas restantes del heroe.
     *
     * @return numero de vidas disponibles
     */
    public int getVides() {
        return vides;
    }

    /**
     * Indica si el heroe esta en periodo de invulnerabilidad tras un golpe.
     *
     * @return {@code true} si todavia quedan ticks de invulnerabilidad
     */
    public boolean isInvulnerable() {
        return ticksInvulnerable > 0;
    }

    /**
     * Activa un periodo temporal de invulnerabilidad medido en fotogramas.
     *
     * @param ticks duracion de la invulnerabilidad en fotogramas
     */
    public void activarInvulnerabilitat(int ticks) {
        this.ticksInvulnerable = ticks;
    }

    /**
     * Activa temporalmente la animacion de disparo ({@code GIMBERBOY_FIRE}) durante
     * el numero de fotogramas indicado.
     *
     * @param ticks duracion de la animacion de disparo en fotogramas
     */
    public void activarAnimacioDispar(int ticks) {
        this.ticksDispar = ticks;
        setClauImatge("GIMBERBOY_FIRE");
    }

    /**
     * Resta una vida al heroe si no esta invulnerable y activa el tiempo de proteccion.
     *
     * @param ticksInvulnerabilitat fotogramas de invulnerabilidad tras perder la vida
     */
    public void perdreVida(int ticksInvulnerabilitat) {
        if (ticksInvulnerable > 0 || vides <= 0) {
            return;
        }
        vides--;
        ticksInvulnerable = ticksInvulnerabilitat;
        setClauImatge("GIMBERBOY_DEAD");
    }

    @Override
    public void animar() {
        if (!isViu()) {
            return;
        }
        if (ticksInvulnerable > 0) {
            ticksInvulnerable--;
        }
        if (ticksDispar > 0) {
            ticksDispar--;
        }
        super.animar();

        if (vides <= 0 || ticksInvulnerable > 40) {
            setClauImatge("GIMBERBOY_DEAD");
        } else if (ticksDispar > 0) {
            setClauImatge("GIMBERBOY_FIRE");
        } else if (direccioX != 0) {
            setClauImatge("GIMBERBOY_RUN");
        } else {
            setClauImatge("GIMBERBOY");
        }
    }
}
