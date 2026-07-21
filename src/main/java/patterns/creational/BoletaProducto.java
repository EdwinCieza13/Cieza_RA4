package patterns.creational;

/**
 * BoletaProducto — Producto final del patrón Builder (BoletaDirector).
 * Ver BoletaDirector.java para la explicación completa del patrón.
 */
public class BoletaProducto {
    String idBoleta;
    String dniCliente;
    String nombreCliente;
    String pelicula;
    String sala;
    String asiento;
    String tipoEntrada;
    double precioBase;
    double descuento;
    double igv;
    double total;
    String metodoPago;
    String fechaHora;

    void setIdBoleta(String id)           { this.idBoleta = id; }
    void setDniCliente(String dni)        { this.dniCliente = dni; }
    void setNombreCliente(String nombre)  { this.nombreCliente = nombre; }
    void setPelicula(String p)            { this.pelicula = p; }
    void setSala(String s)                { this.sala = s; }
    void setAsiento(String a)             { this.asiento = a; }
    void setTipoEntrada(String t)         { this.tipoEntrada = t; }
    void setPrecioBase(double p)          { this.precioBase = p; }
    void setDescuento(double d)           { this.descuento = d; }
    void setIgv(double i)                 { this.igv = i; }
    void setTotal(double t)               { this.total = t; }
    void setMetodoPago(String m)          { this.metodoPago = m; }
    void setFechaHora(String f)           { this.fechaHora = f; }

    public String getIdBoleta()      { return idBoleta; }
    public String getDniCliente()    { return dniCliente; }
    public String getNombreCliente() { return nombreCliente; }
    public String getPelicula()      { return pelicula; }
    public String getSala()          { return sala; }
    public String getAsiento()       { return asiento; }
    public String getTipoEntrada()   { return tipoEntrada; }
    public double getTotal()         { return total; }
    public String getFechaHora()     { return fechaHora; }

    /** Convierte la Boleta al model.Venta del sistema. */
    public model.Venta toVenta() {
        return new model.Venta(
            idBoleta, dniCliente, nombreCliente,
            pelicula, sala, asiento, total
        );
    }

    @Override
    public String toString() {
        return "\n╔══════════════════════════════════════╗"
             + "\n║     BOLETA CINEPLANET USS            ║"
             + "\n╠══════════════════════════════════════╣"
             + "\n║ Boleta  : " + idBoleta
             + "\n║ Cliente : " + nombreCliente + " (DNI: " + dniCliente + ")"
             + "\n║ Película: " + pelicula
             + "\n║ Sala    : " + sala + "  Asiento: " + asiento
             + "\n║ Tipo    : " + tipoEntrada
             + "\n╠══════════════════════════════════════╣"
             + "\n║ Base    : S/ " + String.format("%.2f", precioBase)
             + "\n║ Descuento: S/ " + String.format("%.2f", descuento)
             + "\n║ IGV(18%): S/ " + String.format("%.2f", igv)
             + "\n║ TOTAL   : S/ " + String.format("%.2f", total)
             + "\n║ Pago    : " + metodoPago
             + "\n║ Fecha   : " + fechaHora
             + "\n╚══════════════════════════════════════╝";
    }
}
