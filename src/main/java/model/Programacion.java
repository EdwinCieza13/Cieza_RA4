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
public class Programacion {
    private int codigoProgramacion;
    private Date horaInicio;
    private Date HoraFin;
    private double precioEntradas;
    // RELACIÓN (REFERENCIA): ¿Qué se proyecta?
    private Pelicula pelicula; 
    
    // RELACIÓN (REFERENCIA): ¿En dónde se proyecta?
    private Sala sala; 
    
    // RELACIÓN (COMPOSICIÓN): Aquí se gestiona la 'lista de listas de Cartelera' 
    private ContenedorProgramacion contenedorCarteleras;
    
}
