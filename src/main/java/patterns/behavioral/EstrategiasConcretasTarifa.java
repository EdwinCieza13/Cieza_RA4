package patterns.behavioral;

/**
 * Estrategias concretas de tarifa. Ver EstrategiaTarifa.java para la
 * explicación completa del patrón.
 */

// ── ConcreteStrategy 1: Tarifa normal (sin descuento) ─────────────────────────
class TarifaNormal implements EstrategiaTarifa {
    @Override public double calcular(double precioBase, int cantidad) {
        return precioBase * cantidad;
    }
    @Override public String getNombre() { return "Normal"; }
}

// ── ConcreteStrategy 2: Descuento estudiante USS (15%) ────────────────────────
class TarifaEstudiante implements EstrategiaTarifa {
    private static final double DESCUENTO = 0.15;
    @Override public double calcular(double precioBase, int cantidad) {
        return (precioBase * cantidad) * (1 - DESCUENTO);
    }
    @Override public String getNombre() { return "Estudiante (-15%)"; }
}

// ── ConcreteStrategy 3: Promoción 3x2 (la entrada más barata del grupo, gratis) ─
class TarifaPromocion3x2 implements EstrategiaTarifa {
    @Override public double calcular(double precioBase, int cantidad) {
        int entradasGratis = cantidad / 3;
        int entradasAPagar = cantidad - entradasGratis;
        return precioBase * entradasAPagar;
    }
    @Override public String getNombre() { return "Promoción 3x2"; }
}

// ── ConcreteStrategy 4: Tarifa VIP (recargo 30% por butaca reclinable) ────────
class TarifaVIP implements EstrategiaTarifa {
    private static final double RECARGO = 0.30;
    @Override public double calcular(double precioBase, int cantidad) {
        return (precioBase * cantidad) * (1 + RECARGO);
    }
    @Override public String getNombre() { return "VIP (+30%)"; }
}
