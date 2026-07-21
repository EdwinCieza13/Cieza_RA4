package structures;

import model.Trabajador;

public class ListaTrabajador {
    private NodoTrabajador cab;
    private int total;

    public ListaTrabajador() {
        this.cab   = null;
        this.total = 0;
    }

    /** Retorna la cabeza (necesario para CineConfiguracion). */
    public NodoTrabajador getCabeza() { return cab; }

    public void agregar(Trabajador t) {
        NodoTrabajador nuevo = new NodoTrabajador(t);
        if (cab == null) {
            cab = nuevo;
        } else {
            NodoTrabajador actual = cab;
            while (actual.getSgte() != null) actual = actual.getSgte();
            actual.setSgte(nuevo);
        }
        total++;
    }

    public Trabajador login(String user, String pass) {
        NodoTrabajador actual = cab;
        while (actual != null) {
            if (actual.getDato().getUsuario().equals(user) &&
                actual.getDato().getPassword().equals(pass)) {
                return actual.getDato();
            }
            actual = actual.getSgte();
        }
        return null;
    }

    public Trabajador buscarPorCodigo(String codigo) {
        NodoTrabajador actual = cab;
        while (actual != null) {
            if (actual.getDato().getCodigoTrabajador().equalsIgnoreCase(codigo))
                return actual.getDato();
            actual = actual.getSgte();
        }
        return null;
    }

    public void eliminar(String codigo) {
        if (cab == null) return;
        if (cab.getDato().getCodigoTrabajador().equalsIgnoreCase(codigo)) {
            cab = cab.getSgte(); total--; return;
        }
        NodoTrabajador actual = cab;
        while (actual.getSgte() != null) {
            if (actual.getSgte().getDato().getCodigoTrabajador().equalsIgnoreCase(codigo)) {
                actual.setSgte(actual.getSgte().getSgte()); total--; return;
            }
            actual = actual.getSgte();
        }
    }

    public void listarTrabajadores() {
        if (cab == null) { System.out.println("No hay trabajadores registrados."); return; }
        System.out.println("\n=== PLANTILLA DE PERSONAL (" + total + ") ===");
        NodoTrabajador actual = cab;
        while (actual != null) {
            System.out.println(actual.getDato().toString());
            actual = actual.getSgte();
        }
    }

    /** Precarga admin por defecto si la lista está vacía. */
    public void crearAdminPorDefecto() {
        if (cab == null) {
            agregar(new Trabajador("ADM-001", "Gerente", 5000, "admin", "1234",
                                   "00000000", "Super Admin", "", ""));
        }
    }
}
