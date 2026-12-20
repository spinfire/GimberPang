package model;

/**
 * Interfaz propia del patron Observer que desacopla el Modelo de la Vista en MVC.
 * Cualquier componente suscrito al modelo implementa esta interfaz para recibir
 * notificaciones cuando cambia el estado del juego.
 *
 * @author Manuel Benites Rojas
 * @author Carlos Eduardo Martinez Rodriguez
 * @version 1.0
 */
public interface Observador {

    /**
     * Metodo invocado por el modelo cada vez que se produce un cambio relevante
     * en el estado de la partida.
     */
    void actualizar();
}
