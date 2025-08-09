/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Parte3;

/**
 *
 * @author danie
 */
public class MainExtra {
    public static void main(String[] args){
     MatrizAdyacencia g = new MatrizAdyacencia(4);

        g.setVertice(0, "A");
        g.setVertice(1, "B");
        g.setVertice(2, "C");
        g.setVertice(3, "D");

        g.addArista(0, 1); 
        g.addArista(0, 2); 
        g.addArista(1, 2); 
        g.addArista(1, 3); 
        g.addArista(2, 3); 

        g.imprimeMatriz();

        g.gradoVertice("B");
        g.gradoVertice("C");
        g.gradoVertice("A");
        g.gradoVertice("D");
    }
}
