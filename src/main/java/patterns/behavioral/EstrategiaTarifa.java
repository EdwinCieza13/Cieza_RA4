package patterns.behavioral;

/**
 * PATRÓN STRATEGY — Cálculo de tarifa final según el tipo de cliente/promoción
 *
 * Context:          ContextoTarifa (usado por GUis.SalaCine al confirmar la compra)
 * Strategy:         EstrategiaTarifa (esta interfaz)
 * ConcreteStrategy: TarifaNormal, TarifaEstudiante, TarifaPromocion3x2, TarifaVIP
 *
 * El usuario elige la tarifa en un JComboBox de la GUI; el Context cambia de
 * algoritmo en tiempo de ejecución sin modificar el código que lo invoca.
 */
public interface EstrategiaTarifa {
    double calcular(double precioBase, int cantidadAsientos);
    String getNombre();
}
