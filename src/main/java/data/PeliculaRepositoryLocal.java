package data;

import model.Pelicula;
import structures.ListaPelicula;
import structures.NodoPelicula;

import java.util.ArrayList;
import java.util.List;

/**
 * PeliculaRepositoryLocal — implementación concreta del Repository que
 * envuelve la lista enlazada propia del proyecto (structures.ListaPelicula),
 * sin tocar su estructura de datos original (se sigue evaluando el recorrido
 * de lista enlazada en la GUI).
 */
public class PeliculaRepositoryLocal implements PeliculaRepository {

    private final ListaPelicula lista;

    public PeliculaRepositoryLocal(ListaPelicula lista) {
        this.lista = lista;
    }

    @Override
    public List<Pelicula> listarTodas() {
        List<Pelicula> resultado = new ArrayList<>();
        NodoPelicula actual = lista.getCabeza();
        while (actual != null) {
            resultado.add(actual.getDato());
            actual = actual.getSiguiente();
        }
        return resultado;
    }

    @Override
    public void agregar(Pelicula p) {
        lista.agregar(p);
    }
}
