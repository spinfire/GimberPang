package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (Strategy) de movimiento vertical ascendente (Arpon).
 * El sprite muere al salir por el techo (debajo del marcador).
 */
public class MovimentVerticalAscendent implements EstrategiaMoviment {

    private final int velocitatY;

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
