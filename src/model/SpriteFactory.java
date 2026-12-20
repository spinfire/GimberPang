package model;

import sprites.Alimento;
import sprites.Arpon;
import sprites.EsferaL;
import sprites.EsferaR;
import sprites.NaveEspacial;
import sprites.Sprite;

/**
 * Fabrica (Factory Method) para crear los sprites dinamicos generados durante la partida.
 */
public class SpriteFactory {

    public static final String ARPO = "ARPO";
    public static final String NAU = "NAU";
    public static final String ALIMENT = "ALIMENT";
    public static final String ESFERA_L = "ESFERA_L";
    public static final String ESFERA_R = "ESFERA_R";

    /**
     * Crea un sprite dinamico del tipo indicado en la posicion (x, y).
     *
     * @param tipo clave del tipo de sprite
     * @param x    coordenada horizontal inicial
     * @param y    coordenada vertical inicial
     * @return instancia del sprite correspondiente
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
     * Crea una esfera dinamica con velocidad horizontal y vertical inicial explicitas
     * (por ejemplo, al dividir una EsferaL o al lanzar una oleada).
     *
     * @param tipo      clave del tipo de esfera (ESFERA_L o ESFERA_R)
     * @param x         coordenada horizontal inicial
     * @param y         coordenada vertical inicial
     * @param vx        velocidad horizontal inicial (con signo de direccion)
     * @param vyInicial velocidad vertical inicial (p. ej. -9 al dividirse)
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
