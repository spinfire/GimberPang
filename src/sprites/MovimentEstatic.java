package sprites;

/**
 * Estrategia concreta (patron Strategy) para sprites estaticos sin movimiento
 * ({@link Fondo} y {@link Marcador}).
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class MovimentEstatic implements EstrategiaMoviment {

    /** Construye una estrategia de movimiento estatico. */
    public MovimentEstatic() {
    }

    @Override
    public void moure(Sprite s) {
        // Sin movimiento
    }
}
