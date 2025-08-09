/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Parte3;

/**
 *
 * @author danie
 */
public class Nodo {
    private int dato;
    private Nodo siguienteNodo;
    
    public Nodo(int dato){
        this.dato = dato;
        this.siguienteNodo = null;
    }
    public int getDato(){
        return dato;
        
    }
    public Nodo getSiguienteNodo(){
        return siguienteNodo;
    }
    public void setSiguienteNodo(Nodo siguienteNodo){
        this.siguienteNodo = siguienteNodo;
    }
}
