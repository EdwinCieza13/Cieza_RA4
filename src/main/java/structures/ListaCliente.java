/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;

import model.Cliente;

/**
 *
 * @author CRISTIAN CAMPOS
 */


public class ListaCliente {
    
    private NodoCliente cabeza;

    public ListaCliente() {
        this.cabeza = null;
    }

    // 1. AGREGAR CLIENTE
    public void agregar(Cliente c) {
        NodoCliente nuevo = new NodoCliente(c);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoCliente actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
    }

    // 2. BUSCAR POR DNI (¡Súper Importante!)
    // Este método lo usaremos en la Ventana de Venta
    public Cliente buscarPorDni(String dni) {
        NodoCliente actual = cabeza;
        while (actual != null) {
            if (actual.getDato().getDni().equals(dni)) {
                return actual.getDato(); // ¡Lo encontramos!
            }
            actual = actual.getSiguiente();
        }
        return null; // No existe, hay que registrarlo
    }
    
    // 3. LISTAR (Para reportes)
    public NodoCliente getCabeza() {
        return cabeza;
    }
}
    

