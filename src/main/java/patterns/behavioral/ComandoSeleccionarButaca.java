package patterns.behavioral;

/**
 * ComandoSeleccionarButaca — ConcreteCommand. Ver Comando.java para la
 * explicación completa del patrón.
 */
public class ComandoSeleccionarButaca implements Comando {
    private final ButacaContext butaca;
    private final CarritoCompra carrito;

    public ComandoSeleccionarButaca(ButacaContext butaca, CarritoCompra carrito) {
        this.butaca  = butaca;
        this.carrito = carrito;
    }

    @Override public void ejecutar() {
        butaca.seleccionar();               // State: LIBRE -> SELECCIONADA
        carrito.agregarButaca(butaca);       // Observer: notifica a los observadores
    }

    @Override public void deshacer() {
        butaca.liberar();                    // State: SELECCIONADA -> LIBRE
        carrito.quitarButaca(butaca);        // Observer: notifica a los observadores
    }

    @Override public String getDescripcion() {
        return "Seleccionar butaca " + butaca.getCodigo();
    }
}
