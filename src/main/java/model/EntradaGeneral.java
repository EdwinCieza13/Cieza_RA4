package model;

public class EntradaGeneral implements Entrada {
    private String pelicula;
    private String horario;
    private String asiento;

    public EntradaGeneral(String pelicula, String horario, String asiento) {
        this.pelicula = pelicula;
        this.horario  = horario;
        this.asiento  = asiento;
    }

    @Override public String getTipo()        { return "GENERAL"; }
    @Override public double getPrecio()      { return 15.00; }
    @Override public String getDescripcion() {
        return pelicula + " | " + horario + " | Asiento: " + asiento;
    }
}
