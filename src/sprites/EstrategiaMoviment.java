package sprites;

/**
 * Interfaz del patron Strategy que encapsula el algoritmo de movimiento de un {@link Sprite}.
 * Permite reutilizar movimientos entre sprites distintos e intercambiarlos en tiempo de ejecucion.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public interface EstrategiaMoviment {

    /**
     * Actualiza la posicion (y estado si procede) del sprite en un fotograma.
     *
     * @param s sprite sobre el que se aplica el movimiento
     */
    void moure(Sprite s);
}
