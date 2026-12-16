package model;

import java.awt.Color;
import java.awt.Graphics2D;

import sprites.Sprite;
import vista.ZonaDeJoc;

/**
 * [Partes B, E y F] El Modelo del juego.
 *
 * Os damos montada la estructura SINGLETON para que el esqueleto compile
 * y arranque desde el primer dia: constructor privado + getInstancia().
 * En la memoria (Parte B1) debeis explicar como y por que funciona.
 */
public class ListModelDeJoc implements IModelDeJoc {

    // ---- Singleton ----
    private static ListModelDeJoc instancia = null;

    private ListModelDeJoc() {
        // TODO [Parte B2]: inicializar aqui lo que necesite el estado
    }

    public static synchronized ListModelDeJoc getInstancia() {
        if (instancia == null) {
            instancia = new ListModelDeJoc();
        }
        return instancia;
    }

    // ---- Estado del juego ----
    // TODO [Parte B2]: la coleccion polimorfica de sprites.
    //   List vEntes = new ArrayList();   <- variable declarada con la INTERFAZ
    //   (import java.util.List / java.util.ArrayList; usad add, get, size, remove)
    // TODO [Parte B3]: contador de ticks para las generaciones.
    // TODO [Parte F]: puntos y vidas (los consulta el Marcador al pintarse).

    // TODO [Parte C]: soporte Observer PROPIO (NO java.util.Observable,
    //   esta deprecado desde Java 9):
    //   - interfaz Observador { void actualizar(); } en este paquete
    //   - lista de observadores + suscriure(Observador) + notificar()
    //   - notificar() al final de animarJoc() y tras cada cambio relevante

    @Override
    public void iniciarJoc() {
        // TODO [Parte B2]: poblar vEntes.
        //   Orden OBLIGATORIO: [0] Fons, [1] Marcador, [2] GimberBoy;
        //   despues 1 EsferaL y 1 EsferaR.
    }

    @Override
    public void animarJoc() {
        // TODO [Parte B3]:
        //   1) ticks++
        //   2) generaciones: NaveEspacial cada ~300 ticks, Alimento cada
        //      ~360 ticks (x aleatoria) -> via SpriteFactory [Parte E]
        //   3) recorrer vEntes llamando a animar() (polimorfismo)
        //      y retirar los sprites muertos
        //   4) gestorColisions()
        //   5) [Parte C] notificar() a los observadores
    }

    @Override
    public void pintarJoc(Graphics2D g) {
        // TODO [Parte B3]: recorrer vEntes llamando a pintar(g).
        // ---- Pintado provisional del esqueleto (BORRAD al hacer B3) ----
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, ZonaDeJoc.ANCHO, ZonaDeJoc.ALTO);
        g.setColor(Color.ORANGE);
        g.drawString("GimberPang - esqueleto OK. Implementad el Modelo (Parte B).",
                ZonaDeJoc.ANCHO / 2 - 180, ZonaDeJoc.ALTO / 2);
    }

    @Override
    public void afegirElement(Sprite s) {
        // TODO [Parte B2]
    }

    @Override
    public void eliminarElement(Sprite s) {
        // TODO [Parte B2]
    }

    @Override
    public Sprite getSprite(int index) {
        // TODO [Parte B2]
        return null;
    }

    @Override
    public int getNombreSprites() {
        // TODO [Parte B2]
        return 0;
    }

    @Override
    public void teclaEsquerra(boolean premuda) {
        // TODO [Parte B4]: guardar el estado de la tecla y traducirlo a la
        //   direccion del heroe (-1 / 0 / +1).
    }

    @Override
    public void teclaDreta(boolean premuda) {
        // TODO [Parte B4]: idem, hacia la derecha.
    }

    @Override
    public void disparar() {
        // TODO [Parte B4]: disparar un Arpon desde la posicion del heroe
        //   (crearlo via SpriteFactory en la Parte E).
        // TODO [Parte F]: regla Pang: solo UN arpon en pantalla a la vez.
    }

    @Override
    public void gestorColisions() {
        // TODO [Parte F]: Arpon vs Esfera / Esfera vs GimberBoy /
        //   GimberBoy vs Alimento. Fin de partida con 0 vidas.
        // TODO [Parte F]: DIVISION (mecanica Pang): al destruir una EsferaL,
        //   crear DOS EsferaR en su posicion con direcciones opuestas.
        // TODO [Parte F]: oleadas: sin esferas en pantalla -> nivel+1 y
        //   lanzar nueva oleada con 'nivel' esferas grandes.
    }
}
