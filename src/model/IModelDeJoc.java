package model;

import java.awt.Graphics2D;
import sprites.Sprite;

/**
 * Contrato del Modelo del juego (capa M de MVC).
 * El Controlador y la Vista SOLO hablan con el modelo a traves
 * de esta interfaz.
 */
public interface IModelDeJoc {

    void iniciarJoc();
    void animarJoc();
    void pintarJoc(Graphics2D g);

    void afegirElement(Sprite s);
    void eliminarElement(Sprite s);
    Sprite getSprite(int index);
    int getNombreSprites();

    // Input de TECLADO (lo invoca el Controlador) (Parte B4)
    /** Flecha izquierda / A: pulsada (true) o soltada (false). */
    void teclaEsquerra(boolean premuda);
    /** Flecha derecha / D: pulsada (true) o soltada (false). */
    void teclaDreta(boolean premuda);
    /** ESPACIO: dispara un arpon (solo si no hay otro en pantalla). */
    void disparar();

    // Control de flujo de partida (inicio, pausa, reinicio)
    /** Inicia la partida desde la pantalla de instrucciones. */
    void comencarPartida();
    /** Alterna entre en curso y pausa. */
    void alternarPausa();
    /** Reinicia la partida directamente en juego (Try Again). */
    void reiniciarJoc();

    // Colisiones y gameplay (Parte F)
    void gestorColisions();
}
