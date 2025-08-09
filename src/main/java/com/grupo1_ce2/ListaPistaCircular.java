/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.grupo1_ce2;

/**
 *
 * @author sheil
 */
public class ListaPistaCircular {

    private NodoPistaCircular cabeza;
    private NodoPistaCircular ultimo;

    public ListaPistaCircular() {
        cabeza = null;
        ultimo = null;
    }

    public void agregarVuelo(int idVuelo, String horaSalida, String destino) {
        NodoPistaCircular nuevo = new NodoPistaCircular(idVuelo, horaSalida, destino);

        if (cabeza == null) {
            cabeza = nuevo;
            ultimo = nuevo;
            nuevo.setSiguiente(cabeza);
        } else {
            nuevo.setSiguiente(cabeza);
            ultimo.setSiguiente(nuevo);
            ultimo = nuevo;
        }
    }

    public void mostrarPista() {
        if (cabeza == null) {
            System.out.println("No hay vuelos en la pista.");
            return;
        }
        NodoPistaCircular actual = cabeza;
        do {
            System.out.println("Vuelo: " + actual.getIdVuelo()
                    + ", Hora: " + actual.getHoraSalida()
                    + ", Destino: " + actual.getDestino());
            actual = actual.getSiguiente();
        } while (actual != cabeza);
    }

    public NodoPistaCircular getCabeza() {
        return cabeza;
    }

    public NodoPistaCircular getUltimo() {
        return ultimo;
    }

    public NodoPistaCircular extraer(int idVuelo) {
        if (cabeza == null) {
            return null; 
        }
        NodoPistaCircular actual = cabeza;
        NodoPistaCircular anterior = ultimo;
        do {
            if (actual.getIdVuelo() == idVuelo) {
                if (actual == cabeza && actual == ultimo) {
                    cabeza = null;
                    ultimo = null;
                } else {
                    if (actual == cabeza) {
                        cabeza = cabeza.getSiguiente();
                        ultimo.setSiguiente(cabeza);
                    }
                    else if (actual == ultimo) {
                        ultimo = anterior;
                        ultimo.setSiguiente(cabeza);
                    } 
                    else {
                        anterior.setSiguiente(actual.getSiguiente());
                    }
                }
                actual.setSiguiente(null);
                return actual;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        } while (actual != cabeza);

        return null;
    }
}
