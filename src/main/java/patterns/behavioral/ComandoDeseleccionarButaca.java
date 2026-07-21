package patterns.behavioral;

/**
 * ComandoDeseleccionarButaca — ConcreteCommand. Ver Comando.java para la
 * explicación completa del patrón.
 */
public class ComandoDeseleccionarButaca implements Comando {
    private final ButacaContext butaca;
    private final CarritoCompra carrito;

    public ComandoDeseleccionarButaca(ButacaContext butaca, CarritoCompra carrito) {
        this.butaca  = butaca;
        this.carrito = carrito;
    }

    @Override public void ejecutar() {
        butaca.liberar();
        carrito.quitarButaca(butaca);
    }

    @Override public void deshacer() {
        butaca.seleccionar();
        carrito.agregarButaca(butaca);
    }

    @Override public String getDescripcion() {
        return "Deseleccionar butaca " + butaca.getCodigo();
    }
}
