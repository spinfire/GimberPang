package sprites;

/**
 * [Parte A] Superclase abstracta de todos los sprites del juego.
 *
 * TODO [Parte A]: disenyad aqui la jerarquia completa.
 *  - Atributos comunes (encapsulados): coordenadas x, y; dimension
 *    (ample, alt); estado viu/mort; ... los que decidais.
 *  - Constructor parametrizado (las subclases usaran super(...)).
 *  - Comportamientos:
 *      animar()                  -> actualiza la posicion segun el movimiento
 *      pintar(Graphics2D g)      -> se dibuja a si mismo via GestorDeDibuix
 *      colision(Sprite s)        -> true si los rectangulos se solapan
 *                                   (false siempre en los no animados)
 *  - Decidid razonadamente si conviene una clase intermedia para los
 *    animados y justificadlo en la memoria.
 *
 * Las claves de imagen disponibles las registra ZonaDeJoc en el
 * GestorDeDibuix (GIMBERBOY, ARPO, ALIMENT, ...).
 */
public abstract class Sprite {

    // TODO [Parte A]

}
