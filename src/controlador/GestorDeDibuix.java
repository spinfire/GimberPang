package controlador;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;

/**
 * Infraestructura DADA (no modificar): cache de imagenes del juego.
 * Singleton: las imagenes se cargan UNA vez y se pintan por clave.
 *
 * Si una clave no tiene imagen cargada, pinta un rectangulo con el nombre
 * de la clave: asi el juego funciona aunque falte algun PNG.
 */
public class GestorDeDibuix {

    private static GestorDeDibuix instancia = null;

    private final Map<String, Image> imatges = new HashMap<String, Image>();

    private GestorDeDibuix() {
    }

    public static synchronized GestorDeDibuix getInstancia() {
        if (instancia == null) {
            instancia = new GestorDeDibuix();
        }
        return instancia;
    }

    /** Registra una imagen de la carpeta recursos/ con una clave. */
    public void afegirImatge(String clau, String fitxer) {
        ImageIcon icon = new ImageIcon("recursos/" + fitxer);
        if (icon.getIconWidth() > 0) {
            imatges.put(clau, icon.getImage());
        } else {
            System.out.println("[GestorDeDibuix] Aviso: no encuentro recursos/"
                    + fitxer + " (clave " + clau + "); usare placeholder.");
        }
    }

    /** Pinta la imagen de la clave en (x, y) con el tamanyo indicado. */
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
