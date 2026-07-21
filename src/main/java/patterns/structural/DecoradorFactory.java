package patterns.structural;

/**
 * DecoradorFactory: aplica los extras seleccionados por el usuario.
 *
 * Uso:
 *   IEntradaDecorable decorada = DecoradorFactory.aplicar(entradaBase, conCombo, con3D, conSeguro);
 */
public class DecoradorFactory {
    /**
     * @param base      EntradaBase ya creada
     * @param conCombo  true si el usuario quiere combo
     * @param con3D     true si el usuario quiere 3D
     * @param conSeguro true si el usuario quiere seguro
     */
    public static IEntradaDecorable aplicar(IEntradaDecorable base,
            boolean conCombo, boolean con3D, boolean conSeguro) {
        IEntradaDecorable resultado = base;
        if (conCombo)   resultado = new ComboDecorator(resultado);
        if (con3D)      resultado = new Opcion3DDecorator(resultado);
        if (conSeguro)  resultado = new SeguroDecorator(resultado);
        System.out.println("[Decorator] Precio final con extras: S/"
            + String.format("%.2f", resultado.getPrecioFinal()));
        return resultado;
    }
}
