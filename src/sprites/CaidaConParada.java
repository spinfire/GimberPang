package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (patron Strategy) de caida vertical con parada en el suelo.
 * Utilizada por {@link Alimento} y aplicada en caliente a {@link NaveEspacial} al recoger un alimento.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class CaidaConParada implements EstrategiaMoviment {

    private final int velocitatY;

    /**
     * Crea una estrategia de caida vertical que se detiene al alcanzar el suelo.
     *
     * @param velocitatY velocidad de caida en pixeles por fotograma
     */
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
