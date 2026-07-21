package patterns.structural;

/**
 * EntradaBase — Leaf que envuelve un model.Entrada para poder decorarlo.
 * Ver EntradaDecorator.java para la explicación completa del patrón.
 */
public class EntradaBase implements IEntradaDecorable {
    private model.Entrada entrada;

    public EntradaBase(model.Entrada entrada) {
        this.entrada = entrada;
    }

    @Override public double getPrecioFinal() { return entrada.getPrecio(); }
    @Override public String getDetalle()     {
        return entrada.getTipo() + " | " + entrada.getDescripcion()
             + " | S/" + String.format("%.2f", entrada.getPrecio());
    }
}
