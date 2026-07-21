package patterns.behavioral;

import java.awt.Color;

/**
 * PATRÓN STATE — Máquina de estados de una Butaca
 *
 * Contexto: ButacaContext (una silla dentro de GUis.SalaCine).
 * Estados:  EstadoLibre -> EstadoSeleccionada -> EstadoOcupada
 *
 *   LIBRE ---seleccionar()---> SELECCIONADA ---confirmar()---> OCUPADA
 *   LIBRE <---liberar()------- SELECCIONADA
 *
 * Cada estado decide qué transiciones son válidas y cómo se ve la butaca
 * (color). Usado desde GUis.SalaCine (evento click del JToggleButton) y
 * desde patterns.behavioral.ComandoSeleccionarButaca / ComandoDeseleccionarButaca.
 */
public interface EstadoButaca {
    void seleccionar(ButacaContext ctx);   // click sobre butaca libre
    void liberar(ButacaContext ctx);       // click sobre butaca seleccionada / undo
    void confirmar(ButacaContext ctx);     // se concreta la venta
    Color getColor();
    String getNombre();
}
