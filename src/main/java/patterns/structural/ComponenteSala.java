package patterns.structural;

import java.util.ArrayList;
import java.util.List;

/**
 * PATRÓN COMPOSITE — Estructura jerárquica de la Sala de Cine
 *
 * Problema: una Sala tiene Filas, y cada Fila tiene Butacas.
 * Necesitamos tratar a Butacas individuales y grupos de Butacas
 * (Filas, Sala completa) de forma uniforme: contar disponibles,
 * mostrar estado, reservar, etc.
 *
 * Árbol resultante:
 *   SalaCineComposite  (Composite)
 *     ├── FilaComposite "Fila A"  (Composite)
 *     │     ├── ButacaLeaf "A1"  (Leaf)
 *     │     ├── ButacaLeaf "A2"  (Leaf)
 *     │     └── ...
 *     ├── FilaComposite "Fila B"
 *     │     └── ...
 *     └── ...
 *
 * Uso desde la GUI (CarteleraPeliculas.java):
 *   SalaCineComposite sala = SalaFactory.crearSala("Sala 1", 5, 8);
 *   sala.mostrarEstado();
 *   sala.reservar("A3");
 *   int libres = sala.contarDisponibles();
 */

// ── Componente (interfaz común) ───────────────────────────────────────────────
public interface ComponenteSala {
    String getNombre();
    boolean isDisponible();
    void reservar(String codigoAsiento);
    void liberar(String codigoAsiento);
    int contarDisponibles();
    void mostrarEstado();
}

// ── Leaf: Butaca individual ───────────────────────────────────────────────────
class ButacaLeaf implements ComponenteSala {
    private String codigo;      // Ej: "A1", "B3"
    private boolean disponible;

    public ButacaLeaf(String codigo) {
        this.codigo     = codigo;
        this.disponible = true;
    }

    @Override public String getNombre()    { return codigo; }
    @Override public boolean isDisponible(){ return disponible; }

    @Override
    public void reservar(String codigoAsiento) {
        if (this.codigo.equalsIgnoreCase(codigoAsiento)) {
            if (!disponible)
                System.out.println("[Composite] Butaca " + codigo + " ya está ocupada.");
            else {
                disponible = false;
                System.out.println("[Composite] Butaca " + codigo + " reservada.");
            }
        }
    }

    @Override
    public void liberar(String codigoAsiento) {
        if (this.codigo.equalsIgnoreCase(codigoAsiento)) {
            disponible = true;
            System.out.println("[Composite] Butaca " + codigo + " liberada.");
        }
    }

    @Override public int contarDisponibles() { return disponible ? 1 : 0; }

    @Override
    public void mostrarEstado() {
        System.out.print("[" + codigo + (disponible ? ":OK" : ":XX") + "] ");
    }
}

// ── Composite: Fila de butacas ────────────────────────────────────────────────
class FilaComposite implements ComponenteSala {
    private String nombre;                          // Ej: "Fila A"
    private List<ComponenteSala> butacas = new ArrayList<>();

    public FilaComposite(String nombre) { this.nombre = nombre; }

    public void agregar(ComponenteSala c)   { butacas.add(c); }
    public void eliminar(ComponenteSala c)  { butacas.remove(c); }

    @Override public String  getNombre()     { return nombre; }
    @Override public boolean isDisponible()  { return contarDisponibles() > 0; }

    @Override
    public void reservar(String codigoAsiento) {
        for (ComponenteSala c : butacas) c.reservar(codigoAsiento);
    }
    @Override
    public void liberar(String codigoAsiento) {
        for (ComponenteSala c : butacas) c.liberar(codigoAsiento);
    }
    @Override
    public int contarDisponibles() {
        int total = 0;
        for (ComponenteSala c : butacas) total += c.contarDisponibles();
        return total;
    }
    @Override
    public void mostrarEstado() {
        System.out.print(nombre + ": ");
        for (ComponenteSala c : butacas) c.mostrarEstado();
        System.out.println();
    }
}
