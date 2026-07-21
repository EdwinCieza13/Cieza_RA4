package data;

import model.Pelicula;
import java.util.List;

/**
 * PeliculaRepository — puerto de la capa de acceso a datos (patrón Repository).
 * Dos implementaciones concretas:
 *   - PeliculaRepositoryLocal:  usa la lista enlazada en memoria del monolito.
 *   - PeliculaRepositoryRemoto: consume el microservicio REST ms-cartelera.
 * La capa de negocio (business.PeliculaService) depende solo de esta
 * interfaz, no de una implementación concreta (principio de inversión de
 * dependencias).
 */
public interface PeliculaRepository {
    List<Pelicula> listarTodas();
    void agregar(Pelicula p);
}
