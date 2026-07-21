package model;

public class EntradaVIP implements Entrada {
    private String pelicula;
    private String horario;
    private String asiento;

    public EntradaVIP(String pelicula, String horario, String asiento) {
        this.pelicula = pelicula;
        this.horario  = horario;
        this.asiento  = asiento;
    }

    @Override public String getTipo()        { return "VIP"; }
    @Override public double getPrecio()      { return 25.00; }
    @Override public String getDescripcion() {
        return "[VIP] " + pelicula + " | " + horario + " | Asiento: " + asiento;
    }
}
