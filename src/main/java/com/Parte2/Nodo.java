/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Parte2;

/**
 *
 * @author alant
 */
class Nodo {
    String valor;
    Nodo izquierdo;
    Nodo derecho;

    public Nodo(String valor) {
        this.valor = valor;
    }
}

class ArbolBinario {
    Nodo raiz;

    public ArbolBinario(Nodo raiz) {
        this.raiz = raiz;
    }

    public boolean evaluar(Nodo nodo) {
        if (nodo == null) return false;

        if (nodo.izquierdo == null && nodo.derecho == null) {
            return Boolean.parseBoolean(nodo.valor);
        }

        boolean izq = evaluar(nodo.izquierdo);
        boolean der = evaluar(nodo.derecho);

        if (nodo.valor.equalsIgnoreCase("AND")) {
            return izq && der;
        } else if (nodo.valor.equalsIgnoreCase("OR")) {
            return izq || der;
        }

        return false;
    }

    public void convertirEnEspejo(Nodo nodo) {
        if (nodo == null) return;

        Nodo temp = nodo.izquierdo;
        nodo.izquierdo = nodo.derecho;
        nodo.derecho = temp;

        convertirEnEspejo(nodo.izquierdo);
        convertirEnEspejo(nodo.derecho);
    }

    public void inOrden(Nodo nodo, StringBuilder sb) {
        if (nodo != null) {
            inOrden(nodo.izquierdo, sb);
            sb.append(nodo.valor).append(" ");
            inOrden(nodo.derecho, sb);
        }
    }
}