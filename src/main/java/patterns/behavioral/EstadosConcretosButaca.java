package patterns.behavioral;

import java.awt.Color;

/**
 * Estados concretos de una Butaca. Ver EstadoButaca.java para el diagrama
 * de transiciones completo.
 */

// ── ConcreteState 1: Libre ────────────────────────────────────────────────────
class EstadoLibre implements EstadoButaca {
    @Override public void seleccionar(ButacaContext ctx) {
        ctx.setEstado(new EstadoSeleccionada());
        System.out.println("[State] Butaca " + ctx.getCodigo() + ": LIBRE -> SELECCIONADA");
    }
    @Override public void liberar(ButacaContext ctx) {
        // ya está libre, transición inválida ignorada
    }
    @Override public void confirmar(ButacaContext ctx) {
        // no se puede confirmar una butaca que no fue seleccionada
    }
    @Override public Color getColor() { return Color.WHITE; }
    @Override public String getNombre() { return "LIBRE"; }
}

// ── ConcreteState 2: Seleccionada ─────────────────────────────────────────────
class EstadoSeleccionada implements EstadoButaca {
    @Override public void seleccionar(ButacaContext ctx) {
        // ya está seleccionada, no hace nada
    }
    @Override public void liberar(ButacaContext ctx) {
        ctx.setEstado(new EstadoLibre());
        System.out.println("[State] Butaca " + ctx.getCodigo() + ": SELECCIONADA -> LIBRE");
    }
    @Override public void confirmar(ButacaContext ctx) {
        ctx.setEstado(new EstadoOcupada());
        System.out.println("[State] Butaca " + ctx.getCodigo() + ": SELECCIONADA -> OCUPADA (venta confirmada)");
    }
    @Override public Color getColor() { return new Color(66, 133, 244); } // azul Google
    @Override public String getNombre() { return "SELECCIONADA"; }
}

// ── ConcreteState 3: Ocupada (estado terminal para la sesión de venta) ───────
class EstadoOcupada implements EstadoButaca {
    @Override public void seleccionar(ButacaContext ctx) {
        // butaca ya vendida, no se puede volver a seleccionar
    }
    @Override public void liberar(ButacaContext ctx) {
        // no se libera una butaca ya vendida desde la GUI de venta
    }
    @Override public void confirmar(ButacaContext ctx) {
        // ya confirmada
    }
    @Override public Color getColor() { return new Color(158, 158, 158); } // gris
    @Override public String getNombre() { return "OCUPADA"; }
}
