package patterns.creational;

/**
 * PATRÓN SINGLETON — CineConfiguracion
 *
 * Garantiza una única instancia de la configuración global del cine.
 * Integrado con Login (validación de credenciales) y RealizarVentas (IGV, precios).
 * Thread-safe con Double-Checked Locking.
 */
public class CineConfiguracion {

    private static volatile CineConfiguracion instancia;

    private String nombreCine;
    private String direccion;
    private int    totalSalas;
    private double igv;
    private double precioGeneral;
    private double precioVIP;
    private double precioNino;

    private CineConfiguracion() {
        this.nombreCine    = "CinePlanet USS";
        this.direccion     = "Av. Universitaria s/n, Pimentel, Chiclayo";
        this.totalSalas    = 6;
        this.igv           = 0.18;
        this.precioGeneral = 15.00;
        this.precioVIP     = 25.00;
        this.precioNino    = 7.00;
        System.out.println("[Singleton] CineConfiguracion instanciada por primera vez.");
    }

    /** Punto de acceso global. */
    public static CineConfiguracion getInstancia() {
        if (instancia == null) {
            synchronized (CineConfiguracion.class) {
                if (instancia == null) {
                    instancia = new CineConfiguracion();
                }
            }
        }
        return instancia;
    }

    /**
     * Verifica credenciales usando la lista de trabajadores del Singleton de Cine.
     * Úsalo en Login.java en lugar de los if hardcodeados.
     */
    public boolean validarCredenciales(String usuario, String password) {
        model.Cine cine = model.Cine.getInstancia();
        structures.NodoTrabajador actual = cine.getListaTrabajador().getCabeza();
        while (actual != null) {
            model.Trabajador t = actual.getDato();
            if (t.getUsuario().equals(usuario) && t.getPassword().equals(password)) {
                return true;
            }
            actual = actual.getSgte();
        }
        return false;
    }

    /** Aplica IGV al precio base. */
    public double calcularPrecioConIGV(double precioBase) {
        return precioBase * (1 + igv);
    }

    // ── Getters ────────────────────────────────────────────────────────────
    public String getNombreCine()    { return nombreCine; }
    public String getDireccion()     { return direccion; }
    public int    getTotalSalas()    { return totalSalas; }
    public double getIgv()           { return igv; }
    public double getPrecioGeneral() { return precioGeneral; }
    public double getPrecioVIP()     { return precioVIP; }
    public double getPrecioNino()    { return precioNino; }

    // ── Setters ────────────────────────────────────────────────────────────
    public void setNombreCine(String n)    { this.nombreCine = n; }
    public void setPrecioGeneral(double p) { this.precioGeneral = p; }
    public void setPrecioVIP(double p)     { this.precioVIP = p; }
    public void setPrecioNino(double p)    { this.precioNino = p; }

    @Override
    public String toString() {
        return nombreCine + " | " + direccion
             + " | Salas: " + totalSalas
             + " | IGV: " + (int)(igv * 100) + "%";
    }
}
