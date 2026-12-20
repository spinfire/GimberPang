package sprites;

/**
 * Estrategia concreta (Strategy) para sprites sin movimiento (Fondo, Marcador).
 */
public class MovimentEstatic implements EstrategiaMoviment {

    @Override
    public void moure(Sprite s) {
        // Sin movimiento
    }
}
