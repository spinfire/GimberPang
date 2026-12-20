package sprites;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import model.ListModelDeJoc;
import vista.ZonaDeJoc;

/**
 * Marcador superior (HUD) no animado que consulta puntos, vidas y nivel del modelo
 * al pintarse, y dibuja los paneles superpuestos de instrucciones, pausa y Game Over.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class Marcador extends Sprite {

    /** Crea la barra de marcador en la franja superior de la escena con estrategia estatica. */
    public Marcador() {
        super(0, 0, ZonaDeJoc.ANCHO, ZonaDeJoc.ALT_HUD, null, new MovimentEstatic());
    }

    @Override
    public void pintar(Graphics2D g) {
        if (!isViu()) {
            return;
        }
        ListModelDeJoc model = ListModelDeJoc.getInstancia();
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(new Color(20, 20, 30, 220));
        g2.fillRect(getX(), getY(), getAmple(), getAlt());
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 15));
        g2.drawString(
                "PUNTOS: " + model.getPunts()
                        + "   VIDAS: " + model.getVides()
                        + "   NIVEL: " + model.getNivell(),
                16,
                23
        );
        g2.dispose();
    }

    /**
     * Dibuja encima de toda la escena las pantallas de instrucciones iniciales,
     * pausa o Game Over segun el estado del modelo.
     *
     * @param g contexto grafico sobre el que se pinta el panel superpuesto
     */
    public void pintarOverlay(Graphics2D g) {
        ListModelDeJoc model = ListModelDeJoc.getInstancia();
        ListModelDeJoc.EstatJoc estat = model.getEstat();
        if (estat == ListModelDeJoc.EstatJoc.JUGANT) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Fondo semitransparente sobre el area de juego (bajo el marcador)
        g2.setColor(new Color(0, 0, 0, 165));
        g2.fillRect(0, ZonaDeJoc.ALT_HUD, ZonaDeJoc.ANCHO, ZonaDeJoc.ALTO - ZonaDeJoc.ALT_HUD);

        int boxW = 500;
        int boxH = (estat == ListModelDeJoc.EstatJoc.INICI) ? 290 : 210;
        int boxX = (ZonaDeJoc.ANCHO - boxW) / 2;
        int boxY = (ZonaDeJoc.ALTO - boxH) / 2;

        g2.setColor(new Color(26, 28, 42, 235));
        g2.fillRoundRect(boxX, boxY, boxW, boxH, 18, 18);
        g2.setColor(new Color(255, 255, 255, 90));
        g2.drawRoundRect(boxX, boxY, boxW, boxH, 18, 18);

        int centerX = ZonaDeJoc.ANCHO / 2;

        if (estat == ListModelDeJoc.EstatJoc.INICI) {
            g2.setColor(new Color(255, 210, 70));
            g2.setFont(new Font("SansSerif", Font.BOLD, 30));
            drawCentered(g2, "GIMBERPANG", centerX, boxY + 50);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 15));
            drawCentered(g2, "Destruye las esferas antes de que te toquen.", centerX, boxY + 84);

            g2.setFont(new Font("SansSerif", Font.BOLD, 15));
            g2.setColor(new Color(180, 220, 255));
            drawCentered(g2, "CONTROLES", centerX, boxY + 120);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
            drawCentered(g2, "Flechas Izq / Der  o  A / D  :  Mover a GimberBoy", centerX, boxY + 148);
            drawCentered(g2, "ESPACIO  :  Disparar arpon", centerX, boxY + 172);
            drawCentered(g2, "P  o  boton Pausa  :  Pausar / Reanudar", centerX, boxY + 196);
            drawCentered(g2, "R  o  boton Reiniciar  :  Reiniciar partida", centerX, boxY + 220);

            g2.setColor(new Color(120, 240, 140));
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            drawCentered(g2, "Pulsa ENTER o ESPACIO para empezar", centerX, boxY + 262);
        } else if (estat == ListModelDeJoc.EstatJoc.PAUSAT) {
            g2.setColor(new Color(255, 210, 70));
            g2.setFont(new Font("SansSerif", Font.BOLD, 32));
            drawCentered(g2, "PAUSA", centerX, boxY + 70);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 15));
            drawCentered(g2, "Pulsa P o el boton Reanudar para continuar", centerX, boxY + 122);
            drawCentered(g2, "Pulsa R o el boton Reiniciar para empezar de nuevo", centerX, boxY + 154);
        } else if (estat == ListModelDeJoc.EstatJoc.GAME_OVER) {
            g2.setColor(new Color(255, 90, 90));
            g2.setFont(new Font("SansSerif", Font.BOLD, 34));
            drawCentered(g2, "GAME OVER", centerX, boxY + 66);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            drawCentered(
                    g2,
                    "Puntuacion: " + model.getPunts() + "   |   Nivel alcanzado: " + model.getNivell(),
                    centerX,
                    boxY + 114
            );

            g2.setColor(new Color(120, 240, 140));
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            drawCentered(g2, "Pulsa ENTER / R o el boton Try Again para reintentar", centerX, boxY + 162);
        }

        g2.dispose();
    }

    private void drawCentered(Graphics2D g2, String text, int centerX, int y) {
        FontMetrics fm = g2.getFontMetrics();
        int x = centerX - fm.stringWidth(text) / 2;
        g2.drawString(text, x, y);
    }

    @Override
    public boolean colision(Sprite s) {
        return false;
    }
}
