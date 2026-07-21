/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author CRISTIAN CAMPOS
 */
public class Sala {
    private int numero;
    private int capacidad;
    private String formato;

    public Sala(int numero, int capacidad, String formato) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.formato = formato;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    @Override
    public String toString() {
        return "Sala{" + "numero=" + numero + ", capacidad=" + capacidad + ", formato=" + formato + '}';
    }
    
}
