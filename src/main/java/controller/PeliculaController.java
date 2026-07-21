package controller;

import business.PeliculaService;
import data.PeliculaRepositoryLocal;
import data.PeliculaRepositoryRemoto;
import model.Pelicula;
import structures.ListaPelicula;

import java.util.List;

/**
 * PeliculaController — Controlador del patrón MVC.
 *
 *   Vista (View):       GUis.GestiionPeliculas / GUis.CarteleraPeliculas
 *   Controlador (Controller): esta clase
 *   Modelo (Model):      business.PeliculaService + model.Pelicula
 *
 * La Vista nunca llama directamente a la capa de datos ni a la de negocio:
 * siempre pasa por el Controller, que decide qué Service invocar y traduce
 * el resultado a algo que la Vista pueda pintar (List<Pelicula>).
 */
public class PeliculaController {

    private final PeliculaService servicioLocal;
    private final PeliculaService servicioRemoto;

    public PeliculaController(ListaPelicula listaLocal) {
        this.servicioLocal = new PeliculaService(new PeliculaRepositoryLocal(listaLocal));
        this.servicioRemoto = new PeliculaService(new PeliculaRepositoryRemoto());
    }

    /** Registra una película en la lista local (flujo normal de la GUI, RA2/RA3). */
    public void registrarPeliculaLocal(String titulo, String genero, String duracion) {
        servicioLocal.registrarPelicula(titulo, genero, duracion);
    }

    public List<Pelicula> listarCarteleraLocal() {
        return servicioLocal.obtenerCartelera();
    }

    /**
     * Sincroniza la cartelera local trayendo las películas publicadas en el
     * microservicio ms-cartelera (arquitectura de microservicios, RA4).
     * Lanza excepción si el microservicio no está disponible; la Vista
     * decide cómo mostrar ese error (ver GUis.GestiionPeliculas).
     */
    public List<Pelicula> sincronizarDesdeServidor() {
        List<Pelicula> remotas = servicioRemoto.obtenerCartelera();
        for (Pelicula p : remotas) {
            servicioLocal.registrarPelicula(p.getTitulo(), p.getGenero(), String.valueOf(p.getDuracion()));
        }
        return remotas;
    }
}
