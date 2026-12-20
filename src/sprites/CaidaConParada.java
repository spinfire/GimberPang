package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (Strategy) de caida vertical con parada en el suelo
 * (Alimento, y aplicable en caliente a NaveEspacial al recoger un alimento).
 */
public class CaidaConParada implements EstrategiaMoviment {

    private final int velocitatY;

    public CaidaConParada(int velocitatY) {
        this.velocitatY = velocitatY;
    }

    @Override
    public void moure(Sprite s) {
        int nouY = s.getY() + velocitatY;
        if (nouY + s.getAlt() >= ZonaDeJoc.SUELO) {
            nouY = ZonaDeJoc.SUELO - s.getAlt();
        }
        s.setY(nouY);
    }
}
