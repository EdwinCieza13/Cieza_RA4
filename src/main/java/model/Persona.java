/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author CRISTIAN CAMPOS
 */
public abstract class Persona {
  


    
    // Tus 4 atributos elegidos (protected para que los hijos los usen)
    protected String dni;
    protected String nombre;
    protected String direccion;
    protected String telefono;

    // Constructor (Ahora recibe 4 datos)
    public Persona(String dni, String nombre, String direccion, String telefono) {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    // --- GETTERS (Para leer) ---
    public String getDni() { 
        return dni; }
    public String getNombre() { 
        return nombre; }
    public String getDireccion() {
        return direccion; }
    public String getTelefono() { 
        return telefono; }

    // --- SETTERS (Para modificar) ---
    public void setDni(String dni) {
        this.dni = dni; }
    public void setNombre(String nombre) {
        this.nombre = nombre; }
    public void setDireccion(String direccion) {
        this.direccion = direccion; }
    public void setTelefono(String telefono) { 
        this.telefono = telefono; }

    // Método para mostrar info básica (Polimorfismo)
    public String mostrarInfo() {
        return "DNI: " + dni + " | Nombre: " + nombre;
    }
    public abstract String mostrarCredencial();
}

