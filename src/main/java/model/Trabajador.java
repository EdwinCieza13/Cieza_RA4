package model;

public class Trabajador extends Persona {

    private String codigoTrabajador;
    private String cargo;
    private double salario;
    private String usuario;
    private String password;

    /**
     * Constructor completo.
     * @param codigoTrabajador  Ej: "ADM-001"
     * @param cargo             Ej: "Cajero"
     * @param salario           Ej: 1500
     * @param usuario           Para Login
     * @param password          Para Login
     * @param dni               Heredado de Persona
     * @param nombre            Heredado de Persona
     * @param direccion         Heredado de Persona
     * @param telefono          Heredado de Persona
     */
    public Trabajador(String codigoTrabajador, String cargo, double salario,
                      String usuario, String password,
                      String dni, String nombre, String direccion, String telefono) {
        super(dni, nombre, direccion, telefono);
        this.codigoTrabajador = codigoTrabajador;
        this.cargo    = cargo;
        this.salario  = salario;
        this.usuario  = usuario;
        this.password = password;
    }

    @Override
    public String mostrarCredencial() {
        return "Trabajador: " + nombre + " | Cargo: " + cargo + " | Usuario: " + usuario;
    }

    // ── Getters / Setters ──────────────────────────────────────────────────
    public String getCodigoTrabajador()              { return codigoTrabajador; }
    public void   setCodigoTrabajador(String codigo) { this.codigoTrabajador = codigo; }
    public String getCargo()                         { return cargo; }
    public void   setCargo(String cargo)             { this.cargo = cargo; }
    public double getSalario()                       { return salario; }
    public void   setSalario(double salario)         { this.salario = salario; }
    public String getUsuario()                       { return usuario; }
    public void   setUsuario(String usuario)         { this.usuario = usuario; }
    public String getPassword()                      { return password; }
    public void   setPassword(String password)       { this.password = password; }

    @Override
    public String toString() {
        return "Trabajador{cod=" + codigoTrabajador + ", cargo=" + cargo
             + ", usuario=" + usuario + "}";
    }
}
