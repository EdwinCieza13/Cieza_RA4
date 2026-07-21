package patterns.behavioral;

/**
 * ButacaContext — Context del patrón State. Ver EstadoButaca.java para el
 * diagrama de transiciones completo. Usado directamente desde GUis.SalaCine.
 */
public class ButacaContext {
    private final String codigo;      // Ej: "A1"
    private EstadoButaca estado;

    public ButacaContext(String codigo) {
        this.codigo = codigo;
        this.estado = new EstadoLibre(); // estado inicial
    }

    public void setEstado(EstadoButaca nuevoEstado) { this.estado = nuevoEstado; }
    public EstadoButaca getEstado()                 { return estado; }
    public String getCodigo()                       { return codigo; }

    public void seleccionar() { estado.seleccionar(this); }
    public void liberar()     { estado.liberar(this); }
    public void confirmar()   { estado.confirmar(this); }

    public boolean estaSeleccionada() { return estado instanceof EstadoSeleccionada; }
    public boolean estaLibre()        { return estado instanceof EstadoLibre; }
    public boolean estaOcupada()      { return estado instanceof EstadoOcupada; }
}
