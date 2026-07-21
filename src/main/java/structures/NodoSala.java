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
public class NodoSala {
    Sala dato; 
    NodoSala sgte; 
    
    public NodoSala(Sala dato) {
        this.dato = dato;
        this.sgte = null;
    }

    public Sala getDato() {
        return dato;
    }

    public void setDato(Sala dato) {
        this.dato = dato;
    }

    public NodoSala getSgte() {
        return sgte;
    }

    public void setSgte(NodoSala sgte) {
        this.sgte = sgte;
    }
    
    
}
