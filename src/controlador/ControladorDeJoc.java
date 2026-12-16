package controlador;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import model.ListModelDeJoc;
import vista.ZonaDeJoc;

/**
 * El Controlador de MVC: captura el TECLADO y marca el ritmo del juego
 * (~60 FPS). Traduce el input en operaciones del MODELO; nunca pinta.
 *
 * Controles: flechas izquierda/derecha (o A/D) para mover al heroe,
 * ESPACIO para disparar el arpon.
 *
 * [Parte C] De momento el bucle fuerza el repintado (PROVISIONAL);
 * vuestro Observer lo sustituira.
 */
public class ControladorDeJoc implements KeyListener, Runnable {

    private final ZonaDeJoc zona;

    public ControladorDeJoc(ZonaDeJoc zona) {
        this.zona = zona;
        zona.addKeyListener(this);
    }

    @Override
    public void run() {
        ListModelDeJoc.getInstancia().iniciarJoc();

        try {
            while (true) {
                ListModelDeJoc.getInstancia().animarJoc();

                // PROVISIONAL [se elimina en la Parte C]: repintado forzado.
                // Cuando implementeis vuestro Observer, la vista se repintara
                // sola al recibir la notificacion del modelo, y esta linea
                // debe DESAPARECER.
                zona.repaint();

                Thread.sleep(16); // ~60 FPS
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ---- KeyListener: el input se delega SIEMPRE al modelo ----
    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_LEFT || tecla == KeyEvent.VK_A) {
            ListModelDeJoc.getInstancia().teclaEsquerra(true);
        }
        if (tecla == KeyEvent.VK_RIGHT || tecla == KeyEvent.VK_D) {
            ListModelDeJoc.getInstancia().teclaDreta(true);
        }
        if (tecla == KeyEvent.VK_SPACE) {
            ListModelDeJoc.getInstancia().disparar();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_LEFT || tecla == KeyEvent.VK_A) {
            ListModelDeJoc.getInstancia().teclaEsquerra(false);
        }
        if (tecla == KeyEvent.VK_RIGHT || tecla == KeyEvent.VK_D) {
            ListModelDeJoc.getInstancia().teclaDreta(false);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
