/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;

import model.Pelicula;

/**
 *
 * @author CRISTIAN CAMPOS
 */
public class ListaPelicula {
    private NodoPelicula cab; // Cabeza de la lista
    private int total;        // Cantidad de películas en cartelera

    public ListaPelicula() {
        this.cab = null;
        this.total = 0;
    }

    // 1. AGREGAR (Al final de la cartelera)
    public void agregar(Pelicula p) {
        NodoPelicula nuevo = new NodoPelicula(p);
        
        if (cab == null) {
            cab = nuevo;
        } else {
            NodoPelicula actual = cab;
            while (actual.sgte != null) {
                actual = actual.sgte;
            }
            actual.sgte = nuevo;
        }
        total++;
    }

    // 2. BUSCAR (Por título, ej: "Avatar")
    public Pelicula buscarPorTitulo(String nombre) {
        NodoPelicula actual = cab;
        while (actual != null) {
            // equalsIgnoreCase permite buscar "avatar" y encontrar "Avatar"
            if (actual.dato.getTitulo().equalsIgnoreCase(nombre)) {
                return actual.dato;
            }
            actual = actual.sgte;
        }
        return null; // No existe esa película
    }

    // 4. ELIMINAR (Por título)
    public void eliminar(String titulo) {
        if (cab == null) return;

        // Si es la primera de la lista
        if (cab.dato.getTitulo().equalsIgnoreCase(titulo)) {
            cab = cab.sgte;
            total--;
            System.out.println("Película eliminada: " + titulo);
            return;
        }

        NodoPelicula actual = cab;
        while (actual.sgte != null) {
            if (actual.sgte.dato.getTitulo().equalsIgnoreCase(titulo)) {
                actual.sgte = actual.sgte.sgte; // Salto el nodo
                total--;
                System.out.println("Película eliminada: " + titulo);
                return;
            }
            actual = actual.sgte;
        }
        System.out.println("No se encontró la película: " + titulo);
    }

    // 5. ACCESO A LA CABEZA (usado por las GUIs para recorrer la lista)
    public NodoPelicula getCabeza() {
        return cab;
    }

    public int getTotal() {
        return total;
    }

    // 6. LISTAR CARTELERA
    public void listarCartelera() {
        if (cab == null) {
            System.out.println("La cartelera está vacía.");
            return;
        }

        System.out.println("\n=== CARTELERA DE CINE ===");
        NodoPelicula actual = cab;
        while (actual != null) {
            System.out.println(actual.dato.toString());
            actual = actual.sgte;
        }
        System.out.println("Total de películas: " + total + "\n");
    }
}