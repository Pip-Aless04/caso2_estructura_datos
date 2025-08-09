/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.grupo1_ce2;

/**
 *
 * @author sheil
 */
public class NodoVuelo {

    private int idVuelo;
    private String horaSalida;
    private String destino;
    private ListaPasajeros listaPasajeros;
    private NodoVuelo siguiente;

    public NodoVuelo(int idVuelo, String horaSalida, String destino) {
        this.idVuelo = idVuelo;
        this.horaSalida = horaSalida;
        this.destino = destino;
        this.listaPasajeros = new ListaPasajeros();
        this.siguiente = null;
    }

    public int getIdVuelo() {
        return idVuelo;
    }

    public void setIdVuelo(int idVuelo) {
        this.idVuelo = idVuelo;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public ListaPasajeros getListaPasajeros() {
        return listaPasajeros;
    }

    public void setListaPasajeros(ListaPasajeros listaPasajeros) {
        this.listaPasajeros = listaPasajeros;
    }

    public NodoVuelo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoVuelo siguiente) {
        this.siguiente = siguiente;
    }


}
