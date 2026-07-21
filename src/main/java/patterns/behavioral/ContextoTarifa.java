package patterns.behavioral;

/**
 * ContextoTarifa — Context del patrón Strategy. Ver EstrategiaTarifa.java
 * para la explicación completa del patrón. Usado directamente desde
 * GUis.SalaCine (JComboBox de tarifa).
 */
public class ContextoTarifa {
    private EstrategiaTarifa estrategia;

    public ContextoTarifa() { this.estrategia = new TarifaNormal(); } // por defecto

    public void setEstrategia(EstrategiaTarifa estrategia) { this.estrategia = estrategia; }
    public EstrategiaTarifa getEstrategia()                { return estrategia; }

    public double calcularTotal(double precioBase, int cantidadAsientos) {
        return estrategia.calcular(precioBase, cantidadAsientos);
    }

    /** Fábrica simple para conectar el JComboBox de la GUI con las estrategias. */
    public static EstrategiaTarifa obtenerEstrategia(String nombreVisible) {
        switch (nombreVisible) {
            case "Estudiante (-15%)": return new TarifaEstudiante();
            case "Promoción 3x2":     return new TarifaPromocion3x2();
            case "VIP (+30%)":        return new TarifaVIP();
            default:                  return new TarifaNormal();
        }
    }

    public static String[] listarNombres() {
        return new String[] { "Normal", "Estudiante (-15%)", "Promoción 3x2", "VIP (+30%)" };
    }
}
