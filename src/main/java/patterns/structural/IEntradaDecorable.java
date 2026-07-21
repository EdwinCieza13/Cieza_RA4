package patterns.structural;

/**
 * PATRÓN DECORATOR — Extras dinámicos para una Entrada
 *
 * Problema: queremos agregar opcionales (combo, seguro, 3D) a una
 * entrada sin modificar las clases existentes ni crear una subclase
 * por cada combinación posible.
 *
 * Jerarquía:
 *   IEntradaDecorable          ← Componente (interfaz)
 *   EntradaBase                ← Leaf (envuelve una model.Entrada)
 *   EntradaDecoratorBase       ← Decorator abstracto
 *     ├── ComboDecorator       → +S/8.00  "Combo (gaseosa + canchita)"
 *     ├── Opcion3DDecorator    → +S/5.00  "Opción 3D"
 *     └── SeguroDecorator      → +S/2.00  "Seguro de entrada"
 *
 * Uso desde procesarCompra() en CarteleraPeliculas:
 *   IEntradaDecorable entrada = new EntradaBase(modelEntrada);
 *   entrada = new ComboDecorator(entrada);      // agrega combo
 *   entrada = new Opcion3DDecorator(entrada);   // agrega 3D
 *   double total = entrada.getPrecioFinal();    // suma todo
 *   String detalle = entrada.getDetalle();      // descripción completa
 */

// ── Componente ─────────────────────────────────────────────────────────────
public interface IEntradaDecorable {
    double getPrecioFinal();
    String getDetalle();
}

// ── Decorator abstracto ────────────────────────────────────────────────────
abstract class EntradaDecoratorBase implements IEntradaDecorable {
    protected IEntradaDecorable entradaDecorada;

    public EntradaDecoratorBase(IEntradaDecorable entrada) {
        this.entradaDecorada = entrada;
    }

    @Override public double getPrecioFinal() { return entradaDecorada.getPrecioFinal(); }
    @Override public String getDetalle()     { return entradaDecorada.getDetalle(); }
}

// ── Decorator 1: Combo ────────────────────────────────────────────────────
class ComboDecorator extends EntradaDecoratorBase {
    private static final double PRECIO_COMBO = 8.00;

    public ComboDecorator(IEntradaDecorable entrada) { super(entrada); }

    @Override
    public double getPrecioFinal() {
        return entradaDecorada.getPrecioFinal() + PRECIO_COMBO;
    }
    @Override
    public String getDetalle() {
        return entradaDecorada.getDetalle()
             + "\n  + Combo (gaseosa + canchita): S/"
             + String.format("%.2f", PRECIO_COMBO);
    }
}

// ── Decorator 2: Opción 3D ────────────────────────────────────────────────
class Opcion3DDecorator extends EntradaDecoratorBase {
    private static final double PRECIO_3D = 5.00;

    public Opcion3DDecorator(IEntradaDecorable entrada) { super(entrada); }

    @Override
    public double getPrecioFinal() {
        return entradaDecorada.getPrecioFinal() + PRECIO_3D;
    }
    @Override
    public String getDetalle() {
        return entradaDecorada.getDetalle()
             + "\n  + Opción 3D: S/" + String.format("%.2f", PRECIO_3D);
    }
}

// ── Decorator 3: Seguro de entrada ────────────────────────────────────────
class SeguroDecorator extends EntradaDecoratorBase {
    private static final double PRECIO_SEGURO = 2.00;

    public SeguroDecorator(IEntradaDecorable entrada) { super(entrada); }

    @Override
    public double getPrecioFinal() {
        return entradaDecorada.getPrecioFinal() + PRECIO_SEGURO;
    }
    @Override
    public String getDetalle() {
        return entradaDecorada.getDetalle()
             + "\n  + Seguro de entrada: S/" + String.format("%.2f", PRECIO_SEGURO);
    }
}


