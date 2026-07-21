package model;

/**
 * Interfaz base para todos los tipos de entrada.
 * Usada por el patrón Factory Method (EntradaCreator).
 */
public interface Entrada {
    String getTipo();
    String getDescripcion();
    double getPrecio();
}
