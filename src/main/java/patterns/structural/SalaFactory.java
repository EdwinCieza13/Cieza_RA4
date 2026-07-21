package patterns.structural;

/**
 * SalaFactory: construye una SalaCineComposite completa con filas y butacas.
 * Uso: SalaCineComposite sala = SalaFactory.crearSala("Sala 1", 5, 8);
 */
public class SalaFactory {
    public static SalaCineComposite crearSala(String nombre, int filas, int columnas) {
        SalaCineComposite sala = new SalaCineComposite(nombre);
        for (int i = 0; i < filas; i++) {
            char letraFila = (char) ('A' + i);
            FilaComposite fila = new FilaComposite("Fila " + letraFila);
            for (int j = 1; j <= columnas; j++) {
                fila.agregar(new ButacaLeaf(letraFila + "" + j));
            }
            sala.agregarFila(fila);
        }
        System.out.println("[Composite] Sala creada: " + nombre
            + " (" + (filas * columnas) + " butacas)");
        return sala;
    }
}
