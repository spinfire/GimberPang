package sprites;

/**
 * Alimento bonus que cae verticalmente hasta detenerse en el suelo mediante
 * {@link CaidaConParada}. Al ser recogido por {@link GimberBoy}, suma puntos
 * y provoca el cambio de estrategia en caliente de las naves activas.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class Alimento extends SpriteAnimat {

    /** Anchura del alimento en pixeles. */
    public static final int AMPLE = 28;
    /** Altura del alimento en pixeles. */
    public static final int ALT = 28;
    /** Velocidad de caida vertical en pixeles por fotograma. */
    public static final int VELOCITAT_Y = 5;

    /**
     * Crea un alimento bonus en la posicion inicial indicada.
     *
     * @param x coordenada horizontal inicial
     * @param y coordenada vertical inicial
     */
    public Alimento(int x, int y) {
        super(x, y, AMPLE, ALT, "ALIMENT", new CaidaConParada(VELOCITAT_Y));
    }
}
