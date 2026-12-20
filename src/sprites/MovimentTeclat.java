package sprites;

import vista.ZonaDeJoc;

/**
 * Estrategia concreta (Strategy) de desplazamiento horizontal por teclado
 * manteniendo al heroe siempre pegado al suelo y dentro de los bordes.
 */
public class MovimentTeclat implements EstrategiaMoviment {

    private final int velocitatX;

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
