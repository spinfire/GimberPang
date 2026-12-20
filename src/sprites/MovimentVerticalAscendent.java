package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (patron Strategy) de movimiento vertical ascendente para {@link Arpon}.
 * Marca el sprite como muerto al salir por el techo (debajo del marcador).
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class MovimentVerticalAscendent implements EstrategiaMoviment {

    private final int velocitatY;

    /**
     * Crea la estrategia ascendente con la velocidad vertical indicada.
     *
     * @param velocitatY desplazamiento vertical hacia arriba en pixeles por fotograma
     */
    public MovimentVerticalAscendent(int velocitatY) {
        this.velocitatY = velocitatY;
    }

    @Override
    public void moure(Sprite s) {
        s.setY(s.getY() - velocitatY);
        if (s.getY() + s.getAlt() < ZonaDeJoc.ALT_HUD) {
            s.matar();
        }
    }
}
