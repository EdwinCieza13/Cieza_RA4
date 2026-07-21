package patterns.creational;

import model.Entrada;
import model.EntradaGeneral;
import model.EntradaVIP;
import model.EntradaNino;

/**
 * PATRÓN FACTORY METHOD — Fábrica de Entradas
 */
public abstract class EntradaCreator {

    /** Factory Method: implementado por cada subclase. */
    public abstract Entrada crearEntrada(String pelicula, String horario, String asiento);

    /**
     * Método de negocio que usa el factory method.
     */
    public String procesarVenta(String pelicula, String horario, String asiento) {
        Entrada entrada = crearEntrada(pelicula, horario, asiento);
        CineConfiguracion cfg = CineConfiguracion.getInstancia();
        System.out.println("[FactoryMethod] Venta procesada en " + cfg.getNombreCine());
        return "Tipo: " + entrada.getTipo()
             + " | " + entrada.getDescripcion()
             + " | Precio: S/" + String.format("%.2f", entrada.getPrecio());
    }
}

// ── Creators concretos ──────────────────────────────────────────────────────

class EntradaGeneralCreator extends EntradaCreator {
    @Override
    public Entrada crearEntrada(String pelicula, String horario, String asiento) {
        System.out.println("[FactoryMethod] Creando Entrada GENERAL...");
        return new EntradaGeneral(pelicula, horario, asiento);
    }
}

class EntradaVIPCreator extends EntradaCreator {
    @Override
    public Entrada crearEntrada(String pelicula, String horario, String asiento) {
        System.out.println("[FactoryMethod] Creando Entrada VIP...");
        return new EntradaVIP(pelicula, horario, asiento);
    }
}

class EntradaNinoCreator extends EntradaCreator {
    @Override
    public Entrada crearEntrada(String pelicula, String horario, String asiento) {
        System.out.println("[FactoryMethod] Creando Entrada NIÑO...");
        return new EntradaNino(pelicula, horario, asiento);
    }
}


