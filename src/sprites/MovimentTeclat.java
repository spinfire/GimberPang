package sprites;

import vista.ZonaDeJoc;

public class MovimentTeclat implements EstrategiaMoviment {
    // -1 izquierda, 0 sin moverse, +1 derecha
    private int direccio = 0;
    private static final int VELOCITAT = 8;

    public void setDireccio(int direccio) {

        this.direccio = direccio;
    }

    public int getDireccio() {
        return direccio;
    }

    @Override
    public void moure(Sprite s){
        int novaX = s.getX() + (direccio * VELOCITAT);
        if (novaX <0){
            novaX = 0;
        }else if (novaX > ZonaDeJoc.ANCHO - s.getAmple()){
            novaX = ZonaDeJoc.ANCHO -s.getAmple();
        }
        s.setX(novaX);
    }



}
