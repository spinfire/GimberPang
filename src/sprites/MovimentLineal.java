package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (Strategy) de movimiento lineal horizontal (NaveEspacial).
 * El sprite muere al salir por los limites laterales de la escena.
 */
public class MovimentLineal implements EstrategiaMoviment {

    private final int velocitatX;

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
