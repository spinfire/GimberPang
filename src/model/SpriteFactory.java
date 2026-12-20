package model;

import sprites.Alimento;
import sprites.Arpon;
import sprites.EsferaL;
import sprites.EsferaR;
import sprites.NaveEspacial;
import sprites.Sprite;

/**
 * Fabrica (patron Factory Method) que centraliza la instanciacion de todos los sprites
 * dinamicos generados durante la partida (arpones, naves, alimentos y esferas).
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class SpriteFactory {

    /** Clave de fabrica para crear un {@link Arpon}. */
    public static final String ARPO = "ARPO";
    /** Clave de fabrica para crear una {@link NaveEspacial}. */
    public static final String NAU = "NAU";
    /** Clave de fabrica para crear un {@link Alimento}. */
    public static final String ALIMENT = "ALIMENT";
    /** Clave de fabrica para crear una {@link EsferaL}. */
    public static final String ESFERA_L = "ESFERA_L";
    /** Clave de fabrica para crear una {@link EsferaR}. */
    public static final String ESFERA_R = "ESFERA_R";

    /** Construye una instancia de la fabrica de sprites dinamicos. */
    public SpriteFactory() {
    }

    /**
     * Crea un sprite dinamico del tipo indicado en la posicion {@code (x, y)}.
     *
     * @param tipo clave del tipo de sprite (constantes de {@code SpriteFactory})
     * @param x    coordenada horizontal inicial
     * @param y    coordenada vertical inicial
     * @return instancia del sprite correspondiente
     * @throws IllegalArgumentException si el tipo es nulo o desconocido
     */
    public Sprite crear(String tipo, int x, int y) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de sprite nulo");
        }
        return switch (tipo) {
            case ARPO -> new Arpon(x, y);
            case NAU -> new NaveEspacial(x, y);
            case ALIMENT -> new Alimento(x, y);
            case ESFERA_L -> new EsferaL(x, y, EsferaL.VELOCITAT);
            case ESFERA_R -> new EsferaR(x, y, EsferaR.VELOCITAT);
            default -> throw new IllegalArgumentException("Tipo de sprite desconocido: " + tipo);
        };
    }

    /**
     * Crea una esfera dinamica con velocidad horizontal y vertical inicial explicitas,
     * util al dividir una {@link EsferaL} en dos {@link EsferaR} o al lanzar oleadas.
     *
     * @param tipo      clave del tipo de esfera ({@link #ESFERA_L} o {@link #ESFERA_R})
     * @param x         coordenada horizontal inicial
     * @param y         coordenada vertical inicial
     * @param vx        velocidad horizontal inicial (el signo indica el sentido)
     * @param vyInicial velocidad vertical inicial (por ejemplo, {@code -9} al dividirse)
     * @return instancia de la esfera correspondiente
     */
    public Sprite crear(String tipo, int x, int y, int vx, int vyInicial) {
        if (ESFERA_L.equals(tipo)) {
            return new EsferaL(x, y, vx);
        }
        if (ESFERA_R.equals(tipo)) {
            return new EsferaR(x, y, vx, vyInicial);
        }
        return crear(tipo, x, y);
    }
}
