package structures;

import model.Trabajador;

public class NodoTrabajador {
    private Trabajador dato;
    private NodoTrabajador sgte;

    public NodoTrabajador(Trabajador dato) {
        this.dato = dato;
        this.sgte = null;
    }

    public Trabajador getDato()      { return dato; }
    public NodoTrabajador getSgte()  { return sgte; }
    public void setSgte(NodoTrabajador sgte) { this.sgte = sgte; }
}
