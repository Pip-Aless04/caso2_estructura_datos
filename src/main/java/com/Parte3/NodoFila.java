/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Parte3;

/**
 *
 * @author danie
 */
public class NodoFila {

    private String nombreVertice;
    private Nodo primerDato;
    private NodoFila siguienteFila;

    public NodoFila(String nombreVertice) {
        this.nombreVertice = nombreVertice;
    }

    public String getNombreVertice() {
        return nombreVertice;
    }

    public void setNombreVertice(String nombreVertice) {
        this.nombreVertice = nombreVertice;
    }

    public Nodo getPrimerDato() {
        return primerDato;
    }

    public void setPrimerDato(Nodo primerDato) {
        this.primerDato = primerDato;
    }

    public NodoFila getSiguienteFila() {
        return siguienteFila;
    }

    public void setSiguienteFila(NodoFila siguienteFila) {
        this.siguienteFila = siguienteFila;
    }
}
