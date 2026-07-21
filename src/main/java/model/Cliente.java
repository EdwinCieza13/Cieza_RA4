/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.util.Date;

/**
 *
 * @author CRISTIAN CAMPOS
 */
/**
 * Clase que representa a un cliente del cine.
 * Hereda todos los atributos de Persona (dni, nombre, etc.).
 */
public class Cliente extends Persona {
    // 1. TUS NUEVOS ATRIBUTOS
    private String fechaRegistro; // Lo guardamos como Texto (Ej: "2023-11-20")
    private int totalVentas;      // Cuántas veces ha comprado
    
    // Nota: 'puntos' lo podemos quitar si usamos 'totalVentas', 
    // o dejarlo si quieres manejar puntos canjeables aparte. 
    // Por simplicidad, usaremos totalVentas como medidor de lealtad.

    // 2. CONSTRUCTOR
    // Fíjate que NO pedimos la fecha ni el totalVentas en los paréntesis.
    // ¿Por qué? Porque esos datos se generan solos al nacer el cliente.
    public Cliente(String dni, String nombre, String direccion, String telefono) {
        
        // Enviamos los datos personales al Padre
        super(dni, nombre, direccion, telefono);
        
        // AUTO-GENERACIÓN DE DATOS (Truco Pro)
        this.fechaRegistro = LocalDate.now().toString(); // ¡Pone la fecha de hoy sola!
        this.totalVentas = 0; // Empieza con 0 compras
    }

    // 3. GETTERS Y SETTERS
    public String getFechaRegistro() { return fechaRegistro; }
    // No hacemos setFechaRegistro porque esa no debería cambiar
    
    public int getTotalVentas() { return totalVentas; }
    
    // 4. MÉTODO DE NEGOCIO: REGISTRAR COMPRA
    // Cada vez que compre una entrada, llamamos a este método
    public void registrarCompra() {
        this.totalVentas++; // Aumenta en 1
    }

    // 5. POLIMORFISMO
    @Override
    public String mostrarInfo() {
        return "Cliente: " + nombre + " | Registrado: " + fechaRegistro + " | Compras: " + totalVentas;
    }

    @Override
    public String mostrarCredencial() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
