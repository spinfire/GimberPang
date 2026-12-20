package sprites;

/**
 * Interfaz del patron Strategy para encapsular el comportamiento de movimiento
 * de los sprites del juego.
 */
public interface EstrategiaMoviment {

    /**
     * Actualiza la posicion (y estado si procede) del sprite en un fotograma.
     *
     * @param s sprite sobre el que se aplica el movimiento
     */
    void moure(Sprite s);
}
