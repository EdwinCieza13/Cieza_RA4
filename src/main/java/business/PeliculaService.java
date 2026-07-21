package business;

import data.PeliculaRepository;
import model.Pelicula;
import java.util.List;

/**
 * PeliculaService — capa de lógica de negocio (Business Layer) de la
 * arquitectura en capas. No conoce Swing ni HTTP: solo orquesta reglas de
 * negocio sobre la capa de datos, a través de la interfaz PeliculaRepository
 * (puede ser la implementación local o la remota — inyección de dependencia
 * simple por constructor).
 */
public class PeliculaService {

    private final PeliculaRepository repository;

    public PeliculaService(PeliculaRepository repository) {
        this.repository = repository;
    }

    public List<Pelicula> obtenerCartelera() {
        return repository.listarTodas();
    }

    /** Regla de negocio: no se permiten títulos vacíos ni duración negativa. */
    public void registrarPelicula(String titulo, String genero, String duracionTexto) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título de la película es obligatorio.");
        }
        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException("El género de la película es obligatorio.");
        }
        Pelicula p = new Pelicula(titulo.trim(), genero.trim(), duracionTexto);
        repository.agregar(p);
    }
}
