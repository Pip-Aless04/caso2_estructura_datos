/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Parte2;

/**
 *
 * @author alant
 */

import javax.swing.JOptionPane;

public class Parte2 {
        public static void main(String[] args) {
        
        Nodo raiz = new Nodo("OR");
        raiz.izquierdo = new Nodo("true");
        raiz.derecho = new Nodo("AND");
        raiz.derecho.izquierdo = new Nodo("false");
        raiz.derecho.derecho = new Nodo("true");

        ArbolBinario arbol = new ArbolBinario(raiz);

        boolean resultado = arbol.evaluar(arbol.raiz);
        JOptionPane.showMessageDialog(null, "Resultado del árbol original: " + resultado);

        StringBuilder original = new StringBuilder();
        arbol.inOrden(arbol.raiz, original);
        JOptionPane.showMessageDialog(null, "Árbol original (Inorden): " + original);

        arbol.convertirEnEspejo(arbol.raiz);

        StringBuilder espejo = new StringBuilder();
        arbol.inOrden(arbol.raiz, espejo);
        JOptionPane.showMessageDialog(null, "Árbol en espejo (Inorden): " + espejo);
        
    }
}
