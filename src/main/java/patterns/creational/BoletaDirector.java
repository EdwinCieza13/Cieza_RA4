package patterns.creational;

/**
 * PATRÓN BUILDER — Construcción paso a paso de la Boleta de Venta
 */

// ── Interfaz Builder ─────────────────────────────────────────────────────────
interface IBoletaBuilder {
    IBoletaBuilder setDatosCliente(String dni, String nombre);
    IBoletaBuilder setDatosPelicula(String pelicula, String sala, String asiento);
    IBoletaBuilder setTipoEntrada(String tipo, double precioBase);
    IBoletaBuilder aplicarDescuento(double porcentaje);
    IBoletaBuilder calcularIGV();
    IBoletaBuilder setMetodoPago(String metodo);
    BoletaProducto build();
}

// ── Builder Concreto ──────────────────────────────────────────────────────────
class BoletaConcreteBuilder implements IBoletaBuilder {
    private BoletaProducto boleta;

    public BoletaConcreteBuilder() { reset(); }

    private void reset() {
        boleta = new BoletaProducto();
        boleta.setIdBoleta("TKT-" + System.nanoTime());
        boleta.setDescuento(0);
        boleta.setIgv(0);
        boleta.setMetodoPago("EFECTIVO");
        java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
        boleta.setFechaHora(ahora.format(
            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
    }

    @Override
    public IBoletaBuilder setDatosCliente(String dni, String nombre) {
        boleta.setDniCliente(dni); boleta.setNombreCliente(nombre); return this;
    }
    @Override
    public IBoletaBuilder setDatosPelicula(String pelicula, String sala, String asiento) {
        boleta.setPelicula(pelicula); boleta.setSala(sala); boleta.setAsiento(asiento); return this;
    }
    @Override
    public IBoletaBuilder setTipoEntrada(String tipo, double precioBase) {
        boleta.setTipoEntrada(tipo); boleta.setPrecioBase(precioBase);
        boleta.setTotal(precioBase); return this;
    }
    @Override
    public IBoletaBuilder aplicarDescuento(double porcentaje) {
        double desc = boleta.precioBase * porcentaje;
        boleta.setDescuento(desc);
        boleta.setTotal(boleta.precioBase - desc);
        return this;
    }
    @Override
    public IBoletaBuilder calcularIGV() {
        double base = boleta.precioBase - boleta.descuento;
        double igv  = base * 0.18;
        boleta.setIgv(igv);
        boleta.setTotal(base + igv);
        return this;
    }
    @Override
    public IBoletaBuilder setMetodoPago(String metodo) {
        boleta.setMetodoPago(metodo); return this;
    }
    @Override
    public BoletaProducto build() {
        if (boleta.dniCliente == null || boleta.dniCliente.isEmpty())
            throw new IllegalStateException("DNI del cliente es obligatorio.");
        if (boleta.precioBase <= 0)
            throw new IllegalStateException("Precio base debe ser mayor a cero.");
        BoletaProducto resultado = boleta;
        reset();
        System.out.println("[Builder] Boleta construida: " + resultado.getIdBoleta());
        return resultado;
    }
}

// ── Director ──────────────────────────────────────────────────────────────────
/**
 * El Director conoce el orden de los pasos.
 * La GUI usa BoletaDirector sin conocer los detalles del Builder.
 *
 * Uso desde CarteleraPeliculas / SalaCine:
 *   BoletaDirector director = new BoletaDirector();
 *   BoletaProducto boleta = director.construir(dni, nombre, pelicula,
 *                               sala, asiento, "GENERAL", 15.0, "EFECTIVO");
 *   model.Cine.getInstancia().getListaVenta().agregar(boleta.toVenta());
 */
public class BoletaDirector {
    private IBoletaBuilder builder;

    public BoletaDirector() {
        this.builder = new BoletaConcreteBuilder();
    }

    /** Boleta estándar sin descuento extra, con IGV incluido. */
    public BoletaProducto construir(String dni, String nombre,
            String pelicula, String sala, String asiento,
            String tipoEntrada, double precioBase, String metodoPago) {
        return builder
            .setDatosCliente(dni, nombre)
            .setDatosPelicula(pelicula, sala, asiento)
            .setTipoEntrada(tipoEntrada, precioBase)
            .aplicarDescuento(0)
            .calcularIGV()
            .setMetodoPago(metodoPago)
            .build();
    }

    /** Boleta con descuento (niños, estudiantes, etc.). */
    public BoletaProducto construirConDescuento(String dni, String nombre,
            String pelicula, String sala, String asiento,
            String tipoEntrada, double precioBase,
            double descPorcentaje, String metodoPago) {
        return builder
            .setDatosCliente(dni, nombre)
            .setDatosPelicula(pelicula, sala, asiento)
            .setTipoEntrada(tipoEntrada, precioBase)
            .aplicarDescuento(descPorcentaje)
            .calcularIGV()
            .setMetodoPago(metodoPago)
            .build();
    }
}
