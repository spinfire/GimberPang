package vista;

import java.awt.AWTEvent;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

/**
 * Ventana principal de la aplicacion GimberPang (capa Vista de MVC).
 * Actua como contenedor Swing de alto nivel que aloja el panel {@link ZonaDeJoc}
 * y arranca el ciclo de ejecucion del juego.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class VistaDeJoc extends JFrame {

    private static final long serialVersionUID = 1L;

    /** Panel central donde se renderiza la escena del juego. */
    private ZonaDeJoc panelZonaJoc;

    /**
     * Construye la ventana principal, monta el panel de juego e inicia la partida.
     */
    public VistaDeJoc() {
        enableEvents(AWTEvent.WINDOW_EVENT_MASK);
        construirVista();
        iniciarJoc();
    }

    /** Monta la ventana y le anyade la zona de juego. */
    private void construirVista() {
        this.setSize(new Dimension(ZonaDeJoc.ANCHO, ZonaDeJoc.ALTO + 20));
        this.setTitle("GimberPang");
        this.setLayout(new BorderLayout(5, 5));
        panelZonaJoc = new ZonaDeJoc();
        this.getContentPane().add(panelZonaJoc, BorderLayout.CENTER);
        setResizable(false);
        setVisible(true);
    }

    /** Arranca el juego delegando en la zona de juego. */
    public void iniciarJoc() {
        panelZonaJoc.jugar();
    }

    /**
     * Gestiona el cierre limpio de la aplicacion cuando el usuario cierra la ventana.
     *
     * @param e evento de ventana recibido por el marco Swing
     */
    @Override
    protected void processWindowEvent(WindowEvent e) {
        super.processWindowEvent(e);
        if (e.getID() == WindowEvent.WINDOW_CLOSING) {
            System.exit(0);
        }
    }

    /**
     * Punto de entrada principal de la aplicacion GimberPang.
     *
     * @param args argumentos de linea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("Arrancando GimberPang...");
        new VistaDeJoc();
    }
}
