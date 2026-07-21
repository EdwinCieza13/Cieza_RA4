package patterns.structural;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite raíz del árbol Sala -> Filas -> Butacas. Ver ComponenteSala.java
 * para la explicación completa del patrón.
 */
public class SalaCineComposite implements ComponenteSala {
    private String nombre;
    private List<ComponenteSala> filas = new ArrayList<>();

    public SalaCineComposite(String nombre) { this.nombre = nombre; }

    public void agregarFila(ComponenteSala fila) { filas.add(fila); }

    @Override public String  getNombre()    { return nombre; }
    @Override public boolean isDisponible() { return contarDisponibles() > 0; }

    @Override
    public void reservar(String codigoAsiento) {
        for (ComponenteSala f : filas) f.reservar(codigoAsiento);
    }
    @Override
    public void liberar(String codigoAsiento) {
        for (ComponenteSala f : filas) f.liberar(codigoAsiento);
    }
    @Override
    public int contarDisponibles() {
        int total = 0;
        for (ComponenteSala f : filas) total += f.contarDisponibles();
        return total;
    }
    @Override
    public void mostrarEstado() {
        System.out.println("\n══ " + nombre + " ══");
        for (ComponenteSala f : filas) f.mostrarEstado();
        System.out.println("Disponibles: " + contarDisponibles());
    }
}
