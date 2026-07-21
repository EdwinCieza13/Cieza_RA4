package structures;

import model.Venta;

/**
 * NodoVenta — nodo de la lista enlazada de ventas.
 * (En el proyecto original esta clase estaba vacía; se completó
 * siguiendo el mismo patrón que NodoPelicula/NodoSala).
 */
public class NodoVenta {
    Venta dato;
    NodoVenta sgte;

    public NodoVenta(Venta dato) {
        this.dato = dato;
        this.sgte = null;
    }

    public Venta getDato()              { return dato; }
    public void setDato(Venta dato)     { this.dato = dato; }
    public NodoVenta getSiguiente()     { return sgte; }
    public void setSiguiente(NodoVenta siguiente) { this.sgte = siguiente; }
}
