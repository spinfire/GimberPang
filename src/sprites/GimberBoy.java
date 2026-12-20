package sprites;

import vista.ZonaDeJoc;

public class GimberBoy extends Sprite {
    private int vides;
    private int ticksInvulnerable;
    private int ticksDisparant;

    public GimberBoy(int x, int ample, int alt) {
        // Siempre pegado al suelo (ALTO - alt) y con la clave "GIMBERBOY"
        super(x, ZonaDeJoc.ALTO - alt, ample, alt, "GIMBERBOY", new MovimentTeclat());
        this.vides = 3; // Entre 3 y 5 vidas según el enunciado
        this.ticksInvulnerable = 0;
        this.ticksDisparant = 0;
    }

    public void activarAnimacioDispar() {
        this.ticksDisparant = 10; // Muestra la forma por 10 frames
    }

    @Override
    public void animar() {
        super.animar(); // Mueve al personaje usando MovimentTeclat

        if (ticksInvulnerable > 0) {
            ticksInvulnerable--;
        }

        // Actualizar imagen según el estado del personaje
        if (!viu) {
            this.clauImatge = "GIMBERBOY_DEAD";
        }else if (ticksDisparant > 0) {
            ticksDisparant--;
            this.clauImatge = "GIMBERBOY_FIRE";
        } else if (estrategia instanceof MovimentTeclat && ((MovimentTeclat) estrategia).getDireccio() != 0) {
            this.clauImatge = "GIMBERBOY_RUN";
        } else {
            this.clauImatge = "GIMBERBOY";
        }
    }

    @Override
    public boolean esAnimat() {
        return true;
    }

    public void setDireccio(int dir) {
        if (estrategia instanceof MovimentTeclat) {
            ((MovimentTeclat) estrategia).setDireccio(dir);
        }
    }

    public void perdreVida() {
        if (ticksInvulnerable == 0 && vides > 0) {
            vides--;
            ticksInvulnerable = 90; // 1.5 segundos de inmunidad a 60 FPS
            if (vides <= 0) {
                setViu(false);
            }
        }
    }

    public int getVides() {
        return vides;
    }
}