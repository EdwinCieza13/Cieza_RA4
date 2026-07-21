/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;
import structures.ContenedorProgramacion;

/**
 *
 * @author CRISTIAN CAMPOS
 */
/**
 * Representa un bloque de programación (una "Función") en un horario específico.
 * Contiene referencias a la Película, la Sala y la estructura compleja de Carteleras.
 */
public class Cartelera {
   private int codigoProgramacion;
    private Date horaInicio;
    private Date horaFin;
    private double precioEntradaBase;
    
    // RELACIÓN (REFERENCIA): ¿Qué se proyecta?
    private Pelicula pelicula; 
    
    // RELACIÓN (REFERENCIA): ¿En dónde se proyecta?
    private Sala sala; 
    
    // RELACIÓN (COMPOSICIÓN): Aquí se gestiona la 'lista de listas de Cartelera' 
    private ContenedorProgramacion contenedorCarteleras;
    
}

