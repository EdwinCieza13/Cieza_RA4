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
public class NodoPelicula {
    Pelicula dato;      // El objeto Pelicula (título, género, etc)
    NodoPelicula sgte; // La flecha al siguiente vagón

    // CONSTRUCTOR
    public NodoPelicula(Pelicula dato) {
        this.dato = dato;
        this.sgte = null; // Al nacer, no apunta a nadie
    }

    // GETTERS Y SETTERS (Indispensables para que la Lista funcione)
    public Pelicula getDato() {
        return dato;
    }

    public void setDato(Pelicula dato) {
        this.dato = dato;
    }

    public NodoPelicula getSiguiente() {
        return sgte;
    }

    public void setSiguiente(NodoPelicula siguiente) {
        this.sgte = siguiente;
    }
    
}
