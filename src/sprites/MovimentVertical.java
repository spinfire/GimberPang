package sprites;

public class MovimentVertical implements EstrategiaMoviment {
    private static final int VELOCITAT = 15;
    @Override
    public void moure(Sprite s) {
        s.setY(s.getY() - VELOCITAT);
        if (s.getY() <= 0) {
            s.setViu(false);
        }
    }

}
