package sprites;

/**
 * Clase intermedia abstracta para los sprites animados del juego.
 */
public abstract class SpriteAnimat extends Sprite {

    protected SpriteAnimat(int x, int y, int ample, int alt, String clauImatge, EstrategiaMoviment estrategia) {
        super(x, y, ample, alt, clauImatge, estrategia);
    }
}
