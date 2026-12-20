package model;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import sprites.Alimento;
import sprites.Arpon;
import sprites.CaidaConParada;
import sprites.Esfera;
import sprites.EsferaL;
import sprites.EsferaR;
import sprites.Fondo;
import sprites.GimberBoy;
import sprites.Marcador;
import sprites.NaveEspacial;
import sprites.Sprite;
import vista.ZonaDeJoc;

/**
 * Implementacion principal del Modelo del juego (capa M de MVC).
 * Aplica los patrones Singleton (instancia unica global), Observer propio
 * (notificacion a las vistas suscritas) y Factory Method (creacion de sprites
 * dinamicos mediante {@link SpriteFactory}).
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class ListModelDeJoc implements IModelDeJoc {

    // ---- Singleton ----
    private static ListModelDeJoc instancia = null;

    private ListModelDeJoc() {
        this.vEntes = new ArrayList<>();
        this.observadors = new ArrayList<>();
        this.random = new Random();
        this.factory = new SpriteFactory();
    }

    /**
     * Devuelve la unica instancia global del modelo del juego (patron Singleton).
     * <p>Se declara {@code synchronized} para que el Singleton sea seguro frente a hilos
     * (thread-safe) por tres motivos:</p>
     * <ol>
     *   <li>En GimberPang hay al menos dos hilos accediendo al modelo a la vez:
     *       el hilo de Swing (EDT), que construye {@link ZonaDeJoc}, ejecuta {@code paintComponent}
     *       y procesa teclado/botones, y el hilo del juego ({@code joc-thread}), que ejecuta
     *       el bucle de animacion a ~60 FPS.</li>
     *   <li>Sin {@code synchronized}, si ambos hilos llaman a {@code getInstancia()} a la vez
     *       cuando {@code instancia == null}, los dos podrian entrar en el {@code if} y crear
     *       dos modelos distintos (condicion de carrera), rompiendo el Singleton.</li>
     *   <li>Con {@code synchronized}, solo un hilo puede comprobar e instanciar {@code instancia}
     *       en cada momento, garantizando la integridad de una unica instancia global.</li>
     * </ol>
     *
     * @return instancia unica de {@code ListModelDeJoc}
     */
    public static synchronized ListModelDeJoc getInstancia() {
        if (instancia == null) {
            instancia = new ListModelDeJoc();
        }
        return instancia;
    }

    /** Estados posibles del ciclo de vida de la partida. */
    public enum EstatJoc {
        /** Pantalla inicial con instrucciones a la espera de empezar. */
        INICI,
        /** Partida activa en curso. */
        JUGANT,
        /** Partida congelada temporalmente por el jugador. */
        PAUSAT,
        /** Fin de partida tras agotar todas las vidas. */
        GAME_OVER
    }

    /** Intervalo en ticks para la generacion periodica de {@link NaveEspacial}. */
    public static final int TICKS_NAU = 25;
    /** Intervalo en ticks para la generacion periodica de {@link Alimento}. */
    public static final int TICKS_ALIMENT = 30;
    /**
     * Intervalo en ticks para la generacion periodica de una pareja de esferas de refuerzo
     * ({@code 1 EsferaL + 1 EsferaR} cada 300 ticks, ~5 s a 60 FPS), segun la Parte B3 y E1
     * del enunciado. No repite toda la oleada del nivel, sino que añade refuerzos mientras
     * el jugador no vacie la pantalla (limitado por {@code MAX_ESFERES} para mantener la jugabilidad).
     */
    public static final int TICKS_ESFERES = 300;

    private static final int MAX_NAUS = 1;
    private static final int MAX_ALIMENTS = 2;
    private static final int MAX_ESFERES = 8;

    // ---- Estado del juego ----
    private final List<Sprite> vEntes;
    private final List<Observador> observadors;
    private final Random random;

    private int ticks;
    private int punts;
    private int vides;
    private int nivell;
    private EstatJoc estat = EstatJoc.INICI;

    private boolean esquerraPremuda;
    private boolean dretaPremuda;

    private GimberBoy heroi;
    private Marcador marcador;
    private final SpriteFactory factory;

    // ---- Soporte Observer propio ----

    /**
     * Registra un observador para recibir notificaciones cuando cambie el modelo.
     *
     * @param obs observador a suscribir
     */
    public void suscriure(Observador obs) {
        if (obs != null && !observadors.contains(obs)) {
            observadors.add(obs);
        }
    }

    /** Notifica a todos los observadores suscritos que el estado del modelo ha cambiado. */
    public void notificar() {
        List<Observador> copia = new ArrayList<>(observadors);
        for (Observador obs : copia) {
            obs.actualizar();
        }
    }

    /**
     * Devuelve la puntuacion acumulada en la partida actual.
     *
     * @return puntos actuales del jugador
     */
    public int getPunts() {
        return punts;
    }

    /**
     * Devuelve las vidas restantes del heroe.
     *
     * @return numero de vidas actuales
     */
    public int getVides() {
        return vides;
    }

    /**
     * Devuelve el nivel (oleada) actual de la partida.
     *
     * @return nivel en curso
     */
    public int getNivell() {
        return nivell;
    }

    /**
     * Devuelve el estado actual del ciclo de vida de la partida.
     *
     * @return estado de juego ({@link EstatJoc})
     */
    public EstatJoc getEstat() {
        return estat;
    }

    /**
     * Indica si la partida esta en la pantalla inicial de instrucciones.
     *
     * @return {@code true} si el estado es {@link EstatJoc#INICI}
     */
    public boolean isEnInici() {
        return estat == EstatJoc.INICI;
    }

    /**
     * Indica si la partida se encuentra pausada.
     *
     * @return {@code true} si el estado es {@link EstatJoc#PAUSAT}
     */
    public boolean isPausat() {
        return estat == EstatJoc.PAUSAT;
    }

    /**
     * Indica si la partida ha terminado por falta de vidas.
     *
     * @return {@code true} si el estado es {@link EstatJoc#GAME_OVER}
     */
    public boolean isGameOver() {
        return estat == EstatJoc.GAME_OVER;
    }

    private void actualitzarDireccioHeroi() {
        if (heroi == null) {
            return;
        }
        int dir = 0;
        if (esquerraPremuda) {
            dir -= 1;
        }
        if (dretaPremuda) {
            dir += 1;
        }
        heroi.setDireccioX(dir);
    }

    private boolean hiHaArpoActiu() {
        for (Sprite s : vEntes) {
            if (s instanceof Arpon && s.isViu()) {
                return true;
            }
        }
        return false;
    }

    private boolean quedenEsferes() {
        return comptarInstancies(Esfera.class) > 0;
    }

    private int comptarInstancies(Class<? extends Sprite> tipus) {
        int total = 0;
        for (Sprite s : vEntes) {
            if (tipus.isInstance(s) && s.isViu()) {
                total++;
            }
        }
        return total;
    }

    /**
     * Genera dinamicamente via {@link SpriteFactory} las entidades periodicas de la Parte B3:
     * {@link NaveEspacial} cada {@link #TICKS_NAU}, {@link Alimento} cada {@link #TICKS_ALIMENT}
     * en {@code x} aleatoria, y una pareja de esferas de refuerzo ({@code 1 EsferaL + 1 EsferaR})
     * cada {@link #TICKS_ESFERES} ticks si no se supera el tope simultaneo en pantalla.
     */
    private void gestionarGeneracionsPerTicks() {
        if (ticks % TICKS_NAU == 0 && comptarInstancies(NaveEspacial.class) < MAX_NAUS) {
            afegirElement(factory.crear(SpriteFactory.NAU, 0, ZonaDeJoc.ALT_HUD + 16));
        }
        if (ticks % TICKS_ALIMENT == 0 && comptarInstancies(Alimento.class) < MAX_ALIMENTS) {
            int maxX = Math.max(1, ZonaDeJoc.ANCHO - Alimento.AMPLE);
            int xAleatori = random.nextInt(maxX);
            afegirElement(factory.crear(SpriteFactory.ALIMENT, xAleatori, ZonaDeJoc.ALT_HUD + 10));
        }
        if (ticks % TICKS_ESFERES == 0 && comptarInstancies(Esfera.class) < MAX_ESFERES) {
            int xEsquerra = 80 + random.nextInt(Math.max(1, ZonaDeJoc.ANCHO / 2 - 140));
            int xDreta = ZonaDeJoc.ANCHO / 2 + random.nextInt(Math.max(1, ZonaDeJoc.ANCHO / 2 - 120));
            afegirElement(factory.crear(SpriteFactory.ESFERA_L, xEsquerra, ZonaDeJoc.ALT_HUD + 20, EsferaL.VELOCITAT, 0));
            afegirElement(factory.crear(SpriteFactory.ESFERA_R, xDreta, ZonaDeJoc.ALT_HUD + 40, -EsferaR.VELOCITAT, 0));
        }
    }

    private void llançarOleada(int quantitatEsferesGrans) {
        int separacio = ZonaDeJoc.ANCHO / (quantitatEsferesGrans + 1);
        for (int i = 1; i <= quantitatEsferesGrans; i++) {
            int x = Math.max(0, Math.min(ZonaDeJoc.ANCHO - EsferaL.DIAMETRE, i * separacio - EsferaL.DIAMETRE / 2));
            int dir = (i % 2 == 0) ? -EsferaL.VELOCITAT : EsferaL.VELOCITAT;
            afegirElement(factory.crear(SpriteFactory.ESFERA_L, x, ZonaDeJoc.ALT_HUD + 20, dir, 0));
        }
    }

    private void prepararEscena(EstatJoc estatInicial) {
        vEntes.clear();
        ticks = 0;
        punts = 0;
        vides = 3;
        nivell = 1;
        estat = estatInicial;
        esquerraPremuda = false;
        dretaPremuda = false;

        Fondo fons = new Fondo(null);
        marcador = new Marcador();
        heroi = new GimberBoy(
                ZonaDeJoc.ANCHO / 2 - GimberBoy.AMPLE / 2,
                ZonaDeJoc.SUELO - GimberBoy.ALT,
                vides
        );

        // Orden obligatorio: [0] Fons, [1] Marcador, [2] GimberBoy; despues 1 EsferaL y 1 EsferaR
        afegirElement(fons);
        afegirElement(marcador);
        afegirElement(heroi);
        afegirElement(factory.crear(SpriteFactory.ESFERA_L, 120, ZonaDeJoc.ALT_HUD + 20, EsferaL.VELOCITAT, 0));
        afegirElement(factory.crear(SpriteFactory.ESFERA_R, 540, ZonaDeJoc.ALT_HUD + 60, -EsferaR.VELOCITAT, 0));

        notificar();
    }

    @Override
    public void iniciarJoc() {
        prepararEscena(EstatJoc.INICI);
    }

    @Override
    public void comencarPartida() {
        if (estat == EstatJoc.INICI) {
            estat = EstatJoc.JUGANT;
            notificar();
        }
    }

    @Override
    public void alternarPausa() {
        if (estat == EstatJoc.JUGANT) {
            estat = EstatJoc.PAUSAT;
            esquerraPremuda = false;
            dretaPremuda = false;
            actualitzarDireccioHeroi();
            notificar();
        } else if (estat == EstatJoc.PAUSAT) {
            estat = EstatJoc.JUGANT;
            notificar();
        }
    }

    @Override
    public void reiniciarJoc() {
        prepararEscena(EstatJoc.JUGANT);
    }

    @Override
    public void animarJoc() {
        if (estat != EstatJoc.JUGANT) {
            return;
        }

        ticks++;

        // 1) Animar todos los sprites (polimorfismo + Strategy)
        List<Sprite> snapshot = new ArrayList<>(vEntes);
        for (Sprite s : snapshot) {
            s.animar();
        }

        // 2) Retirar sprites muertos (nunca Fondo ni Marcador)
        vEntes.removeIf(s -> !s.isViu() && !(s instanceof Fondo) && !(s instanceof Marcador));

        // 3) Generaciones periodicas por ticks (Parte B3 + Factory Method)
        gestionarGeneracionsPerTicks();

        // 4) Resolver colisiones y oleadas (Parte F)
        gestorColisions();

        // 5) Notificar a los observadores (Parte C)
        notificar();
    }

    @Override
    public void pintarJoc(Graphics2D g) {
        List<Sprite> snapshot = new ArrayList<>(vEntes);
        for (Sprite s : snapshot) {
            s.pintar(g);
        }
        if (marcador != null) {
            marcador.pintarOverlay(g);
        }
    }

    @Override
    public void afegirElement(Sprite s) {
        if (s != null) {
            vEntes.add(s);
        }
    }

    @Override
    public void eliminarElement(Sprite s) {
        vEntes.remove(s);
    }

    @Override
    public Sprite getSprite(int index) {
        if (index < 0 || index >= vEntes.size()) {
            return null;
        }
        return vEntes.get(index);
    }

    @Override
    public int getNombreSprites() {
        return vEntes.size();
    }

    @Override
    public void teclaEsquerra(boolean premuda) {
        this.esquerraPremuda = premuda;
        actualitzarDireccioHeroi();
        notificar();
    }

    @Override
    public void teclaDreta(boolean premuda) {
        this.dretaPremuda = premuda;
        actualitzarDireccioHeroi();
        notificar();
    }

    @Override
    public void disparar() {
        if (estat == EstatJoc.INICI) {
            comencarPartida();
            return;
        }
        if (estat != EstatJoc.JUGANT || heroi == null || !heroi.isViu() || hiHaArpoActiu()) {
            return;
        }
        int xArpo = heroi.getX() + heroi.getAmple() / 2 - Arpon.AMPLE / 2;
        int yArpo = heroi.getY() - Arpon.ALT;
        afegirElement(factory.crear(SpriteFactory.ARPO, xArpo, yArpo));
        heroi.activarAnimacioDispar(10);
        notificar();
    }

    @Override
    public void gestorColisions() {
        if (estat != EstatJoc.JUGANT) {
            return;
        }

        List<Sprite> snapshot = new ArrayList<>(vEntes);
        Arpon arpoActiu = null;
        for (Sprite s : snapshot) {
            if (s instanceof Arpon && s.isViu()) {
                arpoActiu = (Arpon) s;
                break;
            }
        }

        if (arpoActiu != null) {
            for (Sprite e : snapshot) {
                if (e instanceof Esfera && e.isViu() && arpoActiu.colision(e)) {
                    Esfera esfera = (Esfera) e;
                    arpoActiu.matar();
                    esfera.matar();
                    punts += esfera.getPunts();
                    for (Sprite filla : esfera.dividir(factory)) {
                        afegirElement(filla);
                    }
                    break;
                }
            }
        }

        if (heroi != null && heroi.isViu()) {
            for (Sprite e : snapshot) {
                if (!e.isViu()) {
                    continue;
                }
                if (e instanceof Esfera && heroi.colision(e)) {
                    if (!heroi.isInvulnerable()) {
                        heroi.perdreVida(60);
                        vides = heroi.getVides();
                        if (vides <= 0) {
                            estat = EstatJoc.GAME_OVER;
                        }
                    }
                } else if (e instanceof Alimento && heroi.colision(e)) {
                    e.matar();
                    punts += 25;
                    // Parte D2 (Strategy en caliente): al recoger un Alimento,
                    // las NaveEspacial activas pasan a CaidaConParada mediante setter
                    for (Sprite s : snapshot) {
                        if (s instanceof NaveEspacial && s.isViu()) {
                            s.setEstrategia(new CaidaConParada(Alimento.VELOCITAT_Y));
                        }
                    }
                } else if (e instanceof NaveEspacial && heroi.colision(e)) {
                    e.matar();
                    punts += 50;
                }
            }
        }

        if (estat == EstatJoc.JUGANT && !quedenEsferes()) {
            nivell++;
            ticks = 0;
            llançarOleada(nivell);
        }
    }
}
