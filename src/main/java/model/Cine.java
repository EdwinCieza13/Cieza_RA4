package model;

import structures.ListaCliente;
import structures.ListaPelicula;
import structures.ListaProgramacion;
import structures.ListaSala;
import structures.ListaTrabajador;
import structures.ListaVenta;

/**
 * model.Cine — Singleton (necesario para CineConfiguracion).
 * Contiene todas las listas del sistema.
 */
public class Cine {

    // ── Singleton ──────────────────────────────────────────────────────────
    private static volatile Cine instancia;

    public static Cine getInstancia() {
        if (instancia == null) {
            synchronized (Cine.class) {
                if (instancia == null) {
                    instancia = new Cine();
                }
            }
        }
        return instancia;
    }

    // ── Datos del cine ─────────────────────────────────────────────────────
    private String nombre;
    private String direccion;

    private ListaPelicula    listaPelicula;
    private ListaSala        listaSala;
    private ListaCliente     listaCliente;
    private ListaTrabajador  listaTrabajador;
    private ListaVenta       listaVenta;
    private ListaProgramacion listaProgramacion;

    private Cine() {
        this.nombre    = "CinePlanet USS";
        this.direccion = "Av. Universitaria s/n, Pimentel, Chiclayo";
        this.listaPelicula     = new ListaPelicula();
        this.listaSala         = new ListaSala();
        this.listaCliente      = new ListaCliente();
        this.listaTrabajador   = new ListaTrabajador();
        this.listaVenta        = new ListaVenta();
        this.listaProgramacion = new ListaProgramacion();
        // Cargar admin por defecto para que el Login funcione
        this.listaTrabajador.crearAdminPorDefecto();
    }

    // ── Getters ────────────────────────────────────────────────────────────
    public String           getNombre()            { return nombre; }
    public String           getDireccion()         { return direccion; }
    public ListaPelicula    getListaPelicula()      { return listaPelicula; }
    public ListaSala        getListaSala()          { return listaSala; }
    public ListaCliente     getListaCliente()       { return listaCliente; }
    public ListaTrabajador  getListaTrabajador()    { return listaTrabajador; }
    public ListaVenta       getListaVenta()         { return listaVenta; }
    public ListaProgramacion getListaProgramacion() { return listaProgramacion; }
}
