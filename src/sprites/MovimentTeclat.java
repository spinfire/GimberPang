package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (patron Strategy) de desplazamiento horizontal por teclado
 * para {@link GimberBoy}, manteniendolo siempre pegado al suelo y acotado a los bordes.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class MovimentTeclat implements EstrategiaMoviment {

    private final int velocitatX;

    /**
     * Crea la estrategia de control por teclado con la velocidad horizontal indicada.
     *
     * @param velocitatX desplazamiento horizontal en pixeles por fotograma
     */
    public MovimentTeclat(int velocitatX) {
        this.velocitatX = velocitatX;
    }

    @Override
    public void moure(Sprite s) {
        if (!(s instanceof GimberBoy)) {
            return;
        }
        GimberBoy heroi = (GimberBoy) s;
        int nouX = heroi.getX() + heroi.getDireccioX() * velocitatX;
        if (nouX < 0) {
            nouX = 0;
        }
        if (nouX + heroi.getAmple() > ZonaDeJoc.ANCHO) {
            nouX = ZonaDeJoc.ANCHO - heroi.getAmple();
        }
        heroi.setX(nouX);
        heroi.setY(ZonaDeJoc.SUELO - heroi.getAlt());
    }
}
