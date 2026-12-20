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
 * Panel principal donde se renderiza la escena del juego (capa Vista de MVC).
 * Implementa {@link Observador} para repintarse automaticamente cuando el modelo
 * cambia, sin almacenar ni modificar nunca el estado de la partida.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class ZonaDeJoc extends JPanel implements Observador {

    private static final long serialVersionUID = 1L;

    /** Anchura total de la escena en pixeles. */
    public static final int ANCHO = 800;
    /** Altura total de la escena en pixeles. */
    public static final int ALTO = 600;
    /** Altura reservada en la parte superior para la barra del marcador (HUD). */
    public static final int ALT_HUD = 36;
    /** Coordenada vertical del suelo donde camina GimberBoy y rebotan las esferas. */
    public static final int SUELO = ALTO - 40;

    /** Boton del HUD para pausar o reanudar la partida. */
    private final JButton btnPausa;
    /** Boton del HUD para iniciar, reiniciar o reintentar la partida. */
    private final JButton btnReiniciar;

    /** Hilo principal que ejecuta el bucle de animacion a ~60 FPS. */
    private transient Thread jocThread;

    /**
     * Inicializa el panel de juego, configura los botones del HUD, precarga las
     * imagenes en {@link GestorDeDibuix} y se suscribe al modelo como observador.
     */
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

    /**
     * Devuelve el boton de pausa/reanudacion del HUD para que el controlador escuche sus eventos.
     *
     * @return boton Swing de pausa
     */
    public JButton getBtnPausa() {
        return btnPausa;
    }

    /**
     * Devuelve el boton de inicio/reinicio/Try Again del HUD para que el controlador escuche sus eventos.
     *
     * @return boton Swing de inicio o reinicio
     */
    public JButton getBtnReiniciar() {
        return btnReiniciar;
    }

    /**
     * Recibe la notificacion del modelo (patron Observer), sincroniza las etiquetas
     * de los botones del HUD con el estado actual y solicita el repintado del panel.
     */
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

    /** Arranca el juego creando el controlador y lanzando su hilo de animacion a ~60 FPS. */
    public synchronized void jugar() {
        if (jocThread != null && jocThread.isAlive()) {
            return; // ya arrancado
        }
        ControladorDeJoc ctrl = new ControladorDeJoc(this);
        requestFocusInWindow();   // el panel necesita el foco del teclado
        jocThread = new Thread(ctrl, "joc-thread");
        jocThread.start();
    }

    /**
     * Dibuja el estado actual del juego delegando por completo el pintado en el modelo.
     *
     * @param g contexto grafico proporcionado por Swing
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        // La vista delega el pintado en el MODELO
        ListModelDeJoc.getInstancia().pintarJoc(g2);
        g2.dispose();
    }
}
