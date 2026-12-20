package sprites;

/**
 * Clase intermedia abstracta que agrupa a todos los sprites animados del juego,
 * diferenciandolos de los elementos estaticos no colisionables ({@link Fondo}, {@link Marcador}).
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public abstract class SpriteAnimat extends Sprite {

    /**
     * Inicializa un sprite animado delegando en el constructor de {@link Sprite}.
     *
     * @param x          coordenada horizontal inicial
     * @param y          coordenada vertical inicial
     * @param ample      anchura en pixeles
     * @param alt        altura en pixeles
     * @param clauImatge clave de imagen en {@code GestorDeDibuix}
     * @param estrategia estrategia de movimiento asignada
     */
    protected SpriteAnimat(int x, int y, int ample, int alt, String clauImatge, EstrategiaMoviment estrategia) {
        super(x, y, ample, alt, clauImatge, estrategia);
    }
}
