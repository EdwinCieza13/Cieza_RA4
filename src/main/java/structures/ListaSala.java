/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package structures;
import model.Sala;

/**
 *
 * @author CRISTIAN CAMPOS
 */
public class ListaSala {
      private int total;      // Contador de Salas (tamaño de la lista)
    private NodoSala cab;   // Cabeza: el primer elemento de la lista
    
    public ListaSala() {
        this.total = 0;
        this.cab = null;
    }
    
    // 1. MÉTODO PARA AGREGAR (Al final de la lista)
    public void agregar(Sala salaNueva) {
        NodoSala nuevo = new NodoSala(salaNueva);
        
        if (cab == null) {
            // Si la lista está vacía, el nuevo es la cabeza
            cab = nuevo;
        } else {
            // Si no, recorremos hasta el último nodo
            NodoSala actual = cab;
            while (actual.sgte != null) {
                actual = actual.sgte;
            }
            // Conectamos el último con el nuevo
            actual.sgte = nuevo;
        }
        total++; // Aumentamos el contador
    }
    
    // 2. MÉTODO PARA BUSCAR (Por número de sala)
    public Sala buscar(int numeroSala) {
        NodoSala actual = cab;
        
        while (actual != null) {
            if (actual.dato.getNumero() == numeroSala) {
                return actual.dato; // ¡Encontrada! Retornamos el objeto Sala
            }
            actual = actual.sgte;
        }
        return null; // No se encontró
    }
    
    // 3. MÉTODO PARA ELIMINAR (Por número de sala)
    public void eliminar(int numeroSala) {
        if (cab == null) return;

        // Caso especial: Si es la cabeza la que queremos borrar
        if (cab.dato.getNumero() == numeroSala) {
            cab = cab.sgte;
            total--;
            return;
        }

        NodoSala actual = cab;
        while (actual.sgte != null) {
            if (actual.sgte.dato.getNumero() == numeroSala) {
                // Saltamos el nodo a eliminar (el enlace pasa por encima)
                actual.sgte = actual.sgte.sgte;
                total--;
                return;
            }
            actual = actual.sgte;
        }
    }

    // 4. MÉTODO PARA LISTAR (Imprimir en consola)
    public void listar() {
        if (cab == null) {
            System.out.println("No hay salas registradas.");
            return;
        }
        
        NodoSala actual = cab;
        System.out.println("--- LISTADO DE SALAS ---");
        while (actual != null) {
            System.out.println(actual.dato.toString());
            actual = actual.sgte;
        }
    }
    
    // Getter para saber cuántas salas hay
    public int getTotal() {
        return total;
    }
    
    public boolean estaVacia() {
        return cab == null;
    }
    
}
