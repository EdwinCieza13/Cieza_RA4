/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author CRISTIAN CAMPOS
 */
public class Pelicula {
    private String titulo;
    private String genero;
    private int duracion;
    private String Sinopsis;
    private int restrinccion; 
    private String formato;
    private String idioma; 

    /**
     * Constructor simplificado usado desde GUis.GestiionPeliculas (formulario
     * rápido de alta con solo título, género y duración en minutos).
     */
    public Pelicula(String titulo, String genero, String duracionTexto) {
        this.titulo = titulo;
        this.genero = genero;
        int dur;
        try {
            dur = Integer.parseInt(duracionTexto.trim());
        } catch (NumberFormatException ex) {
            dur = 0;
        }
        this.duracion = dur;
        this.Sinopsis = "";
        this.restrinccion = 0;
        this.formato = "2D";
        this.idioma = "Español";
    }

    public Pelicula(String titulo, String genero, int duracion, String Sinopsis, int restrinccion, String formato, String idioma) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.Sinopsis = Sinopsis;
        this.restrinccion = restrinccion;
        this.formato = formato;
        this.idioma = idioma;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getSinopsis() {
        return Sinopsis;
    }

    public void setSinopsis(String Sinopsis) {
        this.Sinopsis = Sinopsis;
    }

    public int getRestrinccion() {
        return restrinccion;
    }

    public void setRestrinccion(int restrinccion) {
        this.restrinccion = restrinccion;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
   
    // Opcional: Para imprimir en consola y probar
    @Override
    public String toString() {
        return titulo + " (" + duracion + ")";
    }

}