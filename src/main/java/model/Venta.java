package model;

import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * model.Venta — compatible con BoletaDirector (7 parámetros).
 * Se agregó: dniCliente y sala. El horario ahora se usa para la sala.
 */
public class Venta {

    private String idVenta;
    private String dniCliente;
    private String nombreCliente;
    private String nombrePelicula;
    private String sala;
    private String asientos;
    private double totalPagado;
    private String fechaHora;

    // Constructor 7 params: el que usa BoletaDirector.toVenta()
    public Venta(String idVenta, String dniCliente, String nombreCliente,
                 String nombrePelicula, String sala, String asientos, double totalPagado) {
        this.idVenta        = idVenta;
        this.dniCliente     = dniCliente;
        this.nombreCliente  = nombreCliente;
        this.nombrePelicula = nombrePelicula;
        this.sala           = sala;
        this.asientos       = asientos;
        this.totalPagado    = totalPagado;
        Date ahora = new Date();
        SimpleDateFormat fmt = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        this.fechaHora = fmt.format(ahora);
    }

    // Constructor 6 params: compatibilidad con código anterior
    public Venta(String idVenta, String nombreCliente, String nombrePelicula,
                 String horario, String asientos, double totalPagado) {
        this(idVenta, "", nombreCliente, nombrePelicula, horario, asientos, totalPagado);
    }

    public String getIdVenta()        { return idVenta; }
    public String getDniCliente()     { return dniCliente; }
    public String getNombreCliente()  { return nombreCliente; }
    public String getNombrePelicula() { return nombrePelicula; }
    public String getSala()           { return sala; }
    public String getAsientos()       { return asientos; }
    public double getTotalPagado()    { return totalPagado; }
    public String getFechaHora()      { return fechaHora; }

    @Override
    public String toString() {
        return "Venta #" + idVenta + " | " + nombreCliente + " | Total: S/" + totalPagado;
    }
}
