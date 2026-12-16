package vista;

import java.awt.AWTEvent;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

/**
 * Infraestructura DADA (no modificar): la ventana principal del juego.
 * Construye la vista y arranca la partida.
 */
public class VistaDeJoc extends JFrame {

    private static final long serialVersionUID = 1L;

    private ZonaDeJoc panelZonaJoc;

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

    /** Arranca el juego delegando en la zona. */
    public void iniciarJoc() {
        panelZonaJoc.jugar();
    }

    /** Cierre limpio de la aplicacion al cerrar la ventana. */
    @Override
    protected void processWindowEvent(WindowEvent e) {
        super.processWindowEvent(e);
        if (e.getID() == WindowEvent.WINDOW_CLOSING) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        System.out.println("Arrancando GimberPang...");
        new VistaDeJoc();
    }
}
