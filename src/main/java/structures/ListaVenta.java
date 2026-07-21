package structures;

import model.Venta;

/**
 * ListaVenta — lista enlazada de ventas realizadas.
 * (En el proyecto original esta clase estaba vacía; se completó
 * siguiendo el mismo patrón que ListaPelicula/ListaSala, ya que
 * CarteleraPeliculas y SalaCine registran cada venta aquí).
 */
public class ListaVenta {
    private NodoVenta cab;
    private int total;

    public ListaVenta() {
        this.cab = null;
        this.total = 0;
    }

    public void agregar(Venta v) {
        NodoVenta nuevo = new NodoVenta(v);
        if (cab == null) {
            cab = nuevo;
        } else {
            NodoVenta actual = cab;
            while (actual.sgte != null) {
                actual = actual.sgte;
            }
            actual.sgte = nuevo;
        }
        total++;
    }

    public NodoVenta getCabeza() { return cab; }
    public int getTotal()        { return total; }

    public void listar() {
        if (cab == null) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        NodoVenta actual = cab;
        System.out.println("--- LISTADO DE VENTAS ---");
        while (actual != null) {
            System.out.println(actual.dato.toString());
            actual = actual.sgte;
        }
    }
}
