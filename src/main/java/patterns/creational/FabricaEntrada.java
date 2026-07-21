package patterns.creational;

/**
 * FabricaEntrada: punto de entrada único para la GUI.
 * Uso: EntradaCreator creator = FabricaEntrada.obtenerCreator("VIP");
 */
public class FabricaEntrada {
    public static EntradaCreator obtenerCreator(String tipo) {
        switch (tipo.toUpperCase().trim()) {
            case "VIP":            return new EntradaVIPCreator();
            case "NIÑO":
            case "NINO":           return new EntradaNinoCreator();
            default:               return new EntradaGeneralCreator();
        }
    }
}
