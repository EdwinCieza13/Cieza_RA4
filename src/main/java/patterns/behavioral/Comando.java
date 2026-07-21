package patterns.behavioral;

/**
 * PATRÓN COMMAND — Selección de butacas con Undo/Redo
 *
 * Receiver: ButacaContext (State) + CarritoCompra (Observer)
 * Command:  esta interfaz + ComandoSeleccionarButaca / ComandoDeseleccionarButaca
 * Invoker:  GestorComandos (pila de deshacer / rehacer)
 *
 * Uso desde la GUI (GUis.SalaCine):
 *   gestor.ejecutar(new ComandoSeleccionarButaca(butaca, carrito));
 *   ...
 *   gestor.deshacer();   // botón "Deshacer"
 *   gestor.rehacer();    // botón "Rehacer"
 */
public interface Comando {
    void ejecutar();
    void deshacer();
    String getDescripcion();
}
