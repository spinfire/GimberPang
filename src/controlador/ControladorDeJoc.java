package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import model.ListModelDeJoc;
import vista.ZonaDeJoc;

/**
 * Controlador de la arquitectura MVC: captura los eventos de teclado y los botones
 * del HUD, y ejecuta el bucle principal de actualizacion (~60 FPS).
 * Traduce toda interaccion del usuario en operaciones del modelo; nunca pinta.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class ControladorDeJoc implements KeyListener, ActionListener, Runnable {

    private final ZonaDeJoc zona;

    /**
     * Crea el controlador y lo registra como escuchador de teclado y botones sobre la vista.
     *
     * @param zona panel de juego al que se asocia el controlador
     */
    public ControladorDeJoc(ZonaDeJoc zona) {
        this.zona = zona;
        zona.addKeyListener(this);
        zona.getBtnPausa().addActionListener(this);
        zona.getBtnReiniciar().addActionListener(this);
    }

    /**
     * Inicializa el modelo y ejecuta el bucle principal del juego a ~60 fotogramas por segundo.
     */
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

    /**
     * Traduce las pulsaciones de los botones del HUD (Pausa/Reanudar y Jugar/Reiniciar/Try Again)
     * en llamadas al modelo y devuelve el foco de teclado al panel de juego.
     *
     * @param e evento de accion generado por un boton del HUD
     */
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

    /**
     * Captura la pulsacion de teclas de movimiento, disparo, inicio, pausa y reinicio,
     * delegando siempre la accion en el modelo.
     *
     * @param e evento de teclado al pulsar una tecla
     */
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

    /**
     * Captura la liberacion de las teclas de direccion para detener el desplazamiento del heroe.
     *
     * @param e evento de teclado al soltar una tecla
     */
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

    /**
     * Evento de caracter tipado (no utilizado en los controles del juego).
     *
     * @param e evento de teclado
     */
    @Override
    public void keyTyped(KeyEvent e) {
    }
}
