package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import model.ListModelDeJoc;
import vista.ZonaDeJoc;

/**
 * El Controlador de MVC: captura el TECLADO y los botones del HUD y marca el ritmo
 * del juego (~60 FPS). Traduce el input en operaciones del MODELO; nunca pinta.
 *
 * Controles: flechas izquierda/derecha (o A/D) para mover al heroe,
 * ESPACIO para disparar el arpon, P para pausar, R/ENTER para reiniciar.
 */
public class ControladorDeJoc implements KeyListener, ActionListener, Runnable {

    private final ZonaDeJoc zona;

    public ControladorDeJoc(ZonaDeJoc zona) {
        this.zona = zona;
        zona.addKeyListener(this);
        zona.getBtnPausa().addActionListener(this);
        zona.getBtnReiniciar().addActionListener(this);
    }

    @Override
    public void run() {
        ListModelDeJoc.getInstancia().iniciarJoc();

        try {
            while (true) {
                ListModelDeJoc.getInstancia().animarJoc();
                Thread.sleep(16); // ~60 FPS
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ---- ActionListener: botones del HUD delegados al modelo ----
    @Override
    public void actionPerformed(ActionEvent e) {
        ListModelDeJoc model = ListModelDeJoc.getInstancia();
        if (e.getSource() == zona.getBtnPausa()) {
            model.alternarPausa();
        } else if (e.getSource() == zona.getBtnReiniciar()) {
            if (model.isEnInici()) {
                model.comencarPartida();
            } else {
                model.reiniciarJoc();
            }
        }
        zona.requestFocusInWindow();
    }

    // ---- KeyListener: el input se delega SIEMPRE al modelo ----
    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();
        ListModelDeJoc model = ListModelDeJoc.getInstancia();

        if (tecla == KeyEvent.VK_LEFT || tecla == KeyEvent.VK_A) {
            model.teclaEsquerra(true);
        }
        if (tecla == KeyEvent.VK_RIGHT || tecla == KeyEvent.VK_D) {
            model.teclaDreta(true);
        }
        if (tecla == KeyEvent.VK_SPACE) {
            model.disparar();
        }
        if (tecla == KeyEvent.VK_ENTER) {
            if (model.isEnInici()) {
                model.comencarPartida();
            } else if (model.isGameOver()) {
                model.reiniciarJoc();
            }
        }
        if (tecla == KeyEvent.VK_P || tecla == KeyEvent.VK_ESCAPE) {
            model.alternarPausa();
        }
        if (tecla == KeyEvent.VK_R) {
            model.reiniciarJoc();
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
