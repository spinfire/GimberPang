package sprites;

public class Arpon extends Sprite {
    public Arpon(int x, int y) {
        // Ancho 10, alto 40
        super(x, y, 10, 40, "ARPO", new MovimentVertical());
    }

    @Override
    public boolean esAnimat() {
        return true;
    }
}
