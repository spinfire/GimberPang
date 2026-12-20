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
 * [Partes B, C, E y F] El Modelo del juego (Singleton).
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

    public static synchronized ListModelDeJoc getInstancia() {
        if (instancia == null) {
            instancia = new ListModelDeJoc();
        }
        return instancia;
    }

    /** Estados posibles del ciclo de vida de la partida. */
    public enum EstatJoc {
        INICI,
        JUGANT,
        PAUSAT,
        GAME_OVER
    }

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
    private SpriteFactory factory;

    // ---- Soporte Observer propio ----
    public void suscriure(Observador obs) {
        if (obs != null && !observadors.contains(obs)) {
            observadors.add(obs);
        }
    }

    public void notificar() {
        List<Observador> copia = new ArrayList<>(observadors);
        for (Observador obs : copia) {
            obs.actualizar();
        }
    }

    public int getPunts() {
        return punts;
    }

    public int getVides() {
        return vides;
    }

    public int getNivell() {
        return nivell;
    }

    public EstatJoc getEstat() {
        return estat;
    }

    public boolean isEnInici() {
        return estat == EstatJoc.INICI;
    }

    public boolean isPausat() {
        return estat == EstatJoc.PAUSAT;
    }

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
        for (Sprite s : vEntes) {
            if (s instanceof Esfera && s.isViu()) {
                return true;
            }
        }
        return false;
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
        afegirElement(new EsferaL(120, ZonaDeJoc.ALT_HUD + 20, EsferaL.VELOCITAT));
        afegirElement(new EsferaR(540, ZonaDeJoc.ALT_HUD + 60, -EsferaR.VELOCITAT));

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

        if (factory != null) {
            if (ticks % 300 == 0) {
                afegirElement(factory.crear(SpriteFactory.NAU, 0, ZonaDeJoc.ALT_HUD + 16));
            }
            if (ticks % 360 == 0) {
                int maxX = Math.max(1, ZonaDeJoc.ANCHO - Alimento.AMPLE);
                int xAleatori = random.nextInt(maxX);
                afegirElement(factory.crear(SpriteFactory.ALIMENT, xAleatori, ZonaDeJoc.ALT_HUD + 10));
            }
        }

        List<Sprite> snapshot = new ArrayList<>(vEntes);
        for (Sprite s : snapshot) {
            s.animar();
        }

        vEntes.removeIf(s -> !s.isViu() && !(s instanceof Fondo) && !(s instanceof Marcador));

        gestorColisions();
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
                            heroi.matar();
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
            llançarOleada(nivell);
        }
    }
}
