/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Parte3;

/**
 *
 * @author danie
 */
public class MatrizAdyacencia {

    private int[][] matriz;
    private String[] vertices;

    public MatrizAdyacencia(int cantidadVertices) {
        matriz = new int[cantidadVertices][cantidadVertices];
        vertices = new String[cantidadVertices];
    }

    public void setVertice(int indice, String nombre) {
        vertices[indice] = nombre;
    }

    public void addArista(int origen, int destino) {
        matriz[origen][destino] = 1;
        matriz[destino][origen] = 1;
    }

    public int gradoVertice(String vertice) {
        int indice = -1;
        for (int i = 0; i < vertices.length; i++) {
            if (vertices[i].equals(vertice)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Vértice no encontrado");
            return -1;
        }

        int grado = 0;
        for (int j = 0; j < matriz.length; j++) {
            if (matriz[indice][j] != 0) {
                grado++;
            }
        }

        System.out.println(vertice + " = grado " + grado);
        return grado;
    }

    public void imprimeMatriz() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
