/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.grupo1_ce2;

/**
 *
 * @author sheil
 */
public class ListaVuelos {

    private NodoVuelo cabeza;

    public ListaVuelos() {
        cabeza = null;
    }

    public void agregarVuelo(int idVuelo, String horaSalida, String destino) {
        NodoVuelo nuevo = new NodoVuelo(idVuelo, horaSalida, destino);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoVuelo actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
    }

    public boolean buscar(int valor) {
        NodoVuelo actual = cabeza;
        while (actual != null) {
            if (actual.getIdVuelo() == valor) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public void mostrarVuelos() {
        if (cabeza == null) {
            System.out.println("No hay vuelos programados.");
            return;
        }
        NodoVuelo actual = cabeza;
        do {
            System.out.println("Vuelo: " + actual.getIdVuelo()
                    + ", Hora: " + actual.getHoraSalida()
                    + ", Destino: " + actual.getDestino());
            actual = actual.getSiguiente();
        } while (actual != cabeza);
    }

    public NodoVuelo getCabeza() {
        return cabeza;
    }

}
