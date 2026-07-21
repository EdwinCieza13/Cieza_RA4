package patterns.structural;

/**
 * AdapterPagoFactory — punto de entrada para la GUI.
 * Uso: AdapterPagoFactory.obtener("YAPE", "987654321")
 *      AdapterPagoFactory.obtener("TARJETA", "")
 *      AdapterPagoFactory.obtener("EFECTIVO", "")
 */
public class AdapterPagoFactory {
    public static IProcesadorPago obtener(String metodo, String dato) {
        switch (metodo.toUpperCase().trim()) {
            case "YAPE":    return new YapeAdapter(dato);
            case "TARJETA": return new TarjetaAdapter();
            default:        return new EfectivoAdapter();
        }
    }
}
