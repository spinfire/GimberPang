package controlador;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;

/**
 * Cache centralizada de imagenes del juego (patron Singleton).
 * Carga cada recurso PNG de la carpeta {@code recursos/} una sola vez y permite
 * pintarlo por clave; si falta una imagen, dibuja un rectangulo placeholder.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public class GestorDeDibuix {

    private static GestorDeDibuix instancia = null;

    private final Map<String, Image> imatges = new HashMap<String, Image>();

    private GestorDeDibuix() {
    }

    /**
     * Devuelve la instancia unica del gestor de dibujo.
     *
     * @return instancia Singleton de {@code GestorDeDibuix}
     */
    public static synchronized GestorDeDibuix getInstancia() {
        if (instancia == null) {
            instancia = new GestorDeDibuix();
        }
        return instancia;
    }

    /**
     * Registra una imagen de la carpeta {@code recursos/} asociada a una clave logica.
     *
     * @param clau   clave identificativa usada por los sprites al pintarse
     * @param fitxer nombre del fichero de imagen dentro de {@code recursos/}
     */
    public void afegirImatge(String clau, String fitxer) {
        ImageIcon icon = new ImageIcon("recursos/" + fitxer);
        if (icon.getIconWidth() > 0) {
            imatges.put(clau, icon.getImage());
        } else {
            System.out.println("[GestorDeDibuix] Aviso: no encuentro recursos/"
                    + fitxer + " (clave " + clau + "); usare placeholder.");
        }
    }

    /**
     * Pinta la imagen asociada a {@code clau} en las coordenadas y dimensiones indicadas.
     *
     * @param clau  clave de la imagen registrada
     * @param g     contexto grafico sobre el que se dibuja
     * @param x     coordenada horizontal superior izquierda
     * @param y     coordenada vertical superior izquierda
     * @param ample anchura de destino en pixeles
     * @param alt   altura de destino en pixeles
     */
    public void pintar(String clau, Graphics2D g, int x, int y, int ample, int alt) {
        Image img = imatges.get(clau);
        if (img != null) {
            g.drawImage(img, x, y, ample, alt, null);
        } else {
            // Placeholder: rectangulo con el nombre de la clave
            g.setColor(Color.GRAY);
            g.fillRect(x, y, ample, alt);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, ample, alt);
            g.drawString(clau, x + 2, y + Math.min(alt - 2, 12));
        }
    }
}
