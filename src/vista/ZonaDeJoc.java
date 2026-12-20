package vista;

import controlador.ControladorDeJoc;
import controlador.GestorDeDibuix;
import model.ListModelDeJoc;
import model.Observador;

import javax.swing.*;
import java.awt.*;

/**
 * La zona de juego (capa VISTA de MVC): el panel donde se dibuja todo.
 * La vista NUNCA modifica el estado: solo pide al modelo que se pinte.
 *
 * TODO [Parte C]: haced que esta clase implemente VUESTRA interfaz
 *   Observador, se suscriba al modelo en el constructor y su
 *   actualizar() llame a repaint(). (NO useis java.util.Observer:
 *   esta deprecado desde Java 9.)
 */
public class ZonaDeJoc extends JPanel implements Observador {

    private static final long serialVersionUID = 1L;

    /** Dimensiones de la escena en pixeles (usadlas desde los sprites). */
    public static final int ANCHO = 800;
    public static final int ALTO = 600;

    private Thread jocThread;

    public ZonaDeJoc() {
        setDoubleBuffered(true);
        setFocusable(true);

        // Registro de imagenes disponibles en recursos/
        GestorDeDibuix gd = GestorDeDibuix.getInstancia();
        gd.afegirImatge("GIMBERBOY", "Buster.png");
        gd.afegirImatge("GIMBERBOY_RUN", "BusterRun.png");
        gd.afegirImatge("GIMBERBOY_FIRE", "BusterFire.png");
        gd.afegirImatge("GIMBERBOY_DEAD", "Dead.png");
        gd.afegirImatge("ARPO", "Arpo.png");
        gd.afegirImatge("ARPO_D", "DArpo.png");
        gd.afegirImatge("ALIMENT", "Aliment.png");
        gd.afegirImatge("ESCUT", "EscutProteccio.png");
        // TODO [Parte A]: anyadid aqui las imagenes que elijais para las
        // esferas, la nave, el fondo y el marcador (o pintad formas con
        // Graphics2D desde el propio sprite: fillOval, drawString...).

        // TODO [Parte C]: suscribirse al modelo como Observador.
        ListModelDeJoc.getInstancia().suscriure(this);
    }

    /** Arranca el juego: crea el Controlador y lanza su hilo. */
    public synchronized void jugar() {
        if (jocThread != null && jocThread.isAlive()) {
            return; // ya arrancado
        }
        ControladorDeJoc ctrl = new ControladorDeJoc(this);
        requestFocusInWindow();   // el panel necesita el foco del teclado
        jocThread = new Thread(ctrl, "joc-thread");
        jocThread.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        // La vista delega el pintado en el MODELO
        ListModelDeJoc.getInstancia().pintarJoc(g2);
        g2.dispose();
    }
    @Override
    public void actualizar() {
        repaint();
    }

}
