package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (patron Strategy) de movimiento lineal horizontal para {@link NaveEspacial}.
 * Marca el sprite como muerto al salir por los bordes laterales de la escena.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class MovimentLineal implements EstrategiaMoviment {

    private final int velocitatX;

    /**
     * Crea una estrategia de desplazamiento lineal horizontal.
     *
     * @param velocitatX desplazamiento horizontal en pixeles por fotograma
     */
    public MovimentLineal(int velocitatX) {
        this.velocitatX = velocitatX;
    }

    @Override
    public void moure(Sprite s) {
        s.setX(s.getX() + velocitatX);
        if (s.getX() > ZonaDeJoc.ANCHO || s.getX() + s.getAmple() < 0) {
            s.matar();
        }
    }
}
