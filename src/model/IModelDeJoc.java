package model;

import java.awt.Graphics2D;

import sprites.Sprite;

/**
 * Contrato del Modelo del juego (capa M de MVC).
 * Define todas las operaciones de estado, animacion, pintado, entrada de usuario
 * y colisiones mediante las cuales el Controlador y la Vista se comunican con el modelo.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public interface IModelDeJoc {

    /** Inicializa el estado de la partida y puebla la escena en estado inicial. */
    void iniciarJoc();

    /** Ejecuta un fotograma de logica del juego (~60 FPS): animacion, limpieza, ticks y colisiones. */
    void animarJoc();

    /**
     * Dibuja todos los sprites activos del modelo sobre el contexto grafico recibido.
     *
     * @param g contexto grafico proporcionado por la vista
     */
    void pintarJoc(Graphics2D g);

    /**
     * Anyade un sprite a la coleccion polimorfica de entidades de la partida.
     *
     * @param s sprite a incorporar al modelo
     */
    void afegirElement(Sprite s);

    /**
     * Elimina un sprite concreto de la coleccion de entidades de la partida.
     *
     * @param s sprite a retirar del modelo
     */
    void eliminarElement(Sprite s);

    /**
     * Devuelve el sprite almacenado en la posicion indicada de la coleccion.
     *
     * @param index indice dentro de la lista de sprites
     * @return sprite en esa posicion, o {@code null} si el indice esta fuera de rango
     */
    Sprite getSprite(int index);

    /**
     * Devuelve el numero total de sprites presentes actualmente en el modelo.
     *
     * @return cantidad de sprites en la escena
     */
    int getNombreSprites();

    /**
     * Registra el estado de la tecla de desplazamiento a la izquierda (Flecha izquierda / A).
     *
     * @param premuda {@code true} si la tecla esta pulsada; {@code false} al soltarla
     */
    void teclaEsquerra(boolean premuda);

    /**
     * Registra el estado de la tecla de desplazamiento a la derecha (Flecha derecha / D).
     *
     * @param premuda {@code true} si la tecla esta pulsada; {@code false} al soltarla
     */
    void teclaDreta(boolean premuda);

    /** Dispara un arpon desde la posicion del heroe si no existe otro activo en pantalla. */
    void disparar();

    /** Inicia la partida activa saliendo de la pantalla de instrucciones iniciales. */
    void comencarPartida();

    /** Alterna la partida entre los estados en curso y en pausa. */
    void alternarPausa();

    /** Reinicia todos los contadores y entidades de la escena empezando directamente a jugar. */
    void reiniciarJoc();

    /** Resuelve todas las colisiones entre sprites, divisiones de esferas, oleadas y fin de partida. */
    void gestorColisions();
}
