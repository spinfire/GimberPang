package vista;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import controlador.ControladorDeJoc;
import controlador.GestorDeDibuix;
import model.ListModelDeJoc;
import model.Observador;

/**
 * La zona de juego (capa VISTA de MVC): el panel donde se dibuja todo.
 * La vista NUNCA modifica el estado: solo pide al modelo que se pinte
 * y refleja su estado en los botones del HUD.
 */
public class ZonaDeJoc extends JPanel implements Observador {

    private static final long serialVersionUID = 1L;

    /** Dimensiones de la escena en pixeles (usadlas desde los sprites). */
    public static final int ANCHO = 800;
    public static final int ALTO = 600;
    public static final int ALT_HUD = 36;
    public static final int SUELO = ALTO - 40;

    private final JButton btnPausa;
    private final JButton btnReiniciar;

    private Thread jocThread;

    public ZonaDeJoc() {
        setDoubleBuffered(true);
        setFocusable(true);
        setLayout(new FlowLayout(FlowLayout.RIGHT, 8, 4));

        // Botones del HUD sin robo de foco para no interferir con el teclado
        btnPausa = new JButton("Pausa");
        btnPausa.setFocusable(false);
        btnPausa.setPreferredSize(new Dimension(98, 28));
        btnPausa.setEnabled(false);

        btnReiniciar = new JButton("Jugar");
        btnReiniciar.setFocusable(false);
        btnReiniciar.setPreferredSize(new Dimension(104, 28));

        add(btnPausa);
        add(btnReiniciar);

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

        // Suscripcion al modelo como Observador
        ListModelDeJoc.getInstancia().suscriure(this);
    }

    public JButton getBtnPausa() {
        return btnPausa;
    }

    public JButton getBtnReiniciar() {
        return btnReiniciar;
    }

    @Override
    public void actualizar() {
        ListModelDeJoc.EstatJoc estat = ListModelDeJoc.getInstancia().getEstat();
        SwingUtilities.invokeLater(() -> {
            if (estat == ListModelDeJoc.EstatJoc.INICI) {
                btnPausa.setText("Pausa");
                btnPausa.setEnabled(false);
                btnReiniciar.setText("Jugar");
            } else if (estat == ListModelDeJoc.EstatJoc.PAUSAT) {
                btnPausa.setText("Reanudar");
                btnPausa.setEnabled(true);
                btnReiniciar.setText("Reiniciar");
            } else if (estat == ListModelDeJoc.EstatJoc.GAME_OVER) {
                btnPausa.setText("Pausa");
                btnPausa.setEnabled(false);
                btnReiniciar.setText("Try Again");
            } else {
                btnPausa.setText("Pausa");
                btnPausa.setEnabled(true);
                btnReiniciar.setText("Reiniciar");
            }
        });
        repaint();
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
}
