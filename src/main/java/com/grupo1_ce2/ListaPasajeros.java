/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.grupo1_ce2;

/**
 *
 * @author sheil
 */
public class ListaPasajeros {

    private NodoPasajero cabeza;

    public ListaPasajeros() {
        cabeza = null;
    }

    public void agregarPasajero(String nombre, int idBoleto, String destino) {
        NodoPasajero nuevo = new NodoPasajero(nombre, idBoleto, destino);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoPasajero actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
    }

    public void mostrarPasajeros() {
        if (cabeza == null) {
            System.out.println("No hay pasajeros registrados.");
            return;
        }
        NodoPasajero actual = cabeza;
        while (actual != null) {
            System.out.println("Pasajero: " + actual.getNombre()
                    + ", Boleto: " + actual.getIdBoleto()
                    + ", Destino: " + actual.getDestino());
            actual = actual.getSiguiente();
        }
    }

    public NodoPasajero getCabeza() {
        return cabeza;
    }
}
