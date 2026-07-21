package model;

public class EntradaNino implements Entrada {
    private String pelicula;
    private String horario;
    private String asiento;

    public EntradaNino(String pelicula, String horario, String asiento) {
        this.pelicula = pelicula;
        this.horario  = horario;
        this.asiento  = asiento;
    }

    @Override public String getTipo()        { return "NIÑO"; }
    @Override public double getPrecio()      { return 7.00; }
    @Override public String getDescripcion() {
        return "[NIÑO] " + pelicula + " | " + horario + " | Asiento: " + asiento;
    }
}
